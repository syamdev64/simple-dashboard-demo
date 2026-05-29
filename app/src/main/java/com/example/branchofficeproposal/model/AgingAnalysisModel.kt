package com.example.branchofficeproposal.model

data class AgingAnalysisModel(
    val headerTitle: String,
    val count0to7: Int,
    val count8to15: Int,
    val count16to30: Int,
    val count30Plus: Int
)