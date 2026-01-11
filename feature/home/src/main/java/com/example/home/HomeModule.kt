package com.example.home

import com.example.core.CourseRepository
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val homeModule = module {
    viewModel { HomeViewModel(get()) }
    viewModel { FavoritesViewModel(get()) }
}
