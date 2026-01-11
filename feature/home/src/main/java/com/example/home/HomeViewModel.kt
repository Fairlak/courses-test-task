package com.example.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.CourseData
import com.example.core.CourseRepository // Импортируем репозиторий
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: CourseRepository) : ViewModel() {

    private val _remoteCourses = MutableStateFlow<List<CourseData>>(emptyList())

    val courses: StateFlow<List<CourseData>> = combine(
        _remoteCourses,
        repository.getLocalFavorites()
    ) { remote, local ->
        remote.map { course ->
            course.copy(hasLike = local.any { it.id == course.id })
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        loadCourses()
    }

    private fun loadCourses() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getRemoteCourses()
                _remoteCourses.value = response.courses
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun sortCoursesByDate() {
        _remoteCourses.value = _remoteCourses.value.sortedByDescending { it.publishDate }
    }
}
