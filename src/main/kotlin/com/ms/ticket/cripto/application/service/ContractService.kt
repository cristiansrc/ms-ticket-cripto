package com.ms.ticket.cripto.application.service

import com.ms.ticket.cripto.application.exception.ResourceNotFoundException
import com.ms.ticket.cripto.application.port.input.IContractService
import com.ms.ticket.cripto.application.port.output.PolygonContractAdapterPort
import com.ms.ticket.cripto.domain.model.Contract
import com.ms.ticket.cripto.domain.model.ContractStatus
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper.toDomain
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper.toEntity
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.repository.IContractRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class ContractService(
    private val contractRepository: IContractRepository,
    private val polygonAdapter: PolygonContractAdapterPort // Inyectamos el nuevo adaptador
) : IContractService {

    @Transactional
    override fun deploy(contract: Contract): Contract {
        // 1. Asignar un ID de trabajo único
        contract.jobId = UUID.randomUUID()

        // 2. Llamar al adaptador para iniciar el despliegue en la blockchain
        val deploymentResult = polygonAdapter.deployContract(contract)

        // 3. Actualizar el modelo de dominio con el resultado
        contract.transactionHash = deploymentResult.transactionHash
        contract.status = deploymentResult.status // PENDING_CONFIRMATION

        // 4. Guardar el estado inicial en la base de datos
        val savedEntity = contractRepository.save(contract.toEntity())
        return savedEntity.toDomain()
    }

    @Transactional
    override fun status(jobId: UUID): Contract {
        // 1. Buscar el contrato en nuestra base de datos
        val contractEntity = contractRepository.findByJobId(jobId)
            ?: throw ResourceNotFoundException("Contract with Job ID '$jobId' not found.")

        // 2. Si el estado NO es PENDING_CONFIRMATION, confiamos en nuestra BD
        if (contractEntity.status != ContractStatus.PENDING_CONFIRMATION) {
            return contractEntity.toDomain()
        }

        // 3. Si es PENDIENTE, consultamos la blockchain
        val txHash = contractEntity.transactionHash ?: throw IllegalStateException("Contract is PENDING but has no transaction hash.")
        val deploymentStatus = polygonAdapter.getContractDeploymentStatus(txHash)

        // 4. Actualizar nuestro registro en la base de datos con el nuevo estado
        contractEntity.status = deploymentStatus.status
        contractEntity.contractAddress = deploymentStatus.contractAddress
        val updatedEntity = contractRepository.save(contractEntity)

        // 5. Devolver el estado actualizado
        return updatedEntity.toDomain()
    }
}
