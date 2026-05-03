package com.nammasanthe.ledger.di;

import com.nammasanthe.ledger.data.local.LedgerDatabase;
import com.nammasanthe.ledger.data.local.dao.CustomerDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class DatabaseModule_ProvideCustomerDaoFactory implements Factory<CustomerDao> {
  private final Provider<LedgerDatabase> databaseProvider;

  public DatabaseModule_ProvideCustomerDaoFactory(Provider<LedgerDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CustomerDao get() {
    return provideCustomerDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideCustomerDaoFactory create(
      Provider<LedgerDatabase> databaseProvider) {
    return new DatabaseModule_ProvideCustomerDaoFactory(databaseProvider);
  }

  public static CustomerDao provideCustomerDao(LedgerDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCustomerDao(database));
  }
}
