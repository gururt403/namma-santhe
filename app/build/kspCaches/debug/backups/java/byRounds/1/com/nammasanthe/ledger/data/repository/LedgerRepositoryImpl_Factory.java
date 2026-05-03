package com.nammasanthe.ledger.data.repository;

import com.nammasanthe.ledger.data.local.dao.CustomerDao;
import com.nammasanthe.ledger.data.local.dao.TransactionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class LedgerRepositoryImpl_Factory implements Factory<LedgerRepositoryImpl> {
  private final Provider<CustomerDao> customerDaoProvider;

  private final Provider<TransactionDao> transactionDaoProvider;

  public LedgerRepositoryImpl_Factory(Provider<CustomerDao> customerDaoProvider,
      Provider<TransactionDao> transactionDaoProvider) {
    this.customerDaoProvider = customerDaoProvider;
    this.transactionDaoProvider = transactionDaoProvider;
  }

  @Override
  public LedgerRepositoryImpl get() {
    return newInstance(customerDaoProvider.get(), transactionDaoProvider.get());
  }

  public static LedgerRepositoryImpl_Factory create(Provider<CustomerDao> customerDaoProvider,
      Provider<TransactionDao> transactionDaoProvider) {
    return new LedgerRepositoryImpl_Factory(customerDaoProvider, transactionDaoProvider);
  }

  public static LedgerRepositoryImpl newInstance(CustomerDao customerDao,
      TransactionDao transactionDao) {
    return new LedgerRepositoryImpl(customerDao, transactionDao);
  }
}
