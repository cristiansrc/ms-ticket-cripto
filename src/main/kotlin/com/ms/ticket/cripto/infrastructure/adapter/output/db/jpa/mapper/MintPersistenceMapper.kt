package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper

import com.ms.ticket.cripto.domain.model.Mint
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity.MintEntity
import java.util.UUID

fun Mint.toEntity(): MintEntity {
    return MintEntity(
        jobId = this.jobId ?: throw IllegalArgumentException("JobId cannot be null for persistence"),
        transaccionId = this.transaccionId ?: throw IllegalArgumentException("TransactionId cannot be null for persistence"),
        userId = this.userId ?: throw IllegalArgumentException("UserId cannot be null for persistence"),
        walletAddress = this.walletAddress,
        metadata = this.metadata, // Mapeo directo Map -> Map
        status = this.status,
        tokenId = this.tokenId,
        txHash = this.txHash
    )
}

fun MintEntity.toDomain(): Mint {
    return Mint(
        id = this.id?.let { UUID.nameUUIDFromBytes(it.toString().toByteArray()) },
        jobId = this.jobId,
        transaccionId = this.transaccionId,
        userId = this.userId,
        walletAddress = this.walletAddress,
        metadata = this.metadata, // Mapeo directo Map -> Map
        tokenId = this.tokenId,
        txHash = this.txHash,
        status = this.status
    )
}
