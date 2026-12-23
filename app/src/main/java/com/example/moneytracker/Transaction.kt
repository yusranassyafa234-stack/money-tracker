package com.example.moneytracker

data class Transaction(
    val id: Long,
    val title: String,
    val amount: Long,     // selalu positif, tipe yang menentukan tambah/kurang
    val type: String,      // "INCOME" atau "EXPENSE"
    val category: String,
    val timestamp: Long
)
