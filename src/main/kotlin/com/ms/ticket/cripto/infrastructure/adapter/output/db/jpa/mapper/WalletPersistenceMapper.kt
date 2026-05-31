package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper

import com.ms.ticket.cripto.domain.model.Wallet
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity.WalletEntity

/**
 * Maps a Wallet domain model to a WalletEntity for persistence.
 */
fun Wallet.toEntity(): WalletEntity {
    return WalletEntity(
        id = this.id,
        userId = this.userId,
        email = this.email,
        status = this.status,
        walletAddress = this.walletAddress,
        transactionHash = this.transactionHash,
        keystore = this.keystore
    )
}

/**
 * Maps a WalletEntity from the database to a Wallet domain model.
 */
fun WalletEntity.toDomain(): Wallet {
    return Wallet(
        id = this.id,
        userId = this.userId,
        email = this.email,
        status = this.status,
        walletAddress = this.walletAddress,
        transactionHash = this.transactionHash,
        keystore = this.keystore
    )
}
