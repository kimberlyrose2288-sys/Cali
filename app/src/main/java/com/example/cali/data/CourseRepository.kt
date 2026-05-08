package com.example.cali.data

import com.example.cali.model.Course
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object CourseRepository {

    private val _courses = MutableStateFlow(
        listOf(
            Course("1", "Android Development", "John Doe", "Learn to build Android apps"),
            Course("2", "UI/UX Design", "Jane Smith", "Master design principles"),
            Course("3", "Kotlin Basics", "Alex Lee", "Start coding in Kotlin")
        )
    )

    val courses: StateFlow<List<Course>> = _courses

    fun enroll(courseId: String) {
        _courses.value = _courses.value.map {
            if (it.id == courseId) it.copy(isEnrolled = true) else it
        }
    }
}