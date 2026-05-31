package com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper

import com.ms.ticket.cripto.domain.model.Contract
import com.ms.ticket.cripto.domain.model.ContractStatus
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.JobStatusRequest
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.JobStatusResponse
import java.util.UUID

/**
 * Maps a DeployRequest DTO to a Contract domain model.
 * The initial status is set to ACCEPTED in the domain model.
 */
fun JobStatusRequest.toDomain(): Contract {
    return Contract(
        // eventId = this.eventId.toLongOrNull(), // Assuming eventId in DTO is a String that represents a Long
        eventName = this.eventName,
        eventSymbol = this.eventSymbol,
        maxSupply = this.maxSupply,
        status = ContractStatus.ACCEPTED // Set initial status
    )
}

/**
 * Maps a Contract domain model to a JobStatusResponse DTO.
 * This is the boundary where the internal domain enum is translated to the external DTO enum.
 */
fun Contract.toJobStatusResponse(): JobStatusResponse {
    // Convert domain enum to DTO enum. Assumes names are identical.
    val jobStatusDto = JobStatusResponse.Status.valueOf(this.status.name)

    return JobStatusResponse(
        jobId = this.jobId ?: UUID.randomUUID(), // Consider throwing an exception if jobId is null
        status = jobStatusDto,
        message = this.message ?: "Estado actual del trabajo: ${this.status.name}"
    )
}
