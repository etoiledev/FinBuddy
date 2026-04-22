package com.example.finbuddy

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.finbuddy.databinding.ActivityMainBinding
import com.example.finbuddy.databinding.DialogAddExpenseBinding
import kotlinx.coroutines.launch
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    // ──────────────────────────────────────────────────────────────────────────
    // Properties
    // ──────────────────────────────────────────────────────────────────────────

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ExpenseViewModel by viewModels()
    private lateinit var adapter: ExpenseAdapter

    /** Expense categories shown in the Spinner. */
    private val categories = listOf(
        "Food", "Transport", "Shopping", "Bills", "Health", "Entertainment", "Other"
    )

    // ──────────────────────────────────────────────────────────────────────────
    // Lifecycle
    // ──────────────────────────────────────────────────────────────────────────

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeExpenses()
        setupFab()
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Setup helpers
    // ──────────────────────────────────────────────────────────────────────────

    private fun setupRecyclerView() {
        adapter = ExpenseAdapter(onDelete = { expense ->
            // lifecycleScope.launch is used here as required; ViewModel mirrors this internally
            lifecycleScope.launch {
                viewModel.delete(expense)
            }
        })
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeExpenses() {
        viewModel.allExpenses.observe(this) { expenses ->
            adapter.submitList(expenses)
            updateHeaderAndSummary(expenses)
        }
    }

    private fun setupFab() {
        binding.fab.setOnClickListener { showAddExpenseDialog() }
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Header + Summary bar
    // ──────────────────────────────────────────────────────────────────────────

    private fun updateHeaderAndSummary(expenses: List<Expense>) {
        // ── Compute period boundaries ─────────────────────────────────────────

        // Start of today (midnight)
        val calToday = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val todayStart = calToday.timeInMillis

        // Start of current week (e.g. Sunday or Monday depending on locale)
        val calWeek = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            set(Calendar.DAY_OF_WEEK, firstDayOfWeek)
        }
        val weekStart = calWeek.timeInMillis

        // Start of current month (1st at midnight)
        val calMonth = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        val monthStart = calMonth.timeInMillis

        // ── Filter lists ──────────────────────────────────────────────────────

        val todayList  = expenses.filter { it.date >= todayStart }
        val weekList   = expenses.filter { it.date >= weekStart }
        val monthList  = expenses.filter { it.date >= monthStart }

        // ── Totals ────────────────────────────────────────────────────────────

        val todayTotal = todayList.sumOf { it.amount }
        val weekTotal  = weekList.sumOf { it.amount }
        val monthTotal = monthList.sumOf { it.amount }
        val allTotal   = expenses.sumOf { it.amount }

        // ── Update purple header ──────────────────────────────────────────────

        binding.tvTodaySpending.text = "₹%.2f".format(todayTotal)
        val count = todayList.size
        binding.tvTransactionCount.text =
            "$count transaction${if (count != 1) "s" else ""} today"

        // ── Update horizontal summary bar ─────────────────────────────────────

        binding.tvTodayTotal.text  = "₹%.2f".format(todayTotal)
        binding.tvWeekTotal.text   = "₹%.2f".format(weekTotal)
        binding.tvMonthTotal.text  = "₹%.2f".format(monthTotal)
        binding.tvAllTotal.text    = "₹%.2f".format(allTotal)
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Add-expense dialog
    // ──────────────────────────────────────────────────────────────────────────

    private fun showAddExpenseDialog() {
        val dialogBinding = DialogAddExpenseBinding.inflate(LayoutInflater.from(this))

        // Populate category spinner
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categories
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        dialogBinding.spinnerCategory.adapter = spinnerAdapter

        AlertDialog.Builder(this)
            .setTitle("Add Expense")
            .setView(dialogBinding.root)
            .setPositiveButton("Add") { _, _ ->
                val amountText = dialogBinding.etAmount.text.toString().trim()

                if (amountText.isEmpty()) {
                    Toast.makeText(this, "Please enter an amount", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val amount = amountText.toDoubleOrNull()
                if (amount == null || amount <= 0.0) {
                    Toast.makeText(this, "Please enter a valid amount", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val category = dialogBinding.spinnerCategory.selectedItem.toString()
                val note     = dialogBinding.etNote.text.toString().trim()

                val expense = Expense(
                    amount   = amount,
                    category = category,
                    note     = note,
                    date     = System.currentTimeMillis()
                )

                // lifecycleScope.launch for the DB insert as required
                lifecycleScope.launch {
                    viewModel.insert(expense)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
