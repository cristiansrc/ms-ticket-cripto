package com.ms.ticket.cripto.application.service

import com.ms.ticket.cripto.application.port.input.IWalletService
import com.ms.ticket.cripto.application.port.output.PolygonWalletAdapterPort
import com.ms.ticket.cripto.domain.model.Wallet
import com.ms.ticket.cripto.domain.model.WalletStatus
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper.toDomain
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.mapper.toEntity
import com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.repository.WalletRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class WalletService(
    private val walletRepository: WalletRepository,
    private val polygonAdapter: PolygonWalletAdapterPort
) : IWalletService {

    @Transactional
    override fun generateWallet(wallet: Wallet): Wallet {
        // 1. Verificar si ya existe una billetera para este usuario
        walletRepository.findByEmail(wallet.email)?.let {
            return it.toDomain() // Si existe, la devolvemos (idempotencia)
        }

        // 2. Si no existe, crearla localmente
        val generatedWallet = polygonAdapter.createLocalWallet(wallet.email)
        wallet.walletAddress = generatedWallet.address
        wallet.keystore = generatedWallet.keystore
        wallet.status = WalletStatus.CONFIRMED

        // 3. Guardar en nuestra base de datos
        val savedEntity = walletRepository.save(wallet.toEntity())
        return savedEntity.toDomain()
    }
}
