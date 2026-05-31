package com.ms.ticket.cripto.application.port.input

import com.ms.ticket.cripto.domain.model.Contract
import java.util.UUID

/**
 * Input port defining the contract service use cases.
 */
interface IContractService {

    /**
     * Initiates the deployment of a new contract.
     * @param contract The contract domain model to be deployed.
     * @return The persisted contract with its generated jobId.
     */
    fun deploy(contract: Contract): Contract

    /**
     * Retrieves the status of a contract deployment job.
     * @param jobId The UUID of the job to check.
     * @return The contract domain model with its current status.
     * @throws com.ms.ticket.cripto.application.exception.ResourceNotFoundException if the contract is not found.
     */
    fun status(jobId: UUID): Contract // Ahora devuelve un tipo no nulable
}
