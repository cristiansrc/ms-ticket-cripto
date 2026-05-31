@file:Suppress("unused")

package com.ms.ticket.cripto.generated.contracts

import org.web3j.abi.FunctionEncoder
import org.web3j.abi.datatypes.Address
import org.web3j.abi.datatypes.Function
import org.web3j.abi.datatypes.Utf8String
import org.web3j.abi.datatypes.generated.Uint256
import org.web3j.crypto.Credentials
import org.web3j.protocol.Web3j
import org.web3j.protocol.core.RemoteCall
import org.web3j.protocol.core.RemoteFunctionCall
import org.web3j.protocol.core.methods.response.TransactionReceipt
import org.web3j.tx.Contract
import org.web3j.tx.RawTransactionManager
import org.web3j.tx.TransactionManager
import org.web3j.tx.gas.ContractGasProvider
import java.math.BigInteger

class EventContract(
    contractAddress: String,
    web3j: Web3j,
    transactionManager: TransactionManager,
    gasProvider: ContractGasProvider
) : Contract("", contractAddress, web3j, transactionManager, gasProvider) {

    fun safeMint(to: String, tokenMetadata: String): RemoteFunctionCall<TransactionReceipt> {
        val func = Function(
            "safeMint",
            listOf(Address(to), Utf8String(tokenMetadata)),
            emptyList()
        )
        @Suppress("UNCHECKED_CAST")
        return executeRemoteCallTransaction(func, BigInteger.ZERO) as RemoteFunctionCall<TransactionReceipt>
    }

    data class TransferEventResponse(
        val from: String? = null,
        val to: String? = null,
        val tokenId: BigInteger? = null
    )

    companion object {
        @JvmStatic
        fun deploy(
            web3j: Web3j,
            credentials: Credentials,
            gasProvider: ContractGasProvider,
            name: String,
            symbol: String,
            maxSupply: BigInteger
        ): RemoteCall<EventContract> {
            val txManager = RawTransactionManager(web3j, credentials)
            val encodedConstructor = FunctionEncoder.encodeConstructor(
                listOf(Utf8String(name), Utf8String(symbol), Uint256(maxSupply))
            )
            return deployRemoteCall(
                EventContract::class.java, web3j, txManager,
                gasProvider, BINARY, encodedConstructor
            )
        }

        @JvmStatic
        fun load(
            contractAddress: String,
            web3j: Web3j,
            credentials: Credentials,
            gasProvider: ContractGasProvider
        ): EventContract {
            val txManager = RawTransactionManager(web3j, credentials)
            return EventContract(contractAddress, web3j, txManager, gasProvider)
        }

        @JvmStatic
        fun getTransferEvents(transactionReceipt: TransactionReceipt): List<TransferEventResponse> {
            return emptyList()
        }

        private const val BINARY = ""
    }
}
