package com.nammasanthe.ledger.ui.summary;

import com.nammasanthe.ledger.domain.usecase.GetDailySummaryUseCase;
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
public final class DailySummaryViewModel_Factory implements Factory<DailySummaryViewModel> {
  private final Provider<GetDailySummaryUseCase> getDailySummaryUseCaseProvider;

  public DailySummaryViewModel_Factory(
      Provider<GetDailySummaryUseCase> getDailySummaryUseCaseProvider) {
    this.getDailySummaryUseCaseProvider = getDailySummaryUseCaseProvider;
  }

  @Override
  public DailySummaryViewModel get() {
    return newInstance(getDailySummaryUseCaseProvider.get());
  }

  public static DailySummaryViewModel_Factory create(
      Provider<GetDailySummaryUseCase> getDailySummaryUseCaseProvider) {
    return new DailySummaryViewModel_Factory(getDailySummaryUseCaseProvider);
  }

  public static DailySummaryViewModel newInstance(GetDailySummaryUseCase getDailySummaryUseCase) {
    return new DailySummaryViewModel(getDailySummaryUseCase);
  }
}
