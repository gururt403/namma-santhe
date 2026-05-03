package com.nammasanthe.ledger.ui.home;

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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<LedgerRepository> ledgerRepositoryProvider;

  public HomeViewModel_Factory(Provider<LedgerRepository> ledgerRepositoryProvider) {
    this.ledgerRepositoryProvider = ledgerRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(ledgerRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<LedgerRepository> ledgerRepositoryProvider) {
    return new HomeViewModel_Factory(ledgerRepositoryProvider);
  }

  public static HomeViewModel newInstance(LedgerRepository ledgerRepository) {
    return new HomeViewModel(ledgerRepository);
  }
}
