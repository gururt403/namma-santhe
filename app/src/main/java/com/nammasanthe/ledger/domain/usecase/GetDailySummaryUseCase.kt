package com.nammasanthe.ledger.domain.usecase

import com.nammasanthe.ledger.domain.model.DailySummary
import com.nammasanthe.ledger.domain.repository.LedgerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class GetDailySummaryUseCase @Inject constructor(
    private val ledgerRepository: LedgerRepository
) {
    operator fun invoke(startMillis: Long, endMillis: Long): Flow<DailySummary> {
        return combine(
            ledgerRepository.observeTodaySales(startMillis, endMillis),
            ledgerRepository.observeTodayCollection(startMillis, endMillis),
            ledgerRepository.observeTotalOutstanding()
        ) { sales, collected, outstanding ->
            DailySummary(
                totalSales = sales,
                totalCollected = collected,
                netPendingDues = outstanding
            )
        }
    }
}
