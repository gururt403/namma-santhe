package com.nammasanthe.ledger.ui.ledger

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasanthe.ledger.domain.model.LedgerTransaction
import com.nammasanthe.ledger.domain.model.TransactionType
import com.nammasanthe.ledger.domain.repository.LedgerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class CustomerLedgerViewModel @Inject constructor(
    private val ledgerRepository: LedgerRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val customerId: Long = checkNotNull(savedStateHandle["customerId"])

    private val mutableState = MutableStateFlow(
        CustomerLedgerUiState(customerId = customerId)
    )
    val uiState: StateFlow<CustomerLedgerUiState> = mutableState

    init {
        viewModelScope.launch {
            val customer = ledgerRepository.getCustomer(customerId)
            if (customer == null) {
                mutableState.update {
                    it.copy(isLoading = false, errorMessage = "Customer not found")
                }
                return@launch
            }

            combine(
                ledgerRepository.observeCustomerTransactions(customerId),
                ledgerRepository.observeCustomerBalance(customerId)
            ) { transactions, balance ->
                mutableState.value.copy(
                    customerName = customer.name,
                    customerPhone = customer.phoneNumber,
                    pendingBalance = balance,
                    items = mapWithRunningBalance(transactions),
                    isLoading = false,
                    errorMessage = null
                )
            }.collect { newState ->
                mutableState.value = newState
            }
        }
    }

    private fun mapWithRunningBalance(transactionsDesc: List<LedgerTransaction>): List<LedgerItemUi> {
        val ascending = transactionsDesc.sortedBy { it.timestamp }
        var running = 0.0
        val runningMap = mutableMapOf<Long, Double>()

        ascending.forEach { tx ->
            running += if (tx.type == TransactionType.CREDIT) tx.amount else -tx.amount
            runningMap[tx.id] = running
        }

        return transactionsDesc.map { tx ->
            LedgerItemUi(
                id = tx.id,
                amount = tx.amount,
                type = tx.type,
                timestamp = tx.timestamp,
                runningBalance = runningMap[tx.id] ?: 0.0
            )
        }
    }
}
