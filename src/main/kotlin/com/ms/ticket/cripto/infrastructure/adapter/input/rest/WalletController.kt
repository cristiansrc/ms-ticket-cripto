package com.ms.ticket.cripto.infrastructure.adapter.input.rest

import com.ms.ticket.cripto.application.port.input.IWalletService
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.api.WalletsApi
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.WalletGenerateRequest
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.WalletGenerateResponse
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper.toDomain
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper.toResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

@RestController
class WalletController(
    private val walletService: IWalletService,
    private val jwtUserIdResolver: com.ms.ticket.cripto.infrastructure.config.JwtUserIdResolver
) : WalletsApi {
    override fun walletsGeneratePost(walletGenerateRequest: WalletGenerateRequest): ResponseEntity<WalletGenerateResponse> {
        val userId = jwtUserIdResolver.resolveRequiredUserId()
        val walletData = walletGenerateRequest.toDomain().copy(userId = userId)
        val resultWallet = walletService.generateWallet(walletData)
        val responseDto = resultWallet.toResponse()
        // Devolvemos 200 OK porque el proceso es ahora síncrono e idempotente.
        return ResponseEntity(responseDto, HttpStatus.OK)
    }
}
