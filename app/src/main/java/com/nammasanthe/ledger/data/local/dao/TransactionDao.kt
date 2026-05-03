package com.nammasanthe.ledger.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nammasanthe.ledger.data.local.entity.LedgerTransactionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(transaction: LedgerTransactionEntity): Long

    @Query("SELECT * FROM transactions WHERE customerId = :customerId ORDER BY timestamp DESC")
    fun observeTransactionsByCustomer(customerId: Long): Flow<List<LedgerTransactionEntity>>

    @Query(
        """
        SELECT COALESCE(SUM(CASE WHEN type = 'CREDIT' THEN amount ELSE -amount END), 0)
        FROM transactions
        """
    )
    fun observeTotalOutstanding(): Flow<Double>

    @Query(
        """
        SELECT COALESCE(SUM(CASE WHEN type = 'CREDIT' THEN amount ELSE -amount END), 0)
        FROM transactions
        WHERE customerId = :customerId
        """
    )
    fun observeCustomerBalance(customerId: Long): Flow<Double>

    @Query(
        """
        SELECT COALESCE(SUM(CASE WHEN type = 'CREDIT' THEN amount ELSE -amount END), 0)
        FROM transactions
        WHERE customerId = :customerId
        """
    )
    suspend fun getCustomerBalanceNow(customerId: Long): Double

    @Query(
        """
        SELECT COALESCE(SUM(amount), 0)
        FROM transactions
        WHERE type = 'CREDIT' AND timestamp BETWEEN :startMillis AND :endMillis
        """
    )
    fun observeTodaySales(startMillis: Long, endMillis: Long): Flow<Double>

    @Query(
        """
        SELECT COALESCE(SUM(amount), 0)
        FROM transactions
        WHERE type = 'PAYMENT' AND timestamp BETWEEN :startMillis AND :endMillis
        """
    )
    fun observeTodayCollection(startMillis: Long, endMillis: Long): Flow<Double>
}
