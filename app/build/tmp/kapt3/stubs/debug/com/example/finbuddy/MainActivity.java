package com.example.finbuddy;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\u0016\u0010\u0018\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001b"}, d2 = {"Lcom/example/finbuddy/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapter", "Lcom/example/finbuddy/ExpenseAdapter;", "binding", "Lcom/example/finbuddy/databinding/ActivityMainBinding;", "categories", "", "", "viewModel", "Lcom/example/finbuddy/ExpenseViewModel;", "getViewModel", "()Lcom/example/finbuddy/ExpenseViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "observeExpenses", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupFab", "setupRecyclerView", "showAddExpenseDialog", "updateHeaderAndSummary", "expenses", "Lcom/example/finbuddy/Expense;", "app_debug"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.example.finbuddy.databinding.ActivityMainBinding binding;
    @org.jetbrains.annotations.NotNull
    private final kotlin.Lazy viewModel$delegate = null;
    private com.example.finbuddy.ExpenseAdapter adapter;
    
    /**
     * Expense categories shown in the Spinner.
     */
    @org.jetbrains.annotations.NotNull
    private final java.util.List<java.lang.String> categories = null;
    
    public MainActivity() {
        super();
    }
    
    private final com.example.finbuddy.ExpenseViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void observeExpenses() {
    }
    
    private final void setupFab() {
    }
    
    private final void updateHeaderAndSummary(java.util.List<com.example.finbuddy.Expense> expenses) {
    }
    
    private final void showAddExpenseDialog() {
    }
}