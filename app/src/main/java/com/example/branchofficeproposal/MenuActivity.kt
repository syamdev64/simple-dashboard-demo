package com.example.branchofficeproposal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.branchofficeproposal.adapter.AgingStackAdapter
import com.example.branchofficeproposal.adapter.GraphAdapter
import com.example.branchofficeproposal.adapter.ProposalAdapter
import com.example.branchofficeproposal.adapter.SummaryAdapter
import com.example.branchofficeproposal.databinding.ActivityDashboardBinding
import com.example.branchofficeproposal.databinding.MenuActivityBinding
import com.example.branchofficeproposal.model.AgingAnalysisModel
import com.example.branchofficeproposal.model.Proposal
import com.example.branchofficeproposal.model.SummaryCard
import kotlin.math.abs

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: MenuActivityBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = MenuActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.recommendation.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

        }

        binding.dashboard.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
        }
    }
}




