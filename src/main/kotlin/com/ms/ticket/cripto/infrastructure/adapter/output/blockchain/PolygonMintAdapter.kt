package com.ms.ticket.cripto.infrastructure.adapter.output.blockchain

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.ms.ticket.cripto.application.port.output.MintBlockchainStatus
import com.ms.ticket.cripto.application.port.output.MintSubmissionResult
import com.ms.ticket.cripto.application.port.output.PolygonMintAdapterPort
import com.ms.ticket.cripto.config.BlockchainProperties
import com.ms.ticket.cripto.domain.model.MintStatus
import com.ms.ticket.cripto.generated.contracts.EventContract
import org.springframework.stereotype.Component
import org.web3j.crypto.Credentials
import org.web3j.protocol.Web3j
import org.web3j.protocol.core.methods.response.TransactionReceipt
import org.web3j.protocol.http.HttpService
import org.web3j.tx.gas.DefaultGasProvider

@Component
class PolygonMintAdapter(
    properties: BlockchainProperties
) : PolygonMintAdapterPort {

    private val web3j: Web3j = Web3j.build(HttpService(properties.nodeUrl))
    private val credentials = Credentials.create(properties.funderPrivateKey)
    private val gasProvider = DefaultGasProvider()
    private val objectMapper = jacksonObjectMapper()

    override fun sendTicket(contractAddress: String, targetWallet: String?, metadata: Map<String, Any>): MintSubmissionResult {
        require(contractAddress.isNotBlank()) { "contractAddress is required to mint a ticket" }
        require(!targetWallet.isNullOrBlank()) { "targetWallet is required to mint a ticket" }

        try {
            val tokenMetadata = objectMapper.writeValueAsString(metadata)
            val contract = EventContract.load(contractAddress, web3j, credentials, gasProvider)
            val receipt = contract.safeMint(targetWallet, tokenMetadata).send()
            val txHash = receipt.transactionHash
                ?: throw IllegalStateException("Transaction hash not available after mint submission.")
            val tokenId = extractMintedTokenId(receipt)

            return MintSubmissionResult(
                transactionHash = txHash,
                status = MintStatus.PENDING,
                tokenId = tokenId
            )
        } catch (e: Exception) {
            throw RuntimeException("Error sending ticket mint transaction to Polygon: ${e.message}", e)
        }
    }

    override fun getMintTransactionStatus(txHash: String): MintBlockchainStatus {
        val receipt = web3j.ethGetTransactionReceipt(txHash).send().transactionReceipt.orElse(null)

        if (receipt == null) {
            return MintBlockchainStatus(MintStatus.PENDING)
        }

        return if (receipt.isStatusOK) {
            MintBlockchainStatus(
                status = MintStatus.CONFIRMED,
                tokenId = extractMintedTokenId(receipt)
            )
        } else {
            MintBlockchainStatus(MintStatus.FAILED)
        }
    }

    private fun extractMintedTokenId(receipt: TransactionReceipt): String? {
        val transferEvent = EventContract.getTransferEvents(receipt).firstOrNull()
        return transferEvent?.tokenId?.toString()
    }
}
