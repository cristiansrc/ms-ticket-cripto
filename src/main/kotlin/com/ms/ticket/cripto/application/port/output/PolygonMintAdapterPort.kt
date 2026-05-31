package com.ms.ticket.cripto.application.port.output

import com.ms.ticket.cripto.domain.model.MintStatus

data class MintSubmissionResult(
    val transactionHash: String,
    val status: MintStatus,
    val tokenId: String? = null
)

data class MintBlockchainStatus(
    val status: MintStatus,
    val tokenId: String? = null
)

interface PolygonMintAdapterPort {
    fun sendTicket(contractAddress: String, targetWallet: String? = "", metadata: Map<String, Any>): MintSubmissionResult

    fun getMintTransactionStatus(txHash: String): MintBlockchainStatus
}
