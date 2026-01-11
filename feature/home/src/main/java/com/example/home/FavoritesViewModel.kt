package com.example.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.CourseData
import com.example.core.CourseRepository
import com.example.core.toData
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class FavoritesViewModel(private val repository: CourseRepository) : ViewModel() {

    private val _favoriteCourses = MutableStateFlow<List<CourseData>>(emptyList())
    val favoriteCourses: StateFlow<List<CourseData>> = _favoriteCourses

    init {
        observeFavorites()
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            repository.getLocalFavorites().collect { entities ->
                // Используем созданную функцию расширения toData()
                _favoriteCourses.value = entities.map { it.toData() }
            }
        }}

}
