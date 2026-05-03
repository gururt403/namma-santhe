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
public final class RecordPaymentViewModel_Factory implements Factory<RecordPaymentViewModel> {
  private final Provider<LedgerRepository> ledgerRepositoryProvider;

  private final Provider<CreateCustomerUseCase> createCustomerUseCaseProvider;

  private final Provider<AddTransactionUseCase> addTransactionUseCaseProvider;

  public RecordPaymentViewModel_Factory(Provider<LedgerRepository> ledgerRepositoryProvider,
      Provider<CreateCustomerUseCase> createCustomerUseCaseProvider,
      Provider<AddTransactionUseCase> addTransactionUseCaseProvider) {
    this.ledgerRepositoryProvider = ledgerRepositoryProvider;
    this.createCustomerUseCaseProvider = createCustomerUseCaseProvider;
    this.addTransactionUseCaseProvider = addTransactionUseCaseProvider;
  }

  @Override
  public RecordPaymentViewModel get() {
    return newInstance(ledgerRepositoryProvider.get(), createCustomerUseCaseProvider.get(), addTransactionUseCaseProvider.get());
  }

  public static RecordPaymentViewModel_Factory create(
      Provider<LedgerRepository> ledgerRepositoryProvider,
      Provider<CreateCustomerUseCase> createCustomerUseCaseProvider,
      Provider<AddTransactionUseCase> addTransactionUseCaseProvider) {
    return new RecordPaymentViewModel_Factory(ledgerRepositoryProvider, createCustomerUseCaseProvider, addTransactionUseCaseProvider);
  }

  public static RecordPaymentViewModel newInstance(LedgerRepository ledgerRepository,
      CreateCustomerUseCase createCustomerUseCase, AddTransactionUseCase addTransactionUseCase) {
    return new RecordPaymentViewModel(ledgerRepository, createCustomerUseCase, addTransactionUseCase);
  }
}
