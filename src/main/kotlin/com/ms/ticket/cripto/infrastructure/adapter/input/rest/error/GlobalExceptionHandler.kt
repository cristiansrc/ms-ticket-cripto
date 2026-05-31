package com.ms.ticket.cripto.infrastructure.adapter.input.rest.error

import com.ms.ticket.cripto.application.exception.ResourceNotFoundException
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.ErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.OffsetDateTime


import com.ms.ticket.cripto.domain.exception.DuplicateResourceException
import com.ms.ticket.cripto.domain.exception.EntityNotFoundException
import com.ms.ticket.cripto.domain.exception.InvalidBusinessRuleException
import org.slf4j.LoggerFactory
import org.springframework.web.bind.MethodArgumentNotValidException


@RestControllerAdvice
class GlobalExceptionHandler {

    private val log = LoggerFactory.getLogger(GlobalExceptionHandler::class.java)

    @ExceptionHandler(EntityNotFoundException::class)
    fun handleNotFound(ex: EntityNotFoundException): ResponseEntity<ErrorResponse> {
        return buildResponse(HttpStatus.NOT_FOUND, ex.message!!, ex)
    }

    @ExceptionHandler(DuplicateResourceException::class)
    fun handleConflict(ex: DuplicateResourceException): ResponseEntity<ErrorResponse> {
        return buildResponse(HttpStatus.CONFLICT, ex.message!!, ex)
    }

    @ExceptionHandler(InvalidBusinessRuleException::class)
    fun handleBadRequest(ex: InvalidBusinessRuleException): ResponseEntity<ErrorResponse> {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.message!!, ex)
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgument(ex: IllegalArgumentException): ResponseEntity<ErrorResponse> {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.message ?: "Solicitud inválida", ex)
    }

    // Atrapamos errores de validación de Bean (los @NotNull del Swagger)
    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val details = ex.bindingResult.fieldErrors.joinToString { "${it.field}: ${it.defaultMessage}" }
        return buildResponse(HttpStatus.BAD_REQUEST, "Error de validación en los campos", ex, details)
    }

    // El "paracaídas" para errores no controlados
    @ExceptionHandler(Exception::class)
    fun handleGeneral(ex: Exception): ResponseEntity<ErrorResponse> {
        // Aquí podrías loguear el error real para debugging
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Ocurrió un error inesperado en el servidor.", ex)
    }

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleResourceNotFound(ex: ResourceNotFoundException): ResponseEntity<ErrorResponse> {
        return buildResponse(HttpStatus.NOT_FOUND, ex.message ?: "Recurso no encontrado.", ex)
    }
    private fun buildResponse(status: HttpStatus, message: String, exception: Exception, details: String? = null): ResponseEntity<ErrorResponse> {
        log.error("Exception caught: ${exception.javaClass.name} - ${exception.message}", exception)
        val error = ErrorResponse(
            code = status.value(),
            message = message,
            timestamp = OffsetDateTime.now(),
            details = details
        )
        return ResponseEntity(error, status)
    }
}
