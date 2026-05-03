package com.nammasanthe.ledger.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasanthe.ledger.domain.repository.LedgerRepository
import com.nammasanthe.ledger.util.DateUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val ledgerRepository: LedgerRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val dayRange = DateUtils.todayRangeMillis()

    val uiState: StateFlow<HomeUiState> = searchQuery
        .flatMapLatest { query ->
            combine(
                ledgerRepository.observeCustomersWithBalance(query),
                ledgerRepository.observeTotalOutstanding(),
                ledgerRepository.observeTodaySales(dayRange.first, dayRange.second),
                ledgerRepository.observeTodayCollection(dayRange.first, dayRange.second)
            ) { customers, outstanding, sales, collection ->
                HomeUiState(
                    searchQuery = query,
                    totalOutstanding = outstanding,
                    todaySales = sales,
                    todayCollection = collection,
                    customers = customers
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = HomeUiState()
        )

    fun onSearchQueryChanged(query: String) {
        searchQuery.update { query }
    }
}
