package com.example.branchofficeproposal.model

data class Proposal(
    val branchName: String,
    val refId: String,
    val district: String,
    val rent: String,
    val age: String,
    val stage: String,
    val status: String // e.g., "In Approval", "Rejected", "Completed"
)