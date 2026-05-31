package com.ms.ticket.cripto.application.port.input

import com.ms.ticket.cripto.domain.model.Wallet

/**
 * Input port defining the wallet management use cases.
 */
interface IWalletService {

    /**
     * Initiates the generation of a new smart wallet or retrieves an existing one.
     */
    fun generateWallet(wallet: Wallet): Wallet
}
