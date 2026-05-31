package com.ms.ticket.cripto.domain.model

import java.util.UUID

/**
 * Represents a user's wallet in the domain.
 */
data class Wallet(
    val id: Long? = null, // Using Long to match the database ID
    val userId: UUID,
    val email: String,
    var status: WalletStatus = WalletStatus.PENDING,
    var walletAddress: String? = null,
    var transactionHash: String? = null,
    var keystore: String? = null // Encrypted keystore file content
)
