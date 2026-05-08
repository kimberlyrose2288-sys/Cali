package com.example.cali.model

data class Course(
    val id: String,
    val title: String,
    val instructor: String,
    val description: String,
    val isEnrolled: Boolean = false
)