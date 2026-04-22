package com.example.finbuddy

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ExpenseDao {

    /**
     * Inserts a new expense. If somehow a conflict occurs, the incoming row replaces the old one.
     * Must be called from a coroutine (suspend fun).
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: Expense)

    /**
     * Deletes the given expense by its primary key.
     * Must be called from a coroutine (suspend fun).
     */
    @Delete
    suspend fun delete(expense: Expense)

    /**
     * Returns all expenses ordered newest-first, wrapped in LiveData so the UI
     * automatically reacts to any database changes.
     */
    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): LiveData<List<Expense>>
}
