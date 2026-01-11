package com.example.core

import androidx.room.Room
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val networkModule = module {
    single {
        Retrofit.Builder()
            .baseUrl("https://drive.usercontent.google.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single {
        get<Retrofit>().create(CourseApi::class.java)
    }

    single { Room.databaseBuilder(androidContext(), AppDatabase::class.java, "courses_db").build() }
    single { get<AppDatabase>().courseDao() }
    single { CourseRepository(get(), get()) }

}
