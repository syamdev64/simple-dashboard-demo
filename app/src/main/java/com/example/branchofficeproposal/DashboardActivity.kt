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

    private var currentPage = 0

    private val autoScrollRunnable = object : Runnable {
        override fun run() {

            currentPage++

            binding.viewPagerCards.currentItem = currentPage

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


// 3. Handle the toggle logic
        binding.themeToggle.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                sharedPreferences.edit().putBoolean("isDarkMode", true).apply()
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                sharedPreferences.edit().putBoolean("isDarkMode", false).apply()
            }
        }

        val cards = listOf(
            SummaryCard(
                "TOTAL INITIATED",
                "1",
                "FY 2026-27",
                R.drawable.bg_card_left_accent_blue,
                android.graphics.Color.parseColor("#2E90FA")
            ), SummaryCard(
                "UNDER APPROVAL",
                "2",
                "Across all levels",
                R.drawable.bg_card_left_accent_yellow,
                android.graphics.Color.parseColor("#FDB022")
            ), SummaryCard(
                "UNDER EXECUTION",
                "3",
                "Post Approval Stages",
                R.drawable.bg_card_left_accent_orange,
                android.graphics.Color.parseColor("#F38744")
            ), SummaryCard(
                "GO LIVE COMPLETE",
                "4",
                "Branches opened",
                R.drawable.bg_card_left_accent_green,
                android.graphics.Color.parseColor("#12B76A")
            ), SummaryCard(
                "REJECTED",
                "5",
                "Closed Proposals",
                R.drawable.bg_card_left_accent_red,
                android.graphics.Color.parseColor("#F04438")
            )
        )
        val agingData = listOf(
            AgingAnalysisModel("📊 Proposals Analysis", 12, 5, 2, 1),
            AgingAnalysisModel("📊 Tasks Analysis", 8, 10, 4, 0),
            AgingAnalysisModel("📊 Review Analysis", 3, 2, 8, 5)
        )

        val proposalList = listOf(
            Proposal(
                "Thrissur East Branch",
                "BSAM/KL/26-27/0001",
                "Thrissur",
                "₹165/sqft",
                "21 days",
                "At Jinesh",
                "In Approval"
            ), Proposal(
                "Palakkad Town Branch",
                "BSAM/KL/26-27/0005",
                "Palakkad",
                "₹140/sqft",
                "5 days",
                "At Regional Manager",
                "Completed"
            )
        )

        binding.rvRecentProposals.adapter = ProposalAdapter(proposalList)

        val agingAdapter = AgingStackAdapter(agingData)

        binding.stackViewPager.adapter = agingAdapter


        binding.viewPagerCards.apply {

            adapter = SummaryAdapter(cards)

            offscreenPageLimit = 3

            clipToPadding = false
            clipChildren = false

            getChildAt(0).overScrollMode = RecyclerView.OVER_SCROLL_NEVER

            binding.viewPagerCards.setPageTransformer { page, position ->

                val absPos = abs(position)

                // Scale effect
                val scale = 0.8f + (1 - absPos) * 0.2f
                page.scaleY = scale
                page.scaleX = scale

                // Stack translation
                page.translationX = -position * 80f

                // 3D Rotation
                page.cameraDistance = 20000f

                if (position < 0) {
                    // Left side
                    page.pivotX = page.width.toFloat()
                    page.rotationY = 12f * absPos
                } else {
                    // Right side
                    page.pivotX = 0f
                    page.rotationY = -12f * absPos
                }

                // Depth fade
                page.alpha = 0.5f + (1 - absPos) * 0.5f

                // Elevation
                page.translationZ = (1 - absPos) * 20f
            }
        }

        binding.viewPagerCards.getChildAt(0).setOnTouchListener { _, event ->

            when (event.action) {

                MotionEvent.ACTION_DOWN -> {
                    stopAutoScroll()
                }

                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {

                    handler.postDelayed({
                        startAutoScroll()
                    }, 5000)
                }
            }

            false
        }

        binding.stackViewPager.apply {
            val agingAdapter = AgingStackAdapter(agingData)
            adapter = agingAdapter
            orientation = ViewPager2.ORIENTATION_VERTICAL
            offscreenPageLimit = 3
            clipToPadding = false
            clipChildren = false

            // 1. START IN THE MIDDLE FOR INFINITE SCROLL
            // This math ensures we start at the first item of a set in the middle of the range
            val startPosition = (Int.MAX_VALUE / 2) - (0)
            setCurrentItem(startPosition, false)

            // Padding at bottom to show stacked card edges
            setPadding(0, 0, 0, 100)

            setPageTransformer { page, position ->
                val absPos = abs(position)

                if (position >= 0) {
                    // VERTICAL STACK EFFECT
                    page.translationY = -position * page.height
                    val offset = position * 50f
                    page.translationY += offset

                    val scale = 1f - (absPos * 0.05f)
                    page.scaleX = scale
                    page.scaleY = scale
                    page.alpha = 1f - (absPos * 0.3f)
                    page.translationZ = -absPos
                } else {
                    // EXIT EFFECT (Card slides up)
                    page.translationY = 0f
                    page.scaleX = 1f
                    page.scaleY = 1f
                    page.alpha = 1f + position
                    page.translationZ = 0f
                }
            }
        }

        startAutoScroll()
    }

    private fun startAutoScroll() {
        handler.removeCallbacks(autoScrollRunnable)
        handler.postDelayed(autoScrollRunnable, 5000)
    }

    private fun stopAutoScroll() {
        handler.removeCallbacks(autoScrollRunnable)
    }

    override fun onPause() {
        super.onPause()
        stopAutoScroll()
    }

    override fun onResume() {
        super.onResume()
        startAutoScroll()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopAutoScroll()
    }
}