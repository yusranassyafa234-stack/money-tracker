package com.example.moneytracker

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.Legend
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.PercentFormatter
import java.text.NumberFormat
import java.util.Locale

class TransactionChartFragment : Fragment(R.layout.fragment_chart) {

    private val viewModel: MoneyViewModel by activityViewModels()
    private val rupiah = NumberFormat.getCurrencyInstance(Locale("in", "ID"))

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val pieChart: PieChart = view.findViewById(R.id.pieChart)
        val tvNoData: TextView = view.findViewById(R.id.tvNoData)
        val tvTotalExpense: TextView = view.findViewById(R.id.tvTotalExpenseChart)

        setupChartStyle(pieChart)

        viewModel.expenseByCategory.observe(viewLifecycleOwner) { map ->
            if (map.isEmpty()) {
                pieChart.visibility = View.GONE
                tvNoData.visibility = View.VISIBLE
            } else {
                pieChart.visibility = View.VISIBLE
                tvNoData.visibility = View.GONE

                val entries = map.entries
                    .sortedByDescending { it.value }
                    .map { PieEntry(it.value.toFloat(), it.key) }
                val colors = map.keys.sortedByDescending { map[it] }.map { Categories.colorFor(it) }

                val dataSet = PieDataSet(entries, "")
                dataSet.colors = colors
                dataSet.valueTextSize = 12f
                dataSet.valueTextColor = Color.WHITE
                dataSet.sliceSpace = 2f

                val pieData = PieData(dataSet)
                pieData.setValueFormatter(PercentFormatter(pieChart))
                pieChart.data = pieData
                pieChart.animateY(600)
                pieChart.invalidate()
            }

            val total = map.values.sum()
            tvTotalExpense.text = "Total pengeluaran bulan ini: ${rupiah.format(total)}"
        }
    }

    private fun setupChartStyle(pieChart: PieChart) {
        pieChart.description.isEnabled = false
        pieChart.isDrawHoleEnabled = true
        pieChart.holeRadius = 45f
        pieChart.setHoleColor(Color.WHITE)
        pieChart.setUsePercentValues(true)
        pieChart.setEntryLabelColor(Color.BLACK)
        pieChart.setEntryLabelTextSize(11f)
        pieChart.legend.orientation = Legend.LegendOrientation.HORIZONTAL
        pieChart.legend.verticalAlignment = Legend.LegendVerticalAlignment.BOTTOM
        pieChart.legend.horizontalAlignment = Legend.LegendHorizontalAlignment.CENTER
        pieChart.legend.textSize = 11f
        pieChart.setExtraOffsets(8f, 8f, 8f, 8f)
    }
}
