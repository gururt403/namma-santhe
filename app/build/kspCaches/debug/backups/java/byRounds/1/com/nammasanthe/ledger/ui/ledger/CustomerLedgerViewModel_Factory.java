package com.nammasanthe.ledger.ui.ledger;

import androidx.lifecycle.SavedStateHandle;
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
public final class CustomerLedgerViewModel_Factory implements Factory<CustomerLedgerViewModel> {
  private final Provider<LedgerRepository> ledgerRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public CustomerLedgerViewModel_Factory(Provider<LedgerRepository> ledgerRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.ledgerRepositoryProvider = ledgerRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public CustomerLedgerViewModel get() {
    return newInstance(ledgerRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static CustomerLedgerViewModel_Factory create(
      Provider<LedgerRepository> ledgerRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new CustomerLedgerViewModel_Factory(ledgerRepositoryProvider, savedStateHandleProvider);
  }

  public static CustomerLedgerViewModel newInstance(LedgerRepository ledgerRepository,
      SavedStateHandle savedStateHandle) {
    return new CustomerLedgerViewModel(ledgerRepository, savedStateHandle);
  }
}
