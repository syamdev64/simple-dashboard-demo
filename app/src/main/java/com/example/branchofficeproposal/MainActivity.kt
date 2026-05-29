package com.example.branchofficeproposal

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.branchofficeproposal.databinding.ActivityMainBinding
import com.google.android.material.checkbox.MaterialCheckBox

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    private var expandedA = false
    private var expandedB = false
    private var expandedC = false
    private var expandedD = false
    private var expandedE = false
    private var expandedF = false
    private var expandedG = false
    private var expandedH = false

    private lateinit var allCheckBoxes: List<MaterialCheckBox>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.backbutton.setOnClickListener {
            finish()
        }
        binding.isExpandedA = expandedA
        binding.isExpandedB = expandedB
        binding.isExpandedC = expandedC
        binding.isExpandedD = expandedD
        binding.isExpandedE = expandedE
        binding.isExpandedF = expandedF
        binding.isExpandedG = expandedG
        binding.isExpandedH = expandedH

        // 1. Initialize Checkbox List (Add all your XML IDs here)
        allCheckBoxes = listOf(
            binding.cbA1,
            binding.cbA2,
            binding.cbA3,
            binding.cbA4,
            binding.cbA5,
            binding.cbA6,
            binding.cbA7,
            binding.cbA8,
            binding.cbA9,
            binding.cbA10,
            binding.cbA11,
            binding.cbA12,
            binding.cbA13,
            binding.cbA14,
            binding.cbA15,
            binding.cbB1,
            binding.cbB2,
            binding.cbB3,
            binding.cbB4,
            binding.cbB5,
            binding.cbB6,
            binding.cbB7,
            binding.cbB8,
            binding.cbB9,
            binding.cbC1,
            binding.cbC2,
            binding.cbC3,
            binding.cbD1,
            binding.cbD2,
            binding.cbD3,
            binding.cbD4,
            binding.cbD5,
            binding.cbD6,
            binding.cbD7,
            binding.cbE1,
            binding.cbE2,
            binding.cbE3,
            binding.cbE4,
            binding.cbE5,
            binding.cbE6,
            binding.cbE7,
            binding.cbE8,
            binding.cbE9,
            binding.cbE10,
            binding.cbE11,
            binding.cbE12,
            binding.cbF1,
            binding.cbF2,
            binding.cbF3,
            binding.cbF4,
            binding.cbF5,
            binding.cbG1,
            binding.cbG2,
            binding.cbG3,
            binding.cbG4,
            binding.cbG5,
            binding.cbG6,
            binding.cbH1,
            binding.cbH2
        )

        // 2. Setup initial UI state
        updateBinding()

        // 3. Setup Header Click Listeners
        setupHeaderClicks()

        // 4. Setup Checkbox Listeners to update Summary counts
        allCheckBoxes.forEach { cb ->
            cb.setOnCheckedChangeListener { _, _ ->
                updateSummaryCounters()
            }
        }

        // 5. Setup Summary Click Logic
        setupSummaryClicks()

        // Initial count update
        updateSummaryCounters()
        // Header A
        binding.headerA.setOnClickListener {
            val nextState = !expandedA
            closeAll()
            expandedA = nextState
            updateBinding()
        }

        // Header B
        binding.headerB.setOnClickListener {
            val nextState = !expandedB
            closeAll()
            expandedB = nextState
            updateBinding()
        }

        // Header C
        binding.headerC.setOnClickListener {
            val nextState = !expandedC
            closeAll()
            expandedC = nextState
            updateBinding()
        }

        // Header D
        binding.headerD.setOnClickListener {
            val nextState = !expandedD
            closeAll()
            expandedD = nextState
            updateBinding()
        }

        // Header E
        binding.headerE.setOnClickListener {
            val nextState = !expandedE
            closeAll()
            expandedE = nextState
            updateBinding()
        }

        // Header F
        binding.headerF.setOnClickListener {
            val nextState = !expandedF
            closeAll()
            expandedF = nextState
            updateBinding()
        }

        // Header G
        binding.headerG.setOnClickListener {
            val nextState = !expandedG
            closeAll()
            expandedG = nextState
            updateBinding()
        }

        // Header H
        binding.headerH.setOnClickListener {
            val nextState = !expandedH
            closeAll()
            expandedH = nextState
            updateBinding()
        }
    }

    private fun setupHeaderClicks() {
        binding.headerA.setOnClickListener { toggleSection('A') }
        binding.headerB.setOnClickListener { toggleSection('B') }
        binding.headerC.setOnClickListener { toggleSection('C') }
        binding.headerD.setOnClickListener { toggleSection('D') }
        binding.headerE.setOnClickListener { toggleSection('E') }
        binding.headerF.setOnClickListener { toggleSection('F') }
        binding.headerG.setOnClickListener { toggleSection('G') }
        binding.headerH.setOnClickListener { toggleSection('H') }
    }

    private fun toggleSection(section: Char) {
        // Store the target state before closing all
        val nextState = when (section) {
            'A' -> !expandedA; 'B' -> !expandedB; 'C' -> !expandedC; 'D' -> !expandedD
            'E' -> !expandedE; 'F' -> !expandedF; 'G' -> !expandedG; else -> !expandedH
        }

        closeAll()

        // Apply the state to the specific section
        when (section) {
            'A' -> expandedA = nextState; 'B' -> expandedB = nextState
            'C' -> expandedC = nextState; 'D' -> expandedD = nextState
            'E' -> expandedE = nextState; 'F' -> expandedF = nextState
            'G' -> expandedG = nextState; 'H' -> expandedH = nextState
        }
        updateBinding()
    }

    private fun updateSummaryCounters() {
        val checkedCount = allCheckBoxes.count { it.isChecked }
        val uncheckedCount = allCheckBoxes.size - checkedCount

        binding.tvCheckedCount.text = checkedCount.toString()
        binding.tvUncheckedCount.text = uncheckedCount.toString()
    }


    private fun closeAll() {
        expandedA = false
        expandedB = false
        expandedC = false
        expandedD = false
        expandedE = false
        expandedF = false
        expandedG = false
        expandedH = false
    }

    private fun updateBinding() {
        binding.isExpandedA = expandedA
        binding.isExpandedB = expandedB
        binding.isExpandedC = expandedC
        binding.isExpandedD = expandedD
        binding.isExpandedE = expandedE
        binding.isExpandedF = expandedF
        binding.isExpandedG = expandedG
        binding.isExpandedH = expandedH
        binding.executePendingBindings()
    }

    private fun setupSummaryClicks() {

        // Click listener for Checked List
        binding.tvCheckedViewList.setOnClickListener {
            showIdListPopup(getFilteredIds(true), "Checked Items")
        }

        // Click listener for Unchecked List
        binding.tvUncheckedViewList.setOnClickListener {
            showIdListPopup(getFilteredIds(false), "Unchecked Items")
        }
    }

    private fun getFilteredIds(isChecked: Boolean): List<String> {
        return allCheckBoxes.filter { it.isChecked == isChecked }
            .map { resources.getResourceEntryName(it.id) }
    }

