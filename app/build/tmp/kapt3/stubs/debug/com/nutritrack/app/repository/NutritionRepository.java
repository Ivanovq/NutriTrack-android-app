package com.nutritrack.app.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aJ&\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\"0!2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0!2\u0006\u0010\u0018\u001a\u00020\u0019J\u001a\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\"0!2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0!2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0!2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0!2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0!2\u0006\u0010\u0018\u001a\u00020\u0019J\u001c\u0010+\u001a\u00020\u000e2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\"H\u0086@\u00a2\u0006\u0002\u0010-R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2 = {"Lcom/nutritrack/app/repository/NutritionRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "api", "Lcom/nutritrack/app/api/SpoonacularApi;", "calorieLogDao", "Lcom/nutritrack/app/db/CalorieLogDao;", "db", "Lcom/nutritrack/app/db/AppDatabase;", "mealPlanDao", "Lcom/nutritrack/app/db/MealPlanDao;", "addLog", "", "log", "Lcom/nutritrack/app/db/CalorieLogEntity;", "(Lcom/nutritrack/app/db/CalorieLogEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteLog", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMealItem", "deleteMealsForDate", "date", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateMealPlan", "Lcom/nutritrack/app/models/MealPlanResponse;", "targetCalories", "diet", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLogsForDate", "Landroidx/lifecycle/LiveData;", "", "getMealCaloriesForDate", "", "getMealsForDate", "Lcom/nutritrack/app/db/MealPlanEntity;", "getTotalCalories", "getTotalCarbs", "getTotalFat", "getTotalProtein", "saveMeals", "items", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class NutritionRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nutritrack.app.api.SpoonacularApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nutritrack.app.db.AppDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nutritrack.app.db.MealPlanDao mealPlanDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nutritrack.app.db.CalorieLogDao calorieLogDao = null;
    
    public NutritionRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object generateMealPlan(@org.jetbrains.annotations.Nullable()
    java.lang.Integer targetCalories, @org.jetbrains.annotations.Nullable()
    java.lang.String diet, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nutritrack.app.models.MealPlanResponse> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.nutritrack.app.db.MealPlanEntity>> getMealsForDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveMeals(@org.jetbrains.annotations.NotNull()
    java.util.List<com.nutritrack.app.db.MealPlanEntity> items, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteMealItem(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getMealCaloriesForDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.nutritrack.app.db.CalorieLogEntity>> getLogsForDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteMealsForDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addLog(@org.jetbrains.annotations.NotNull()
    com.nutritrack.app.db.CalorieLogEntity log, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteLog(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getTotalCalories(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getTotalProtein(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getTotalCarbs(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getTotalFat(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
}