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
public final class CreateCustomerUseCase_Factory implements Factory<CreateCustomerUseCase> {
  private final Provider<LedgerRepository> ledgerRepositoryProvider;

  public CreateCustomerUseCase_Factory(Provider<LedgerRepository> ledgerRepositoryProvider) {
    this.ledgerRepositoryProvider = ledgerRepositoryProvider;
  }

  @Override
  public CreateCustomerUseCase get() {
    return newInstance(ledgerRepositoryProvider.get());
  }

  public static CreateCustomerUseCase_Factory create(
      Provider<LedgerRepository> ledgerRepositoryProvider) {
    return new CreateCustomerUseCase_Factory(ledgerRepositoryProvider);
  }

  public static CreateCustomerUseCase newInstance(LedgerRepository ledgerRepository) {
    return new CreateCustomerUseCase(ledgerRepository);
  }
}
