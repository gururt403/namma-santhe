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
public final class GetDailySummaryUseCase_Factory implements Factory<GetDailySummaryUseCase> {
  private final Provider<LedgerRepository> ledgerRepositoryProvider;

  public GetDailySummaryUseCase_Factory(Provider<LedgerRepository> ledgerRepositoryProvider) {
    this.ledgerRepositoryProvider = ledgerRepositoryProvider;
  }

  @Override
  public GetDailySummaryUseCase get() {
    return newInstance(ledgerRepositoryProvider.get());
  }

  public static GetDailySummaryUseCase_Factory create(
      Provider<LedgerRepository> ledgerRepositoryProvider) {
    return new GetDailySummaryUseCase_Factory(ledgerRepositoryProvider);
  }

  public static GetDailySummaryUseCase newInstance(LedgerRepository ledgerRepository) {
    return new GetDailySummaryUseCase(ledgerRepository);
  }
}
