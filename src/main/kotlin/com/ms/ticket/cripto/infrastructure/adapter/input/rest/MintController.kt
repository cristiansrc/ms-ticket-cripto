package com.ms.ticket.cripto.infrastructure.adapter.input.rest

import com.ms.ticket.cripto.application.port.input.IMintService
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.api.TicketsApi
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.MintRequest
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.MintResponse
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper.toDomain
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper.toResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class MintController(
    private val mintService: IMintService,
    private val jwtUserIdResolver: com.ms.ticket.cripto.infrastructure.config.JwtUserIdResolver
) : TicketsApi {
    override fun ticketsMintPost(mintRequest: MintRequest): ResponseEntity<MintResponse> {
        val userId = jwtUserIdResolver.resolveRequiredUserId()
        // 1. Mapear DTO a Dominio
        val mintData = mintRequest.toDomain()
        mintData.userId = userId

        // 2. Llamar al servicio de aplicación
        val resultMint = mintService.mintTicket(mintData)

        // 3. Mapear Dominio a DTO de respuesta
        val responseDto = resultMint.toResponse()

        // 4. Devolver respuesta HTTP 201 Created
        return ResponseEntity(responseDto, HttpStatus.CREATED)
    }

    override fun ticketsMintTransactionIdGet(transactionId: UUID): ResponseEntity<MintResponse> {
        val resultMint = mintService.getMintStatus(transactionId)
        val responseDto = resultMint.toResponse()
        return ResponseEntity.ok(responseDto)
    }
}
