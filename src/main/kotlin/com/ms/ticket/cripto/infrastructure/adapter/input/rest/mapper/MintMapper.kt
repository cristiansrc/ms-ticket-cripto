package com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper

import com.ms.ticket.cripto.domain.model.Mint
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.MintRequest
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.MintResponse
/**
 * Maps a MintRequest DTO to a Mint domain model.
 */
fun MintRequest.toDomain(): Mint {
    val mint = Mint()
    mint.jobId = requireNotNull(this.jobId) { "jobId is required" }
    mint.transaccionId = requireNotNull(this.transactionId) { "transactionId is required" }
    mint.metadata = this.metadata
    // El userId se asignará en el controlador desde el Token
    // El walletAddress se obtendrá en el servicio a partir del userId si no se envía, 
    // o puedes enviarlo si el Swagger lo pide.
    return mint
}

/**
 * Maps a Mint domain model to a MintResponse DTO.
 */
fun Mint.toResponse(): MintResponse {
    return MintResponse(
        tokenId = this.tokenId,
        txHash = this.txHash,
        status = MintResponse.Status.valueOf(this.status.name)
    )
}
