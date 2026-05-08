package com.example.cali.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cali.data.CourseRepository
import com.example.cali.model.Course
import kotlinx.coroutines.flow.*

class SearchViewModel : ViewModel() {

    private val _query = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _query

    val courses = CourseRepository.courses

    val filteredCourses: StateFlow<List<Course>> = combine(_query, courses) { q, list ->
        if (q.isEmpty()) list
        else list.filter { it.title.contains(q, true) }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onSearchChange(value: String) {
        _query.value = value
    }
}
