package com.ms.ticket.cripto.application.service

import com.ms.ticket.cripto.application.exception.ResourceNotFoundException
import com.ms.ticket.cripto.application.port.input.IContractService
import com.ms.ticket.cripto.application.port.input.IMintService
import com.ms.ticket.cripto.application.port.output.PolygonMintAdapterPort
import com.ms.ticket.cripto.domain.exception.InvalidBusinessRuleException
import com.ms.ticket.cripto.domain.model.Contract
import com.ms.ticket.cripto.domain.model.ContractStatus
import com.ms.ticket.cripto.domain.model.Mint
import com.ms.ticket.cripto.domain.model.MintStatus
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper.toDomain
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper.toEntity
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.repository.MintRepository
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.repository.WalletRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class MintService(
    private val mintRepository: MintRepository,
    private val contractService: IContractService,
    private val polygonMintAdapter: PolygonMintAdapterPort,
    private val walletRepository: WalletRepository
) : IMintService {

    @Transactional
    override fun mintTicket(mint: Mint): Mint {
        val transactionId = mint.transaccionId
            ?: throw IllegalArgumentException("transactionId is required")
        val userId = mint.userId
            ?: throw IllegalArgumentException("userId is required")
        val jobId = mint.jobId
            ?: throw IllegalArgumentException("jobId is required")

        mintRepository.findByTransaccionId(transactionId)?.let { return it.toDomain() }

        val wallet = walletRepository.findByUserId(userId)
            ?: throw ResourceNotFoundException("Wallet for user ID '$userId' not found.")

        val targetWallet = wallet.walletAddress

        val contract = contractService.status(jobId)
        validateContractForMint(contract)

        mint.metadata = buildEnrichedMetadata(contract, mint.metadata)
        mint.walletAddress = targetWallet

        return try {
            val submissionResult = polygonMintAdapter.sendTicket(
                contractAddress = contract.contractAddress.orEmpty(),
                targetWallet = targetWallet,
                metadata = mint.metadata.orEmpty()
            )

            mint.txHash = submissionResult.transactionHash
            mint.status = submissionResult.status
            mint.tokenId = submissionResult.tokenId

            mintRepository.save(mint.toEntity()).toDomain()
        } catch (e: Exception) {
            mint.status = MintStatus.FAILED
            mint.txHash = null
            mintRepository.save(mint.toEntity())
            throw IllegalStateException("No fue posible enviar la boleta a la blockchain para el jobId '$jobId'.", e)
        }
    }

    @Transactional
    override fun getMintStatus(transactionId: UUID): Mint {
        val mintEntity = mintRepository.findByTransaccionId(transactionId)
            ?: throw ResourceNotFoundException("Mint for transaction ID '$transactionId' not found.")

        if (mintEntity.status != MintStatus.PENDING) {
            return mintEntity.toDomain()
        }

        val txHash = mintEntity.txHash
        if (txHash.isNullOrBlank()) {
            return mintEntity.toDomain()
        }

        return try {
            val blockchainStatus = polygonMintAdapter.getMintTransactionStatus(txHash)
            if (blockchainStatus.status != mintEntity.status) {
                mintEntity.status = blockchainStatus.status
                if (!blockchainStatus.tokenId.isNullOrBlank()) {
                    mintEntity.tokenId = blockchainStatus.tokenId
                }
                mintRepository.save(mintEntity).toDomain()
            } else {
                if (mintEntity.tokenId.isNullOrBlank() && !blockchainStatus.tokenId.isNullOrBlank()) {
                    mintEntity.tokenId = blockchainStatus.tokenId
                    mintRepository.save(mintEntity).toDomain()
                } else {
                mintEntity.toDomain()
                }
            }
        } catch (_: Exception) {
            mintEntity.toDomain()
        }
    }

    private fun validateContractForMint(contract: Contract) {
        if (contract.status != ContractStatus.ACCEPTED) {
            throw InvalidBusinessRuleException(
                "No es posible enviar la boleta porque el contrato con jobId '${contract.jobId}' se encuentra en estado '${contract.status}'."
            )
        }
    }

    private fun buildEnrichedMetadata(contract: Contract, originalMetadata: Map<String, Any>?): Map<String, Any> {
        val enrichedMetadata = linkedMapOf<String, Any>(
            "eventName" to contract.eventName.orEmpty(),
            "eventSymbol" to contract.eventSymbol.orEmpty()
        )
        originalMetadata?.let { enrichedMetadata.putAll(it) }
        return enrichedMetadata
    }
}
