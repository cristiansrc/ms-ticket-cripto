package com.ms.ticket.cripto.application.exception

/**
 * Custom exception thrown when a requested resource is not found in the system.
 */
class ResourceNotFoundException(message: String) : RuntimeException(message)
