package com.example.moneytracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TransactionListFragment : Fragment(R.layout.fragment_list) {

    private val viewModel: MoneyViewModel by activityViewModels()
    private lateinit var adapter: TransactionAdapter
    private val data = mutableListOf<Transaction>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerView)
        val tvEmpty: TextView = view.findViewById(R.id.tvEmpty)

        adapter = TransactionAdapter(data) { transaction -> confirmDelete(transaction) }
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        viewModel.filteredTransactions.observe(viewLifecycleOwner) { list ->
            adapter.updateData(list)
            tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun confirmDelete(transaction: Transaction) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus transaksi?")
            .setMessage("\"${transaction.title}\" akan dihapus.")
            .setPositiveButton("Hapus") { dialog, _ ->
                viewModel.deleteTransaction(transaction)
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
