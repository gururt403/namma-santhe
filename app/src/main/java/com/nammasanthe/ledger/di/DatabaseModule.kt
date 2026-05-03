package com.nammasanthe.ledger.di

import android.content.Context
import androidx.room.Room
import com.nammasanthe.ledger.data.local.LedgerDatabase
import com.nammasanthe.ledger.data.local.dao.CustomerDao
import com.nammasanthe.ledger.data.local.dao.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): LedgerDatabase {
        return Room.databaseBuilder(context, LedgerDatabase::class.java, "namma_santhe_ledger.db")
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideCustomerDao(database: LedgerDatabase): CustomerDao = database.customerDao()

    @Provides
    fun provideTransactionDao(database: LedgerDatabase): TransactionDao = database.transactionDao()
}
