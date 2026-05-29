import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.branchofficeproposal.MainActivity
import com.example.branchofficeproposal.R
import com.google.android.material.card.MaterialCardView

class BranchAdapter() :
    RecyclerView.Adapter<BranchAdapter.BranchViewHolder>() {

    class BranchViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvUniqueId: TextView = view.findViewById(R.id.tvUniqueId)
        val tvBranchId: TextView = view.findViewById(R.id.tvBranchId)
        val tvBranchName: TextView = view.findViewById(R.id.tvBranchName)
        val click: MaterialCardView = view.findViewById(R.id.click)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BranchViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_branch, parent, false)
        return BranchViewHolder(view)
    }

    override fun onBindViewHolder(holder: BranchViewHolder, position: Int) {
        //  val branch = branches[position]
//        holder.tvUniqueId.text = "UID: ${branch.uniqueId}"
//        holder.tvBranchId.text = "Branch ID: ${branch.branchId}"
//        holder.tvBranchName.text = branch.branchName
        holder.click.setOnClickListener {
            val intent = Intent(holder.itemView.context, MainActivity::class.java)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = 10
}