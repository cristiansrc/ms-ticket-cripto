package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.repository

import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity.WalletEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

import java.util.UUID

@Repository
interface WalletRepository : JpaRepository<WalletEntity, Long> {

    fun findByEmail(email: String): WalletEntity?

    fun findByUserId(userId: UUID): WalletEntity?
}
