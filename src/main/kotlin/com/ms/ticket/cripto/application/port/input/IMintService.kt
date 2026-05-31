package com.ms.ticket.cripto.application.port.input

import com.ms.ticket.cripto.domain.model.Mint
import java.util.UUID

/**
 * Input port defining the ticket minting use case.
 */
interface IMintService {

    /**
     * Initiates the minting of a new NFT ticket.
     * @param mint The mint domain model containing all necessary data.
     * @return The mint domain model after being processed and persisted.
     */
    fun mintTicket(mint: Mint): Mint

    /**
     * Obtiene el estado actual del mint persistido para una transaccion de compra.
     */
    fun getMintStatus(transactionId: UUID): Mint
}
