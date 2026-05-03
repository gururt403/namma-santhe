package com.nammasanthe.ledger.di

import com.nammasanthe.ledger.data.repository.LedgerRepositoryImpl
import com.nammasanthe.ledger.domain.repository.LedgerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindLedgerRepository(impl: LedgerRepositoryImpl): LedgerRepository
}
