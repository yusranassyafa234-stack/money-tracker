package com.example.moneytracker

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class TransactionStore(context: Context) {

    private val prefs = context.getSharedPreferences("money_tracker_prefs", Context.MODE_PRIVATE)
    private val KEY_DATA = "transactions"
    private val KEY_NEXT_ID = "next_id"

    fun loadAll(): MutableList<Transaction> {
        val raw = prefs.getString(KEY_DATA, null) ?: return mutableListOf()
        val arr = JSONArray(raw)
        val result = mutableListOf<Transaction>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            result.add(
                Transaction(
                    id = o.getLong("id"),
                    title = o.getString("title"),
                    amount = o.getLong("amount"),
                    type = o.getString("type"),
                    // data lama (sebelum fitur kategori) tidak punya field ini - default "Lainnya"
                    category = o.optString("category", "Lainnya"),
                    timestamp = o.getLong("timestamp")
                )
            )
        }
        return result
    }

    fun saveAll(list: List<Transaction>) {
        val arr = JSONArray()
        for (t in list) {
            val o = JSONObject()
            o.put("id", t.id)
            o.put("title", t.title)
            o.put("amount", t.amount)
            o.put("type", t.type)
            o.put("category", t.category)
            o.put("timestamp", t.timestamp)
            arr.put(o)
        }
        prefs.edit().putString(KEY_DATA, arr.toString()).apply()
    }

    fun nextId(): Long {
        val id = prefs.getLong(KEY_NEXT_ID, 1L)
        prefs.edit().putLong(KEY_NEXT_ID, id + 1).apply()
        return id
    }
}
