package com.example.cali.viewmodel

import androidx.lifecycle.ViewModel
import com.example.cali.data.AuthRepository
import com.example.cali.data.CourseRepository
import com.example.cali.model.Course
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel : ViewModel() {

    val courses: StateFlow<List<Course>> = CourseRepository.courses
    
    val userName: StateFlow<String> = AuthRepository.userName

    fun enroll(courseId: String) {
        CourseRepository.enroll(courseId)
    }
}
