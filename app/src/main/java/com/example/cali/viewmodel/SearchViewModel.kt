package com.example.cali.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cali.data.CourseRepository
import com.example.cali.model.Course
import kotlinx.coroutines.flow.*

class SearchViewModel : ViewModel() {

    private val _query = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _query

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory

    val courses = CourseRepository.courses

    val filteredCourses: StateFlow<List<Course>> = combine(_query, _selectedCategory, courses) { q, cat, list ->
        list.filter { 
            (q.isEmpty() || it.title.contains(q, true)) && 
            (cat == "All" || it.category == cat)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onSearchChange(value: String) {
        _query.value = value
    }

    fun onCategoryChange(category: String) {
        _selectedCategory.value = category
    }
}
