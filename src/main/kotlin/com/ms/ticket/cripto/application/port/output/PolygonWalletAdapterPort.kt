package com.ms.ticket.cripto.application.port.output

import com.ms.ticket.cripto.domain.model.GeneratedWallet

/**
 * Output port for interacting with a blockchain network.
 */
interface PolygonWalletAdapterPort {

    /**
     * Creates a new wallet locally without sending a transaction.
     * @param password The password to encrypt the new wallet.
     * @return A GeneratedWallet object containing the wallet's address and encrypted keystore.
     */
    fun createLocalWallet(password: String): GeneratedWallet
}
