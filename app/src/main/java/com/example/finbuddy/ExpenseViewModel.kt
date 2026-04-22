package com.example.finbuddy

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * ViewModel that survives configuration changes (rotations, etc.).
 * All database writes are dispatched on [Dispatchers.IO] via [viewModelScope].
 */
class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val dao: ExpenseDao = ExpenseDatabase.getDatabase(application).expenseDao()

    /** LiveData list of all expenses, ordered newest first. Observed in MainActivity. */
    val allExpenses: LiveData<List<Expense>> = dao.getAllExpenses()

    /**
     * Inserts a new expense on the IO dispatcher so the main thread is never blocked.
     */
    fun insert(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(expense)
        }
    }

    /**
     * Deletes an expense by its primary key on the IO dispatcher.
     */
    fun delete(expense: Expense) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.delete(expense)
        }
    }
}
