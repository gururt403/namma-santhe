package com.nammasanthe.ledger.domain.usecase;

import com.nammasanthe.ledger.domain.repository.LedgerRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class AddTransactionUseCase_Factory implements Factory<AddTransactionUseCase> {
  private final Provider<LedgerRepository> ledgerRepositoryProvider;

  public AddTransactionUseCase_Factory(Provider<LedgerRepository> ledgerRepositoryProvider) {
    this.ledgerRepositoryProvider = ledgerRepositoryProvider;
  }

  @Override
  public AddTransactionUseCase get() {
    return newInstance(ledgerRepositoryProvider.get());
  }

  public static AddTransactionUseCase_Factory create(
      Provider<LedgerRepository> ledgerRepositoryProvider) {
    return new AddTransactionUseCase_Factory(ledgerRepositoryProvider);
  }

  public static AddTransactionUseCase newInstance(LedgerRepository ledgerRepository) {
    return new AddTransactionUseCase(ledgerRepository);
  }
}
