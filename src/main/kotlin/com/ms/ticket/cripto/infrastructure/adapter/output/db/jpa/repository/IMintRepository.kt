package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.repository

import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity.MintEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface IMintRepository : JpaRepository<MintEntity, UUID> {
}