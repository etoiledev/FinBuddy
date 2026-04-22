package com.example.finbuddy

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing a single expense record.
 *
 * @param id       Auto-generated primary key.
 * @param amount   Amount spent (Double, e.g. 149.99).
 * @param category One of: Food, Transport, Shopping, Bills, Health, Entertainment, Other.
 * @param note     Optional user note (may be empty string).
 * @param date     Unix epoch in milliseconds (System.currentTimeMillis()).
 */
@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amount: Double,
    val category: String,
    val note: String,
    val date: Long
)
