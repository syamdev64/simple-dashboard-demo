package com.example.branchofficeproposal

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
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
import com.example.branchofficeproposal.model.AgingAnalysisModel
import com.example.branchofficeproposal.model.Proposal
import com.example.branchofficeproposal.model.SummaryCard
import kotlin.math.abs

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val handler = Handler(Looper.getMainLooper())

    // FIX 1: Safe Auto-Scroll Logic using Modulo
    private val autoScrollRunnable = object : Runnable {
        override fun run() {
            val count = binding.viewPagerCards.adapter?.itemCount ?: 0
            if (count > 0) {
                val nextItem = (binding.viewPagerCards.currentItem + 1) % count
                binding.viewPagerCards.setCurrentItem(nextItem, true)
            }
            handler.postDelayed(this, 5000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val sharedPreferences = getSharedPreferences("ThemePrefs", MODE_PRIVATE)
        if (sharedPreferences.getBoolean("isDarkMode", false)) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.themeToggle.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                sharedPreferences.edit().putBoolean("isDarkMode", true).apply()
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                sharedPreferences.edit().putBoolean("isDarkMode", false).apply()
            }
        }

        // --- Data ---
        val cards = listOf(
            SummaryCard("TOTAL INITIATED", "1", "FY 2026-27", R.drawable.bg_card_left_accent_blue, android.graphics.Color.parseColor("#2E90FA")),
            SummaryCard("UNDER APPROVAL", "2", "Across all levels", R.drawable.bg_card_left_accent_yellow, android.graphics.Color.parseColor("#FDB022")),
            SummaryCard("UNDER EXECUTION", "3", "Post Approval", R.drawable.bg_card_left_accent_orange, android.graphics.Color.parseColor("#F38744")),
            SummaryCard("GO LIVE", "4", "Opened", R.drawable.bg_card_left_accent_green, android.graphics.Color.parseColor("#12B76A")),
            SummaryCard("REJECTED", "5", "Closed", R.drawable.bg_card_left_accent_red, android.graphics.Color.parseColor("#F04438"))
        )
        val agingData = listOf(
            AgingAnalysisModel("📊 Proposals Analysis", 12, 5, 2, 1),
            AgingAnalysisModel("📊 Tasks Analysis", 8, 10, 4, 0),
            AgingAnalysisModel("📊 Review Analysis", 3, 2, 8, 5)
        )
        val proposalList = listOf(
            Proposal("Thrissur Branch", "BSAM/KL/0001", "Thrissur", "₹165/sqft", "21 days", "At Jinesh", "In Approval"),
            Proposal("Palakkad Branch", "BSAM/KL/0005", "Palakkad", "₹140/sqft", "5 days", "Manager", "Completed")
        )

        // --- Adapters ---
        binding.rvRecentProposals.adapter = ProposalAdapter(proposalList)
        binding.viewPagerCards.adapter = SummaryAdapter(cards)
        binding.stackViewPager.adapter = AgingStackAdapter(agingData)
        binding.graphViewPager.adapter = GraphAdapter(agingData)

        // --- Config ViewPagerCards (Horizontal) ---
        binding.viewPagerCards.apply {
            offscreenPageLimit = 3
            clipToPadding = false
            clipChildren = false
            (getChildAt(0) as RecyclerView).overScrollMode = RecyclerView.OVER_SCROLL_NEVER
            setPageTransformer { page, position ->
                val absPos = abs(position)
                val scale = 0.8f + (1 - absPos) * 0.2f
                page.scaleY = scale
                page.scaleX = scale
                page.translationX = -position * 80f
                page.cameraDistance = 20000f
                if (position < 0) {
                    page.pivotX = page.width.toFloat()
                    page.rotationY = 12f * absPos
                } else {
                    page.pivotX = 0f
                    page.rotationY = -12f * absPos
                }
                page.alpha = 0.5f + (1 - absPos) * 0.5f
                page.translationZ = (1 - absPos) * 20f
            }
            getChildAt(0).setOnTouchListener { _, event ->
                if (event.action == MotionEvent.ACTION_DOWN) stopAutoScroll()
                else if (event.action == MotionEvent.ACTION_UP) startAutoScroll()
                false
            }
        }

        // --- Config Stack & Graph ViewPagers (Vertical Infinite) ---
        // FIX 2: Correct Start Position Math for Infinite Scroll
        val middle = Int.MAX_VALUE / 2
        val startPosition = middle - (middle % agingData.size)

        binding.stackViewPager.apply {
            orientation = ViewPager2.ORIENTATION_VERTICAL
            offscreenPageLimit = 3
            clipToPadding = false
            clipChildren = false
            setPadding(0, 0, 0, 100)
            setCurrentItem(startPosition, false) // Apply start position
            setPageTransformer(VerticalStackTransformer())
        }

        binding.graphViewPager.apply {
            orientation = ViewPager2.ORIENTATION_VERTICAL
            offscreenPageLimit = 3
            clipToPadding = false
            clipChildren = false
            setPadding(0, 0, 0, 100)
            setCurrentItem(startPosition, false) // Apply start position
            setPageTransformer(VerticalStackTransformer())
        }

        startAutoScroll()
    }

    // Helper class to clean up the code
    class VerticalStackTransformer : ViewPager2.PageTransformer {
        override fun transformPage(page: android.view.View, position: Float) {
            val absPos = abs(position)
            if (position >= 0) {
                page.translationY = -position * page.height
                page.translationY += position * 50f
                val scale = 1f - (absPos * 0.05f)
                page.scaleX = scale
                page.scaleY = scale
                page.alpha = 1f - (absPos * 0.3f)
                page.translationZ = -absPos
            } else {
                page.translationY = 0f
                page.scaleX = 1f
                page.scaleY = 1f
                page.alpha = 1f + position
                page.translationZ = 0f
            }
        }
    }

    private fun startAutoScroll() {
        handler.removeCallbacks(autoScrollRunnable)
        handler.postDelayed(autoScrollRunnable, 5000)
    }

    private fun stopAutoScroll() {
        handler.removeCallbacks(autoScrollRunnable)
    }

    override fun onPause() { super.onPause(); stopAutoScroll() }
    override fun onResume() { super.onResume(); startAutoScroll() }
    override fun onDestroy() { super.onDestroy(); stopAutoScroll() }
}