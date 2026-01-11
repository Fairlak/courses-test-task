package com.example.core

data class CourseData(
    val id: String,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String
) : java.io.Serializable

data class CourseResponse(val courses: List<CourseData>)

