package com.ms.ticket.cripto.infrastructure.adapter.input.rest

import com.ms.ticket.cripto.application.port.input.IContractService
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.api.ContractsApi
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.JobStatusRequest
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.dto.JobStatusResponse
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper.toDomain
import com.ms.ticket.cripto.infrastructure.adapter.input.rest.mapper.toJobStatusResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class ContractController(
    private val contractService: IContractService
) : ContractsApi {

    override fun contractsDeployPost(jobStatusRequest: JobStatusRequest): ResponseEntity<JobStatusResponse> {
        val contractToDeploy = jobStatusRequest.toDomain()
        val deployedContract = contractService.deploy(contractToDeploy)
        val responseDto = deployedContract.toJobStatusResponse()
        return ResponseEntity(responseDto, HttpStatus.ACCEPTED)
    }

    override fun contractsStatusJobIdGet(jobId: UUID): ResponseEntity<JobStatusResponse> {
        val foundContract = contractService.status(jobId)
        val responseDto = foundContract.toJobStatusResponse()
        return ResponseEntity.ok(responseDto)
    }
}
