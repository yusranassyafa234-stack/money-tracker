package com.example.moneytracker

import android.app.AlertDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val viewModel: MoneyViewModel by viewModels()
    private val rupiah = NumberFormat.getCurrencyInstance(Locale("in", "ID"))

    private lateinit var tvSaldo: TextView
    private lateinit var tvPemasukan: TextView
    private lateinit var tvPengeluaran: TextView
    private lateinit var tvMonthLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvSaldo = findViewById(R.id.tvSaldo)
        tvPemasukan = findViewById(R.id.tvPemasukan)
        tvPengeluaran = findViewById(R.id.tvPengeluaran)
        tvMonthLabel = findViewById(R.id.tvMonthLabel)

        findViewById<android.view.View>(R.id.btnPrevMonth).setOnClickListener { viewModel.prevMonth() }
        findViewById<android.view.View>(R.id.btnNextMonth).setOnClickListener { viewModel.nextMonth() }

        findViewById<android.view.View>(R.id.btnPemasukan).setOnClickListener {
            showInputDialog("INCOME", "Tambah Pemasukan")
        }
        findViewById<android.view.View>(R.id.btnPengeluaran).setOnClickListener {
            showInputDialog("EXPENSE", "Tambah Pengeluaran")
        }

        val viewPager: ViewPager2 = findViewById(R.id.viewPager)
        val tabLayout: TabLayout = findViewById(R.id.tabLayout)
        viewPager.adapter = MainPagerAdapter(this)
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = if (position == 0) "Riwayat" else "Grafik"
        }.attach()

        viewModel.monthLabel.observe(this) { tvMonthLabel.text = it }
        viewModel.totalIncome.observe(this) { income ->
            tvPemasukan.text = rupiah.format(income)
            recomputeSaldo()
        }
        viewModel.totalExpense.observe(this) { expense ->
            tvPengeluaran.text = rupiah.format(expense)
            recomputeSaldo()
        }
    }

    private fun recomputeSaldo() {
        val income = viewModel.totalIncome.value ?: 0L
        val expense = viewModel.totalExpense.value ?: 0L
        tvSaldo.text = rupiah.format(income - expense)
    }

    private fun showInputDialog(type: String, dialogTitle: String) {
        val view = layoutInflater.inflate(R.layout.dialog_add_transaction, null)
        val etTitle = view.findViewById<EditText>(R.id.etTitle)
        val etAmount = view.findViewById<EditText>(R.id.etAmount)
        val spinnerCategory = view.findViewById<Spinner>(R.id.spinnerCategory)

        val categories = Categories.forType(type)
        spinnerCategory.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)

        AlertDialog.Builder(this)
            .setTitle(dialogTitle)
            .setView(view)
            .setPositiveButton("Simpan") { dialog, _ ->
                val title = etTitle.text.toString().trim()
                val amountText = etAmount.text.toString().trim()
                val category = spinnerCategory.selectedItem as String

                if (title.isEmpty() || amountText.isEmpty()) {
                    Toast.makeText(this, "Nama dan jumlah wajib diisi", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                    return@setPositiveButton
                }

                val amount = amountText.toLongOrNull()
                if (amount == null || amount <= 0) {
                    Toast.makeText(this, "Jumlah harus berupa angka lebih dari 0", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                    return@setPositiveButton
                }

                viewModel.addTransaction(title, amount, type, category)
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
