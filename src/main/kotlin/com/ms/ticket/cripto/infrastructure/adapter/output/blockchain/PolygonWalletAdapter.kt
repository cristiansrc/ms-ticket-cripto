package com.ms.ticket.cripto.infrastructure.adapter.output.blockchain

import com.fasterxml.jackson.databind.ObjectMapper
import com.ms.ticket.cripto.application.port.output.PolygonWalletAdapterPort
import com.ms.ticket.cripto.domain.model.GeneratedWallet
import org.springframework.stereotype.Component
import org.web3j.crypto.Keys
import org.web3j.crypto.Wallet

@Component
class PolygonWalletAdapter(
    private val objectMapper: ObjectMapper // Inyectado por Spring Boot
) : PolygonWalletAdapterPort {

    override fun createLocalWallet(password: String): GeneratedWallet {
        // 1. Generar un par de claves (pública/privada) en memoria
        val ecKeyPair = Keys.createEcKeyPair()

        // 2. Crear el objeto WalletFile (keystore) en memoria
        // Los valores N y P son parámetros estándar de scrypt.
        val walletFile = Wallet.create(password, ecKeyPair, 1024, 1)
        val walletAddress = "0x" + walletFile.address

        // 3. Convertir el objeto WalletFile a un string JSON en memoria
        val keystoreContent = objectMapper.writeValueAsString(walletFile)

        // 4. Devolver la dirección y el contenido del keystore
        return GeneratedWallet(
            address = walletAddress,
            keystore = keystoreContent
        )
    }
}
