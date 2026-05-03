package com.nammasanthe.ledger.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nammasanthe.ledger.data.local.converter.TransactionTypeConverter
import com.nammasanthe.ledger.data.local.dao.CustomerDao
import com.nammasanthe.ledger.data.local.dao.TransactionDao
import com.nammasanthe.ledger.data.local.entity.CustomerEntity
import com.nammasanthe.ledger.data.local.entity.LedgerTransactionEntity

@Database(
    entities = [CustomerEntity::class, LedgerTransactionEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(TransactionTypeConverter::class)
abstract class LedgerDatabase : RoomDatabase() {
    abstract fun customerDao(): CustomerDao
    abstract fun transactionDao(): TransactionDao
}
