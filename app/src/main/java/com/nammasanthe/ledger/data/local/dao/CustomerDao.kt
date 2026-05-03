package com.nammasanthe.ledger.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nammasanthe.ledger.data.local.entity.CustomerEntity
import com.nammasanthe.ledger.data.local.model.CustomerBalanceRow
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(customer: CustomerEntity): Long

    @Query(
        """
        SELECT c.id, c.name, c.phoneNumber,
            COALESCE(SUM(CASE WHEN t.type = 'CREDIT' THEN t.amount ELSE -t.amount END), 0) AS pendingBalance
        FROM customers c
        LEFT JOIN transactions t ON c.id = t.customerId
        WHERE c.name LIKE '%' || :query || '%'
        GROUP BY c.id
        ORDER BY c.name COLLATE NOCASE ASC, c.createdAt DESC
        """
    )
    fun searchCustomersWithBalance(query: String): Flow<List<CustomerBalanceRow>>

    @Query("SELECT * FROM customers WHERE id = :customerId LIMIT 1")
    suspend fun getCustomerById(customerId: Long): CustomerEntity?
}
