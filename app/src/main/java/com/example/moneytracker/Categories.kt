package com.example.moneytracker

object Categories {
    val income = listOf("Gaji", "Bonus", "Hadiah", "Investasi", "Lainnya")
    val expense = listOf("Makanan", "Transport", "Belanja", "Tagihan", "Hiburan", "Kesehatan", "Pendidikan", "Lainnya")

    fun forType(type: String): List<String> = if (type == "INCOME") income else expense

    // Warna tetap per kategori, dipakai di pie chart biar konsisten tiap render
    val colors: Map<String, Int> = mapOf(
        "Makanan" to android.graphics.Color.parseColor("#FF7043"),
        "Transport" to android.graphics.Color.parseColor("#42A5F5"),
        "Belanja" to android.graphics.Color.parseColor("#AB47BC"),
        "Tagihan" to android.graphics.Color.parseColor("#FFCA28"),
        "Hiburan" to android.graphics.Color.parseColor("#26A69A"),
        "Kesehatan" to android.graphics.Color.parseColor("#EC407A"),
        "Pendidikan" to android.graphics.Color.parseColor("#5C6BC0"),
        "Lainnya" to android.graphics.Color.parseColor("#78909C")
    )

    fun colorFor(category: String): Int =
        colors[category] ?: android.graphics.Color.parseColor("#78909C")
}
