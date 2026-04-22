package com.example.finbuddy;

/**
 * ViewModel that survives configuration changes (rotations, etc.).
 * All database writes are dispatched on [Dispatchers.IO] via [viewModelScope].
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/example/finbuddy/ExpenseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "allExpenses", "Landroidx/lifecycle/LiveData;", "", "Lcom/example/finbuddy/Expense;", "getAllExpenses", "()Landroidx/lifecycle/LiveData;", "dao", "Lcom/example/finbuddy/ExpenseDao;", "delete", "", "expense", "insert", "app_debug"})
public final class ExpenseViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.example.finbuddy.ExpenseDao dao = null;
    
    /**
     * LiveData list of all expenses, ordered newest first. Observed in MainActivity.
     */
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.example.finbuddy.Expense>> allExpenses = null;
    
    public ExpenseViewModel(@org.jetbrains.annotations.NotNull
    android.app.Application application) {
        super(null);
    }
    
    /**
     * LiveData list of all expenses, ordered newest first. Observed in MainActivity.
     */
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.example.finbuddy.Expense>> getAllExpenses() {
        return null;
    }
    
    /**
     * Inserts a new expense on the IO dispatcher so the main thread is never blocked.
     */
    public final void insert(@org.jetbrains.annotations.NotNull
    com.example.finbuddy.Expense expense) {
    }
    
    /**
     * Deletes an expense by its primary key on the IO dispatcher.
     */
    public final void delete(@org.jetbrains.annotations.NotNull
    com.example.finbuddy.Expense expense) {
    }
}