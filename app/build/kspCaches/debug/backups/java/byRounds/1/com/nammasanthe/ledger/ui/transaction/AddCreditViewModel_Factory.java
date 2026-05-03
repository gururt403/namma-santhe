package com.nammasanthe.ledger.ui.transaction;

import com.nammasanthe.ledger.domain.repository.LedgerRepository;
import com.nammasanthe.ledger.domain.usecase.AddTransactionUseCase;
import com.nammasanthe.ledger.domain.usecase.CreateCustomerUseCase;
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
public final class AddCreditViewModel_Factory implements Factory<AddCreditViewModel> {
  private final Provider<LedgerRepository> ledgerRepositoryProvider;

  private final Provider<CreateCustomerUseCase> createCustomerUseCaseProvider;

  private final Provider<AddTransactionUseCase> addTransactionUseCaseProvider;

  public AddCreditViewModel_Factory(Provider<LedgerRepository> ledgerRepositoryProvider,
      Provider<CreateCustomerUseCase> createCustomerUseCaseProvider,
      Provider<AddTransactionUseCase> addTransactionUseCaseProvider) {
    this.ledgerRepositoryProvider = ledgerRepositoryProvider;
    this.createCustomerUseCaseProvider = createCustomerUseCaseProvider;
    this.addTransactionUseCaseProvider = addTransactionUseCaseProvider;
  }

  @Override
  public AddCreditViewModel get() {
    return newInstance(ledgerRepositoryProvider.get(), createCustomerUseCaseProvider.get(), addTransactionUseCaseProvider.get());
  }

  public static AddCreditViewModel_Factory create(
      Provider<LedgerRepository> ledgerRepositoryProvider,
      Provider<CreateCustomerUseCase> createCustomerUseCaseProvider,
      Provider<AddTransactionUseCase> addTransactionUseCaseProvider) {
    return new AddCreditViewModel_Factory(ledgerRepositoryProvider, createCustomerUseCaseProvider, addTransactionUseCaseProvider);
  }

  public static AddCreditViewModel newInstance(LedgerRepository ledgerRepository,
      CreateCustomerUseCase createCustomerUseCase, AddTransactionUseCase addTransactionUseCase) {
    return new AddCreditViewModel(ledgerRepository, createCustomerUseCase, addTransactionUseCase);
  }
}
