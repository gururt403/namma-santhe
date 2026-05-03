package com.nammasanthe.ledger.domain.usecase

import com.nammasanthe.ledger.domain.repository.LedgerRepository
import javax.inject.Inject

class CreateCustomerUseCase @Inject constructor(
    private val ledgerRepository: LedgerRepository
) {
    suspend operator fun invoke(name: String, phoneNumber: String?): Long {
        return ledgerRepository.createCustomer(name, phoneNumber)
    }
}
