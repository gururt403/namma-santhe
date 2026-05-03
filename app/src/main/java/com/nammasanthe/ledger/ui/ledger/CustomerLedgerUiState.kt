package com.nammasanthe.ledger.ui.ledger

import com.nammasanthe.ledger.domain.model.TransactionType

data class LedgerItemUi(
    val id: Long,
    val amount: Double,
    val type: TransactionType,
    val timestamp: Long,
    val runningBalance: Double
)

data class CustomerLedgerUiState(
    val customerId: Long = -1,
    val customerName: String = "",
    val customerPhone: String? = null,
    val pendingBalance: Double = 0.0,
    val items: List<LedgerItemUi> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
