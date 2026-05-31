package com.ms.ticket.cripto.domain.exception

sealed class BusinessException(message: String) : RuntimeException(message)

class EntityNotFoundException(resource: String, id: Any) :
    BusinessException("$resource con ID $id no fue encontrado.")

class DuplicateResourceException(resource: String, field: String, value: String) :
    BusinessException("$resource con $field '$value' ya existe en el sistema.")

class InvalidBusinessRuleException(message: String) :
    BusinessException(message)