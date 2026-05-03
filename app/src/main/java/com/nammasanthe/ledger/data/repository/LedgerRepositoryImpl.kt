package com.nammasanthe.ledger.data.repository

import com.nammasanthe.ledger.data.local.dao.CustomerDao
import com.nammasanthe.ledger.data.local.dao.TransactionDao
import com.nammasanthe.ledger.data.local.entity.CustomerEntity
import com.nammasanthe.ledger.data.local.entity.LedgerTransactionEntity
import com.nammasanthe.ledger.domain.model.CustomerSummary
import com.nammasanthe.ledger.domain.model.LedgerTransaction
import com.nammasanthe.ledger.domain.model.TransactionType
import com.nammasanthe.ledger.domain.repository.LedgerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LedgerRepositoryImpl @Inject constructor(
    private val customerDao: CustomerDao,
    private val transactionDao: TransactionDao
) : LedgerRepository {

    override fun observeCustomersWithBalance(query: String): Flow<List<CustomerSummary>> {
        return customerDao.searchCustomersWithBalance(query.trim()).map { rows ->
            rows.map { row ->
                CustomerSummary(
                    id = row.id,
                    name = row.name,
                    phoneNumber = row.phoneNumber,
                    pendingBalance = row.pendingBalance
                )
            }
        }
    }

    override fun observeTotalOutstanding(): Flow<Double> = transactionDao.observeTotalOutstanding()

    override fun observeTodaySales(startMillis: Long, endMillis: Long): Flow<Double> {
        return transactionDao.observeTodaySales(startMillis, endMillis)
    }

    override fun observeTodayCollection(startMillis: Long, endMillis: Long): Flow<Double> {
        return transactionDao.observeTodayCollection(startMillis, endMillis)
    }

    override fun observeCustomerTransactions(customerId: Long): Flow<List<LedgerTransaction>> {
        return transactionDao.observeTransactionsByCustomer(customerId).map { items ->
            items.map { tx ->
                LedgerTransaction(
                    id = tx.id,
                    customerId = tx.customerId,
                    amount = tx.amount,
                    type = tx.type,
                    timestamp = tx.timestamp
                )
            }
        }
    }

    override fun observeCustomerBalance(customerId: Long): Flow<Double> =
        transactionDao.observeCustomerBalance(customerId)

    override suspend fun createCustomer(name: String, phoneNumber: String?): Long {
        val cleanedName = name.trim()
        require(cleanedName.isNotEmpty()) { "Customer name cannot be empty" }

        return customerDao.insert(
            CustomerEntity(
                name = cleanedName,
                phoneNumber = phoneNumber?.trim()?.takeIf { it.isNotEmpty() },
                createdAt = System.currentTimeMillis()
            )
        )
    }

    override suspend fun addTransaction(customerId: Long, amount: Double, type: TransactionType) {
        require(amount > 0) { "Amount must be greater than 0" }

        if (type == TransactionType.PAYMENT) {
            val currentBalance = transactionDao.getCustomerBalanceNow(customerId)
            require(currentBalance > 0) { "No pending balance for this customer" }
            require(amount <= currentBalance) { "Payment cannot exceed pending balance" }
        }

        transactionDao.insert(
            LedgerTransactionEntity(
                customerId = customerId,
                amount = amount,
                type = type,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    override suspend fun getCustomer(customerId: Long): CustomerSummary? {
        return customerDao.getCustomerById(customerId)?.let { customer ->
            val pending = transactionDao.getCustomerBalanceNow(customer.id)
            CustomerSummary(
                id = customer.id,
                name = customer.name,
                phoneNumber = customer.phoneNumber,
                pendingBalance = pending
            )
        }
    }
}
