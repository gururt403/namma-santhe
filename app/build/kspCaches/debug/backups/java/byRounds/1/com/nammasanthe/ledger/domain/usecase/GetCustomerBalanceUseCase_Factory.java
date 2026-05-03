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
public final class GetCustomerBalanceUseCase_Factory implements Factory<GetCustomerBalanceUseCase> {
  private final Provider<LedgerRepository> ledgerRepositoryProvider;

  public GetCustomerBalanceUseCase_Factory(Provider<LedgerRepository> ledgerRepositoryProvider) {
    this.ledgerRepositoryProvider = ledgerRepositoryProvider;
  }

  @Override
  public GetCustomerBalanceUseCase get() {
    return newInstance(ledgerRepositoryProvider.get());
  }

  public static GetCustomerBalanceUseCase_Factory create(
      Provider<LedgerRepository> ledgerRepositoryProvider) {
    return new GetCustomerBalanceUseCase_Factory(ledgerRepositoryProvider);
  }

  public static GetCustomerBalanceUseCase newInstance(LedgerRepository ledgerRepository) {
    return new GetCustomerBalanceUseCase(ledgerRepository);
  }
}
