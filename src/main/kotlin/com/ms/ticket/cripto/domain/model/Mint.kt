package com.ms.ticket.cripto.domain.model

import java.util.UUID

class Mint(
    var id: UUID? = null,
    var jobId: UUID? = null,
    var transaccionId: UUID? = null,
    var userId: UUID? = null,
    var walletAddress: String? = "",
    var metadata: Map<String, Any>? = null, // Ahora es un Map
    var tokenId: String? = null,
    var txHash: String? = null,
    var status: MintStatus = MintStatus.PENDING
)
