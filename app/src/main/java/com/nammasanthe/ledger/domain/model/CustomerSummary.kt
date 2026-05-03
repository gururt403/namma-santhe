package com.nammasanthe.ledger.domain.model

data class CustomerSummary(
    val id: Long,
    val name: String,
    val phoneNumber: String?,
    val pendingBalance: Double
)
