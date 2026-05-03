package com.nammasanthe.ledger.ui.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasanthe.ledger.domain.model.TransactionType
import com.nammasanthe.ledger.domain.repository.LedgerRepository
import com.nammasanthe.ledger.domain.usecase.AddTransactionUseCase
import com.nammasanthe.ledger.domain.usecase.CreateCustomerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class RecordPaymentViewModel @Inject constructor(
    private val ledgerRepository: LedgerRepository,
    private val createCustomerUseCase: CreateCustomerUseCase,
    private val addTransactionUseCase: AddTransactionUseCase
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val mutableState = MutableStateFlow(TransactionEntryState())
    private val mutableEvent = MutableSharedFlow<TransactionEntryEvent>()

    val events = mutableEvent.asSharedFlow()

    val uiState: StateFlow<TransactionEntryState> = searchQuery
        .flatMapLatest { query ->
            ledgerRepository.observeCustomersWithBalance(query)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        .let { customersFlow ->
            MutableStateFlow(TransactionEntryState()).also { stateFlow ->
                viewModelScope.launch {
                    customersFlow.collect { customers ->
                        stateFlow.update {
                            mutableState.value.copy(customers = customers)
                        }
                        mutableState.update { it.copy(customers = customers) }
                    }
                }
                viewModelScope.launch {
                    mutableState.collect { latest ->
                        stateFlow.value = latest
                    }
                }
            }
        }

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
        mutableState.update { it.copy(customerSearchQuery = query) }
    }

    fun onNewCustomerNameChange(name: String) {
        mutableState.update { it.copy(newCustomerName = name, errorMessage = null) }
    }

    fun onNewCustomerPhoneChange(phone: String) {
        mutableState.update { it.copy(newCustomerPhone = phone) }
    }

    fun onSelectCustomer(customerId: Long) {
        mutableState.update { it.copy(selectedCustomerId = customerId, errorMessage = null) }
    }

    fun onDigitPressed(digit: String) {
        val current = mutableState.value.amountInput
        if (current.length >= 7) return
        mutableState.update { it.copy(amountInput = current + digit, errorMessage = null) }
    }

    fun onBackspace() {
        val current = mutableState.value.amountInput
        if (current.isEmpty()) return
        mutableState.update { it.copy(amountInput = current.dropLast(1)) }
    }

    fun onClearAmount() {
        mutableState.update { it.copy(amountInput = "") }
    }

    fun createCustomerAndSelect() {
        viewModelScope.launch {
            val current = mutableState.value
            if (current.newCustomerName.isBlank()) {
                mutableState.update { it.copy(errorMessage = "Enter customer name") }
                return@launch
            }

            runCatching {
                createCustomerUseCase(current.newCustomerName, current.newCustomerPhone)
            }.onSuccess { customerId ->
                mutableState.update {
                    it.copy(
                        selectedCustomerId = customerId,
                        newCustomerName = "",
                        newCustomerPhone = "",
                        errorMessage = null
                    )
                }
            }.onFailure {
                mutableState.update { state ->
                    state.copy(errorMessage = it.message ?: "Could not create customer")
                }
            }
        }
    }

    fun savePayment() {
        viewModelScope.launch {
            val current = mutableState.value
            val customerId = current.selectedCustomerId
            val amount = current.amountInput.toDoubleOrNull()

            if (customerId == null) {
                mutableState.update { it.copy(errorMessage = "Select a customer") }
                return@launch
            }
            if (amount == null || amount <= 0) {
                mutableState.update { it.copy(errorMessage = "Enter valid amount") }
                return@launch
            }

            mutableState.update { it.copy(isSaving = true, errorMessage = null) }

            runCatching {
                addTransactionUseCase(customerId, amount, TransactionType.PAYMENT)
            }.onSuccess {
                mutableState.update { it.copy(isSaving = false, amountInput = "") }
                mutableEvent.emit(TransactionEntryEvent.Saved)
            }.onFailure {
                mutableState.update { state ->
                    state.copy(isSaving = false, errorMessage = it.message ?: "Failed to save payment")
                }
            }
        }
    }
}
