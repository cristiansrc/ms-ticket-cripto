package com.ms.ticket.cripto.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "blockchain")
class BlockchainProperties {
    lateinit var nodeUrl: String
    lateinit var funderPrivateKey: String
    lateinit var walletFactoryAddress: String
}
