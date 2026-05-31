package com.ms.ticket.cripto.infrastructure.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class JwtUserIdResolver(
    @Value("\${security.oauth2.user-id-claim:local_user_id}")
    private val userIdClaim: String
) {

    fun resolveRequiredUserId(): UUID {
        val authentication = SecurityContextHolder.getContext().authentication as? JwtAuthenticationToken
            ?: throw RuntimeException("No existe autenticación JWT en el contexto")

        val jwt = authentication.token
        val rawUserId = jwt.getClaimAsString(userIdClaim)
            ?: throw RuntimeException("No se encontró el claim '$userIdClaim' en el token")

        return try {
            UUID.fromString(rawUserId)
        } catch (e: Exception) {
            throw RuntimeException("El identificador de usuario '$rawUserId' no es un UUID válido")
        }
    }
}
