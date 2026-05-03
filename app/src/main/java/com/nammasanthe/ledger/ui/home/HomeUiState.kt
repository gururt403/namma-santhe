package com.nammasanthe.ledger.ui.home

import com.nammasanthe.ledger.domain.model.CustomerSummary

data class HomeUiState(
    val searchQuery: String = "",
    val totalOutstanding: Double = 0.0,
    val todaySales: Double = 0.0,
    val todayCollection: Double = 0.0,
    val customers: List<CustomerSummary> = emptyList()
)
