package com.example.core

import kotlinx.coroutines.flow.Flow

class CourseRepository(
    private val api: CourseApi,
    private val dao: CourseDao
) {
    suspend fun getRemoteCourses() = api.getCourses()
    fun getLocalFavorites(): Flow<List<CourseEntity>> = dao.getAll()
    suspend fun addToFavorite(course: CourseEntity) = dao.insert(course)
    suspend fun removeFromFavorite(course: CourseEntity) = dao.delete(course)
    suspend fun isFavorite(id: String) = dao.isFavorite(id)
}
