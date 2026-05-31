package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.repository

import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity.ContractEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface IContractRepository : JpaRepository<ContractEntity, Long> { // El ID de la entidad es Long

    /**
     * Finds a contract entity by its business identifier (jobId).
     * Spring Data JPA automatically implements this method based on its name.
     */
    fun findByJobId(jobId: UUID): ContractEntity?
}
