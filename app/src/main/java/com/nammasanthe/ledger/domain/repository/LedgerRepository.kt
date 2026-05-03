package com.nammasanthe.ledger.domain.repository

import com.nammasanthe.ledger.domain.model.CustomerSummary
import com.nammasanthe.ledger.domain.model.LedgerTransaction
import com.nammasanthe.ledger.domain.model.TransactionType
import kotlinx.coroutines.flow.Flow

interface LedgerRepository {
    fun observeCustomersWithBalance(query: String): Flow<List<CustomerSummary>>
    fun observeTotalOutstanding(): Flow<Double>
    fun observeTodaySales(startMillis: Long, endMillis: Long): Flow<Double>
    fun observeTodayCollection(startMillis: Long, endMillis: Long): Flow<Double>
    fun observeCustomerTransactions(customerId: Long): Flow<List<LedgerTransaction>>
    fun observeCustomerBalance(customerId: Long): Flow<Double>
    suspend fun createCustomer(name: String, phoneNumber: String?): Long
    suspend fun addTransaction(customerId: Long, amount: Double, type: TransactionType)
    suspend fun getCustomer(customerId: Long): CustomerSummary?
}
