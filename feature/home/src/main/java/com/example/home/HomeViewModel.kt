package com.example.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.CourseApi
import com.example.core.CourseData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(private val api: CourseApi) : ViewModel() { // Зависим от API

    private val _courses = MutableStateFlow<List<CourseData>>(emptyList())
    val courses: StateFlow<List<CourseData>> = _courses

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        loadCourses()
    }

    private fun loadCourses() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = api.getCourses()
                _courses.value = response.courses
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun sortCoursesByDate() {
        _courses.value = _courses.value.sortedByDescending { it.publishDate }
    }
}
