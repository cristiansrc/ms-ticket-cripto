package com.ms.ticket.cripto.domain.model

import java.util.UUID

class Contract(
    var jobId: UUID? = null,
    var contractAddress: String? = null,
    var transactionHash: String? = null,
    var eventId: String? = null,
    var eventName: String? = "",
    var eventSymbol: String? = "",
    var maxSupply: Int? = 0,
    var status: ContractStatus = ContractStatus.PENDING_CONFIRMATION, // Use the domain enum
    var message: String? = null
)
