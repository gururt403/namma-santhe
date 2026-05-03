package com.nammasanthe.ledger.domain.usecase

import com.nammasanthe.ledger.domain.model.TransactionType
import com.nammasanthe.ledger.domain.repository.LedgerRepository
import javax.inject.Inject

class AddTransactionUseCase @Inject constructor(
    private val ledgerRepository: LedgerRepository
) {
    suspend operator fun invoke(customerId: Long, amount: Double, type: TransactionType) {
        ledgerRepository.addTransaction(customerId = customerId, amount = amount, type = type)
    }
}
