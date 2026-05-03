package com.nammasanthe.ledger.data.local.model

data class CustomerBalanceRow(
    val id: Long,
    val name: String,
    val phoneNumber: String?,
    val pendingBalance: Double
)
