package com.nutritrack.app.activities;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0002J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \t*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \t*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b"}, d2 = {"Lcom/nutritrack/app/activities/MealPlanActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapter", "Lcom/nutritrack/app/adapters/MealPlanAdapter;", "binding", "Lcom/nutritrack/app/databinding/ActivityMealPlanBinding;", "currentDate", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "dateFormat", "Ljava/time/format/DateTimeFormatter;", "displayFormat", "viewModel", "Lcom/nutritrack/app/viewmodels/MealPlanViewModel;", "getViewModel", "()Lcom/nutritrack/app/viewmodels/MealPlanViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "loadDataForDate", "", "date", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupButtons", "setupRecyclerView", "app_debug"})
public final class MealPlanActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.nutritrack.app.databinding.ActivityMealPlanBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private com.nutritrack.app.adapters.MealPlanAdapter adapter;
    private final java.time.format.DateTimeFormatter dateFormat = null;
    private final java.time.format.DateTimeFormatter displayFormat = null;
    private java.time.LocalDate currentDate;
    
    public MealPlanActivity() {
        super();
    }
    
    private final com.nutritrack.app.viewmodels.MealPlanViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void setupButtons() {
    }
    
    private final void loadDataForDate(java.time.LocalDate date) {
    }
}