package com.example.branchofficeproposal.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.branchofficeproposal.R
import com.example.branchofficeproposal.model.AgingAnalysisModel

class AgingStackAdapter(private val items: List<AgingAnalysisModel>) :
    RecyclerView.Adapter<AgingStackAdapter.AgingViewHolder>() {

    class AgingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvHeader: TextView = view.findViewById(R.id.tvCardHeader)
        val progress1: ProgressBar = view.findViewById(R.id.progress1)
        val progress2: ProgressBar = view.findViewById(R.id.progress2)
        val progress3: ProgressBar = view.findViewById(R.id.progress3)
        val progress4: ProgressBar = view.findViewById(R.id.progress4)
        val tvCount1: TextView = view.findViewById(R.id.tvCount1)
        val tvCount2: TextView = view.findViewById(R.id.tvCount2)
        val tvCount3: TextView = view.findViewById(R.id.tvCount3)
        val tvCount4: TextView = view.findViewById(R.id.tvCount4)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AgingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_aging_analysis, parent, false)
        return AgingViewHolder(view)
    }

    override fun onBindViewHolder(holder: AgingViewHolder, position: Int) {
        val data = items[position % items.size]
        holder.tvHeader.text = data.headerTitle
        holder.progress1.progress = data.count0to7 * 10 // Example logic
        holder.progress2.progress = data.count8to15 * 10 // Example logic
        holder.progress3.progress = data.count16to30 * 10 // Example logic
        holder.progress4.progress = data.count30Plus * 10 // Example logic
        holder.tvCount1.text = data.count0to7.toString()
        holder.tvCount2.text = data.count8to15.toString()
        holder.tvCount3.text = data.count16to30.toString()
        holder.tvCount4.text = data.count30Plus.toString()
    }

    override fun getItemCount():  Int = Int.MAX_VALUE
}