//    private fun showIdListPopup(ids: List<String>, title: String) {
//        if (ids.isEmpty()) return
//
//        val builder = AlertDialog.Builder(this)
//        builder.setTitle(title)
//        builder.setItems(ids.toTypedArray()) { _, which ->
//            val selectedId = ids[which]
//            navigateToSection(selectedId)
//        }
//        builder.show()
//    }

    private fun showIdListPopup(ids: List<String>, title: String) {
        if (ids.isEmpty()) return

        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_id_list)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        )

        val tvTitle = dialog.findViewById<TextView>(R.id.tvDialogTitle)
        val recyclerView = dialog.findViewById<RecyclerView>(R.id.recyclerIds)
        val ivClose = dialog.findViewById<ImageView>(R.id.ivClose)

        tvTitle.text = title

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = object : RecyclerView.Adapter<IdViewHolder>() {

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IdViewHolder {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_id_popup, parent, false)
                return IdViewHolder(view)
            }

            override fun onBindViewHolder(holder: IdViewHolder, position: Int) {
                val id = ids[position]

                holder.tvId.text = id

                holder.rootLayout.setOnClickListener {
                    dialog.dismiss()
                    navigateToSection(id)
                }
            }

            override fun getItemCount(): Int = ids.size
        }

        ivClose.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    class IdViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvId: TextView = itemView.findViewById(R.id.tvId)

        val rootLayout: LinearLayout = itemView.findViewById(R.id.rootLayout)
    }

    private fun navigateToSection(checkboxId: String) {
        // 1. Determine which Header/Card needs to open based on ID name
        closeAll() // Close everything else first as per your requirement

        val targetView: View = when {
            checkboxId.startsWith("cbA") -> {
                expandedA = true
                binding.cardA // The CardView surrounding section A
            }

            checkboxId.startsWith("cbB") -> {
                expandedB = true
                binding.cardB // The CardView surrounding section B
            }

            checkboxId.startsWith("cbC") -> {
                expandedC = true
                binding.cardC // The CardView surrounding section A
            }

            checkboxId.startsWith("cbD") -> {
                expandedD = true
                binding.cardD // The CardView surrounding section A
            }

            checkboxId.startsWith("cbE") -> {
                expandedE = true
                binding.cardE // The CardView surrounding section A
            }


            checkboxId.startsWith("cbF") -> {
                expandedF = true
                binding.cardF // The CardView surrounding section A
            }

            checkboxId.startsWith("cbG") -> {
                expandedG = true
                binding.cardG // The CardView surrounding section G
            }

            checkboxId.startsWith("cbH") -> {
                expandedH = true
                binding.cardH // The CardView surrounding section H
            }
            // Add other sections (A, B, C...) here
            else -> binding.cardH
        }

        // 2. Refresh the UI to expand the section
        updateBinding()

        // 3. Scroll to the card smoothly
        // We use post to wait for the layout to expand before measuring scroll position
        binding.root.post {
            binding.nestedscrollview.smoothScrollTo(0, targetView.top)
        }
    }
}
