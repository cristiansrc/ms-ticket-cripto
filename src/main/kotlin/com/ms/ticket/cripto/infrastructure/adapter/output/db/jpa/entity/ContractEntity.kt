package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.entity

import com.ms.ticket.cripto.domain.model.ContractStatus
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import java.util.UUID

@Entity(name = "contract")
class ContractEntity(

    @Id
    @Column(unique = true, nullable = false)
    var jobId: UUID,

    var contractAddress: String? = null,
    var transactionHash: String? = null,
    var eventId: String? = null,
    var eventName: String? = null,
    var eventSymbol: String? = null,
    var maxSupply: Int? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: ContractStatus
)
