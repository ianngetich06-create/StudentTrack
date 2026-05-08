package com.example.dataapp.Data.models

import kotlinx.serialization.Serializable

@Serializable
data class StudentModel(
    val id: String? = null,
    val name: String = "",
    val email: String = "",
    val age: Int = 0,
    val course: String = "",
    val status: String = "Pending", // Status: Pending, Approved, Rejected
    val created_at: String? = null
)
