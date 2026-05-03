package com.nammasanthe.ledger.ui.summary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammasanthe.ledger.domain.usecase.GetDailySummaryUseCase
import com.nammasanthe.ledger.util.DateUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class DailySummaryViewModel @Inject constructor(
    getDailySummaryUseCase: GetDailySummaryUseCase
) : ViewModel() {

    private val dayRange = DateUtils.todayRangeMillis()

    val uiState: StateFlow<DailySummaryUiState> =
        getDailySummaryUseCase(dayRange.first, dayRange.second)
            .map { summary ->
                DailySummaryUiState(
                    totalSales = summary.totalSales,
                    totalCollected = summary.totalCollected,
                    netPendingDues = summary.netPendingDues
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = DailySummaryUiState()
            )
}
