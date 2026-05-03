package com.nammasanthe.ledger.ui.transaction

import com.nammasanthe.ledger.domain.model.CustomerSummary

data class TransactionEntryState(
    val customerSearchQuery: String = "",
    val customers: List<CustomerSummary> = emptyList(),
    val selectedCustomerId: Long? = null,
    val newCustomerName: String = "",
    val newCustomerPhone: String = "",
    val amountInput: String = "",
    val isSaving: Boolean = false,
    val errorMessage: String? = null
)

sealed interface TransactionEntryEvent {
    data object Saved : TransactionEntryEvent
}
