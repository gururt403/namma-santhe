package com.nammasanthe.ledger.domain.model

data class DailySummary(
    val totalSales: Double,
    val totalCollected: Double,
    val netPendingDues: Double
)
