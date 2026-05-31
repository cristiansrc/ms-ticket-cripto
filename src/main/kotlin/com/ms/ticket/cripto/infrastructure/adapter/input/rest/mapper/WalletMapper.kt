package com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper

import com.ms.ticket.cripto.domain.model.Wallet
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.WalletGenerateRequest
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.WalletGenerateResponse

fun WalletGenerateRequest.toDomain(): Wallet {
    return Wallet(
        userId = java.util.UUID.randomUUID(), // Se sobreescribirá en el controlador
        email = this.email!!
    )
}

fun Wallet.toResponse(): WalletGenerateResponse {
    return WalletGenerateResponse(
        walletAddress = this.walletAddress
    )
}
