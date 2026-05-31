package com.ms.ticket.cripto.domain.model

data class TransactionStatus(
    val status: WalletStatus,
    val walletAddress: String? = null
)
