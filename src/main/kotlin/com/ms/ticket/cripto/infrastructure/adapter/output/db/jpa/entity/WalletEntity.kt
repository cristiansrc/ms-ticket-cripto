package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity

import com.ms.ticket.cripto.domain.model.WalletStatus
import jakarta.persistence.*

@Entity(name = "wallet")
class WalletEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "user_id", unique = true, nullable = false)
    var userId: java.util.UUID,

    @Column(unique = true, nullable = false)
    var email: String,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: WalletStatus,

    @Column(length = 42) // Ethereum address length
    var walletAddress: String? = null,

    @Column(length = 66) // Transaction hash length
    var transactionHash: String? = null,

    @Column(columnDefinition = "TEXT")
    var keystore: String? = null
)
