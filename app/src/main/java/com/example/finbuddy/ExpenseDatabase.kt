package com.example.finbuddy

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Singleton Room database for the app.
 *
 * Increment [version] and provide a Migration whenever the schema changes.
 */
@Database(
    entities = [Expense::class],
    version = 1,
    exportSchema = false
)
abstract class ExpenseDatabase : RoomDatabase() {

    abstract fun expenseDao(): ExpenseDao

    companion object {
        // Volatile: ensures the value is always read from main memory, never from CPU cache.
        @Volatile
        private var INSTANCE: ExpenseDatabase? = null

        fun getDatabase(context: Context): ExpenseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ExpenseDatabase::class.java,
                    "finbuddy_expense_database"
                )
                    .fallbackToDestructiveMigration() // For development only; use Migrations in production.
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
