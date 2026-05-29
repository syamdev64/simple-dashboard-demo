package com.example.branchofficeproposal.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.branchofficeproposal.R
import com.example.branchofficeproposal.model.Proposal

class ProposalAdapter(private val list: List<Proposal>) :
    RecyclerView.Adapter<ProposalAdapter.ProposalViewHolder>() {

    class ProposalViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val branchName: TextView = view.findViewById(R.id.branchName)
        val statusBadge: TextView = view.findViewById(R.id.statusBadge)
        // Add other IDs here if you want to update them dynamically
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProposalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_proposal, parent, false)
        return ProposalViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProposalViewHolder, position: Int) {
        val proposal = list[position]
        holder.branchName.text = proposal.branchName
        holder.statusBadge.text = proposal.status

        when (proposal.status) {
            "Rejected" -> {
                holder.statusBadge.setBackgroundResource(R.drawable.bg_status_red)
                holder.statusBadge.setTextColor(Color.parseColor("#B42318")) // Dark Red text
            }

            "In Approval" -> {
                holder.statusBadge.setBackgroundResource(R.drawable.bg_status_yellow)
                holder.statusBadge.setTextColor(Color.parseColor("#B54708")) // Amber text
            }

            "Completed" -> {
                holder.statusBadge.setBackgroundResource(R.drawable.bg_status_red)
                holder.statusBadge.setTextColor(Color.parseColor("#067647")) // Green text
            }

            else -> {
                holder.statusBadge.setBackgroundResource(R.drawable.bg_status_yellow)
                holder.statusBadge.setTextColor(Color.parseColor("#667085"))
            }

        }
    }

    override fun getItemCount() = list.size
}