package com.nammasanthe.ledger.domain.model

data class LedgerTransaction(
    val id: Long,
    val customerId: Long,
    val amount: Double,
    val type: TransactionType,
    val timestamp: Long
)
