package com.ms.ticket.cripto.application.port.output

import com.ms.ticket.cripto.domain.model.Contract
import com.ms.ticket.cripto.domain.model.ContractStatus

data class DeploymentResult(
    val transactionHash: String,
    val status: ContractStatus
)

data class DeploymentStatus(
    val status: ContractStatus,
    val contractAddress: String? = null
)

/**
 * Output port for interacting with the blockchain for contract deployments.
 */
interface PolygonContractAdapterPort {

    /**
     * Submits a transaction to deploy a new ERC-721 contract.
     * @param contract The domain model containing deployment parameters (name, symbol, supply).
     * @return A result containing the transaction hash and initial PENDING status.
     */
    fun deployContract(contract: Contract): DeploymentResult

    /**
     * Fetches the status of a contract deployment transaction.
     * @param txHash The hash of the deployment transaction.
     * @return The status of the deployment and the contract address if confirmed.
     */
    fun getContractDeploymentStatus(txHash: String): DeploymentStatus
}
