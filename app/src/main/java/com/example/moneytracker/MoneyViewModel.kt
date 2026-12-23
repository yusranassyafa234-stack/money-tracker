package com.example.moneytracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import java.util.Calendar

data class MonthYear(val month: Int, val year: Int) // month: 0-11

class MoneyViewModel(application: Application) : AndroidViewModel(application) {

    private val store = TransactionStore(application)
    private val monthNames = arrayOf(
        "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    )

    private val allTransactions = MutableLiveData<MutableList<Transaction>>()
    private val monthYear = MutableLiveData<MonthYear>()

    val monthLabel = MediatorLiveData<String>()
    val filteredTransactions = MediatorLiveData<List<Transaction>>()
    val totalIncome = MediatorLiveData<Long>()
    val totalExpense = MediatorLiveData<Long>()
    val expenseByCategory = MediatorLiveData<Map<String, Long>>()

    init {
        allTransactions.value = store.loadAll()
        val cal = Calendar.getInstance()
        monthYear.value = MonthYear(cal.get(Calendar.MONTH), cal.get(Calendar.YEAR))

        val recompute = { _: Any? -> recomputeAll() }
        filteredTransactions.addSource(allTransactions, recompute)
        filteredTransactions.addSource(monthYear, recompute)
        monthLabel.addSource(monthYear) { my -> monthLabel.value = "${monthNames[my.month]} ${my.year}" }

        recomputeAll()
    }

    private fun recomputeAll() {
        val my = monthYear.value ?: return
        val all = allTransactions.value ?: return
        val cal = Calendar.getInstance()

        val filtered = all.filter {
            cal.timeInMillis = it.timestamp
            cal.get(Calendar.MONTH) == my.month && cal.get(Calendar.YEAR) == my.year
        }.sortedByDescending { it.timestamp }

        filteredTransactions.value = filtered
        totalIncome.value = filtered.filter { it.type == "INCOME" }.sumOf { it.amount }
        totalExpense.value = filtered.filter { it.type == "EXPENSE" }.sumOf { it.amount }
        expenseByCategory.value = filtered
            .filter { it.type == "EXPENSE" }
            .groupBy { it.category }
            .mapValues { entry -> entry.value.sumOf { it.amount } }
    }

    fun addTransaction(title: String, amount: Long, type: String, category: String) {
        val list = allTransactions.value ?: mutableListOf()
        list.add(0, Transaction(store.nextId(), title, amount, type, category, System.currentTimeMillis()))
        allTransactions.value = list
        store.saveAll(list)
    }

    fun deleteTransaction(transaction: Transaction) {
        val list = allTransactions.value ?: return
        list.removeAll { it.id == transaction.id }
        allTransactions.value = list
        store.saveAll(list)
    }

    fun nextMonth() {
        val my = monthYear.value ?: return
        monthYear.value = if (my.month == 11) MonthYear(0, my.year + 1) else MonthYear(my.month + 1, my.year)
    }

    fun prevMonth() {
        val my = monthYear.value ?: return
        monthYear.value = if (my.month == 0) MonthYear(11, my.year - 1) else MonthYear(my.month - 1, my.year)
    }
}
