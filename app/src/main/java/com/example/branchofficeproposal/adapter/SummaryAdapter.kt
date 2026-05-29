package com.example.branchofficeproposal.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.branchofficeproposal.R
import com.example.branchofficeproposal.model.SummaryCard
import com.google.android.material.card.MaterialCardView

class SummaryAdapter(private val items: List<SummaryCard>) :
    RecyclerView.Adapter<SummaryAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cardContainer: MaterialCardView = view.findViewById(R.id.cardContainer)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvCount: TextView = view.findViewById(R.id.tvCount)
        val tvSubtext: TextView = view.findViewById(R.id.tvSubtext)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_summary_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position % items.size]
        holder.tvTitle.text = item.title
        holder.tvCount.text = item.count
        holder.tvSubtext.text = item.subtext
        holder.cardContainer.strokeColor = item.strokeColor

        // Use a wrapper or the card's inner layout for background if you want to keep the accent
        // For now, let's just set the card's inner background if possible or just the card's stroke/color
        // Looking at the layout, the LinearLayout inside the card has the background.
        // Let's adjust the layout to make it easier to change programmatically or just find that view.
        val innerLayout = holder.cardContainer.getChildAt(0)
        innerLayout.setBackgroundResource(item.accentDrawable)
    }

    override fun getItemCount(): Int = if (items.isEmpty()) 0 else Int.MAX_VALUE
}