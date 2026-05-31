package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper

import com.ms.ticket.cripto.domain.model.Contract
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity.ContractEntity
import java.util.UUID

fun Contract.toEntity(): ContractEntity {
    return ContractEntity(
        jobId = this.jobId ?: UUID.randomUUID(), // Assuming jobId is mandatory for persistence
        contractAddress = this.contractAddress,
        transactionHash = this.transactionHash,
        eventId = this.eventId,
        eventName = this.eventName,
        eventSymbol = this.eventSymbol,
        maxSupply = this.maxSupply,
        status = this.status // Direct mapping, both are ContractStatus
    )
}

fun ContractEntity.toDomain(): Contract {
    return Contract(
        jobId = this.jobId,
        contractAddress = this.contractAddress,
        transactionHash = this.transactionHash,
        eventId = this.eventId,
        eventName = this.eventName,
        eventSymbol = this.eventSymbol,
        maxSupply = this.maxSupply,
        status = this.status // Direct mapping, both are ContractStatus
    )
}
