package com.example.branchofficeproposal.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.branchofficeproposal.R
import com.example.branchofficeproposal.model.AgingAnalysisModel
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class GraphAdapter(private val items: List<AgingAnalysisModel>) :
    RecyclerView.Adapter<GraphAdapter.GraphViewHolder>() {

    class GraphViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvHeader: TextView = view.findViewById(R.id.tvCardHeader)
        val pieChart: PieChart = view.findViewById(R.id.agingPieChart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GraphViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_graph_chart, parent, false)
        return GraphViewHolder(view)
    }

    override fun onBindViewHolder(holder: GraphViewHolder, position: Int) {
        val data = items[position % items.size]
        holder.tvHeader.text = data.headerTitle
        setupPieChart(holder.pieChart, data)
    }

    private fun setupPieChart(chart: PieChart, data: AgingAnalysisModel) {
        val entries = ArrayList<PieEntry>()

        // Add entries only if count > 0 to avoid empty slices
        if (data.count0to7 > 0) entries.add(PieEntry(data.count0to7.toFloat(), "0-7d"))
        if (data.count8to15 > 0) entries.add(PieEntry(data.count8to15.toFloat(), "8-15d"))
        if (data.count16to30 > 0) entries.add(PieEntry(data.count16to30.toFloat(), "16-30d"))
        if (data.count30Plus > 0) entries.add(PieEntry(data.count30Plus.toFloat(), "30d+"))

        val dataSet = PieDataSet(entries, "")

        // Priority Colors: Green, Yellow, Orange, Red
        dataSet.colors = listOf(
            Color.parseColor("#32D583"), // 0-7 days
            Color.parseColor("#FDB022"), // 8-15 days
            Color.parseColor("#F38744"), // 16-30 days
            Color.parseColor("#F04438")  // 30+ days
        )

        // Styling the chart
        val pieData = PieData(dataSet)
        pieData.setValueTextSize(12f)
        pieData.setValueTextColor(Color.WHITE)

        chart.data = pieData
        chart.description.isEnabled = false
        chart.isDrawHoleEnabled = true      // Donut style
        chart.setHoleColor(Color.TRANSPARENT)
        chart.legend.isEnabled = true       // Show legend since bars are gone
        chart.setEntryLabelColor(Color.WHITE)
        chart.setEntryLabelTextSize(10f)

        // Animate the chart
        chart.animateY(1000)
        chart.invalidate()
    }

    override fun getItemCount(): Int = Int.MAX_VALUE
}