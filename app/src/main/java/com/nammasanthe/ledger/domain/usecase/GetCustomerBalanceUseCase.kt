package com.nammasanthe.ledger.domain.usecase

import com.nammasanthe.ledger.domain.repository.LedgerRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCustomerBalanceUseCase @Inject constructor(
    private val ledgerRepository: LedgerRepository
) {
    operator fun invoke(customerId: Long): Flow<Double> {
        return ledgerRepository.observeCustomerBalance(customerId)
    }
}
