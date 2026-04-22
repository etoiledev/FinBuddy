package com.example.finbuddy

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.finbuddy.databinding.ItemExpenseBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * ListAdapter for the expenses RecyclerView.
 * Uses DiffUtil to compute incremental updates — no full list redraws.
 *
 * @param onDelete Callback invoked after the user confirms deletion.
 */
class ExpenseAdapter(
    private val onDelete: (Expense) -> Unit
) : ListAdapter<Expense, ExpenseAdapter.ExpenseViewHolder>(DIFF_CALLBACK) {

    // ──────────────────────────────────────────────────────────────────────────
    // Companion helpers
    // ──────────────────────────────────────────────────────────────────────────

    companion object {

        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Expense>() {
            override fun areItemsTheSame(oldItem: Expense, newItem: Expense): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Expense, newItem: Expense): Boolean =
                oldItem == newItem
        }

        /** Maps each category name to a representative emoji. */
        private val CATEGORY_EMOJI = mapOf(
            "Food"          to "🍔",
            "Transport"     to "🚗",
            "Shopping"      to "🛍️",
            "Bills"         to "📄",
            "Health"        to "💊",
            "Entertainment" to "🎬",
            "Other"         to "📦"
        )

        private val DATE_FORMAT = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Adapter overrides
    // ──────────────────────────────────────────────────────────────────────────

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val binding = ItemExpenseBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ExpenseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // ──────────────────────────────────────────────────────────────────────────
    // ViewHolder
    // ──────────────────────────────────────────────────────────────────────────

    inner class ExpenseViewHolder(
        private val binding: ItemExpenseBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(expense: Expense) {
            val emoji = CATEGORY_EMOJI[expense.category] ?: "📦"
            binding.tvCategory.text = "$emoji  ${expense.category}"
            binding.tvNote.text     = expense.note.ifEmpty { "No note" }
            binding.tvDate.text     = DATE_FORMAT.format(Date(expense.date))
            binding.tvAmount.text   = "₹%.2f".format(expense.amount)

            binding.btnDelete.setOnClickListener {
                // Show confirmation before calling the delete callback
                AlertDialog.Builder(binding.root.context)
                    .setTitle("Delete Expense")
                    .setMessage("Remove this ₹%.2f ${expense.category} expense?".format(expense.amount))
                    .setPositiveButton("Delete") { _, _ -> onDelete(expense) }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        }
    }
}
