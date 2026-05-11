package com.example.cali.model

data class Course(
    val id: String,
    val title: String,
    val instructor: String,
    val description: String,
    val category: String,
    val duration: String,
    val url: String,
    val progress: Float = 0f,
    val isEnrolled: Boolean = false
)
