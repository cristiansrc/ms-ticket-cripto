package com.ms.ticket.cripto.infrastructure.adapter.output.blockchain

import com.ms.ticket.cripto.application.port.output.DeploymentResult
import com.ms.ticket.cripto.application.port.output.DeploymentStatus
import com.ms.ticket.cripto.application.port.output.PolygonContractAdapterPort
import com.ms.ticket.cripto.config.BlockchainProperties
import com.ms.ticket.cripto.domain.model.Contract
import com.ms.ticket.cripto.domain.model.ContractStatus
import com.ms.ticket.cripto.generated.contracts.EventContract
import org.springframework.stereotype.Component
import org.web3j.crypto.Credentials
import org.web3j.protocol.Web3j
import org.web3j.protocol.http.HttpService
import org.web3j.tx.gas.DefaultGasProvider
import java.math.BigInteger

@Component
class PolygonContractAdapter(
    private val properties: BlockchainProperties
) : PolygonContractAdapterPort {

    private val web3j: Web3j = Web3j.build(HttpService(properties.nodeUrl))
    private val credentials = Credentials.create(properties.funderPrivateKey)
    private val gasProvider = DefaultGasProvider()

    override fun deployContract(contract: Contract): DeploymentResult {
        try {
            // Usamos el wrapper generado por Web3j
            val remoteCall = EventContract.deploy(
                web3j,
                credentials,
                gasProvider,
                contract.eventName ?: "",
                contract.eventSymbol ?: "",
                BigInteger.valueOf(contract.maxSupply?.toLong() ?: 0L)
            )

            // send() envía la transacción pero no espera a que se mine.
            val deployedContract = remoteCall.send()

            // Obtenemos el hash de la transacción inmediatamente.
            val txHash = deployedContract.transactionReceipt.orElse(null)?.transactionHash
                ?: throw IllegalStateException("Transaction hash not available immediately after sending.")

            return DeploymentResult(
                transactionHash = txHash,
                status = ContractStatus.PENDING_CONFIRMATION
            )
        } catch (e: Exception) {
            throw RuntimeException("Error deploying contract to Polygon: ${e.message}", e)
        }
    }

    override fun getContractDeploymentStatus(txHash: String): DeploymentStatus {
        val receipt = web3j.ethGetTransactionReceipt(txHash).send().transactionReceipt.orElse(null)

        if (receipt == null) {
            return DeploymentStatus(ContractStatus.PENDING_CONFIRMATION)
        }

        return if (receipt.isStatusOK) {
            DeploymentStatus(ContractStatus.DEPLOYED, receipt.contractAddress)
        } else {
            DeploymentStatus(ContractStatus.FAILED)
        }
    }
}
