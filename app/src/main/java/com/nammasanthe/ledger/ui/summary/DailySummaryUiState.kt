package com.nammasanthe.ledger.ui.summary

data class DailySummaryUiState(
    val totalSales: Double = 0.0,
    val totalCollected: Double = 0.0,
    val netPendingDues: Double = 0.0
)
