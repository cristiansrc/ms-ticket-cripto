package com.ms.ticket.cripto.domain.model

/**
 * Represents the lifecycle status of a contract deployment job.
 * This is the single source of truth for status within the application.
 */
enum class ContractStatus {
    ACCEPTED,
    SENDING_TO_BLOCKCHAIN,
    PENDING_CONFIRMATION,
    DEPLOYED,
    FAILED
}
