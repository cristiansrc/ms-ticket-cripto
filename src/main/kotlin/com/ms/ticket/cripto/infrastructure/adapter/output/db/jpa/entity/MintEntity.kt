package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity

import com.ms.ticket.cripto.domain.model.MintStatus
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Lob
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.util.UUID

@Entity(name = "mint")
class MintEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.UUID)
    var id: UUID? = null,

    @Column(nullable = false)
    var jobId: UUID,

    @Column(nullable = false)
    var transaccionId: UUID,

    @Column(nullable = false)
    var userId: UUID,

    @Column(nullable = false)
    var walletAddress: String?,

    @Column(columnDefinition = "jsonb")
    var metadata: Map<String, Any>? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    var status: MintStatus,

    @Column(length = 78)
    var tokenId: String? = null,

    var txHash: String? = null
)
