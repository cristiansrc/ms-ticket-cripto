package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.repository

import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity.MintEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface MintRepository : JpaRepository<MintEntity, Long> { // El ID de la entidad es Long

    /**
     * Finds a mint entity by its transaction identifier.
     */
    fun findByTransaccionId(transaccionId: UUID): MintEntity?
}
