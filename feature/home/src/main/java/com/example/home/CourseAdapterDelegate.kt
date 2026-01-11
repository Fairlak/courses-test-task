package com.example.home

import android.content.res.ColorStateList
import android.graphics.Color
import android.widget.ImageView
import android.widget.TextView
import com.example.core.CourseData
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegate

fun courseAdapterDelegate(onItemClick: (CourseData) -> Unit) =
    adapterDelegate<CourseData, CourseData>(
        R.layout.item_course
    ) {
        val title: TextView = findViewById(R.id.tvTitle)
        val description: TextView = findViewById(R.id.tvDescription)
        val price: TextView = findViewById(R.id.tvPrice)
        val rating: TextView = findViewById(R.id.tvRating)
        val startDate: TextView = findViewById(R.id.tvStartDate)

        bind {
            title.text = item.title
            description.text = item.text
            price.text = "${item.price} ₽"
            rating.text = item.rate
            startDate.text = item.startDate

            val btnLike: ImageView = findViewById(R.id.btnLike)

            if (item.hasLike) {
                btnLike.setImageResource(com.example.core.R.drawable.ic_bookmark_filled)
                btnLike.imageTintList = ColorStateList.valueOf(Color.parseColor("#12B956"))
            } else {
                btnLike.setImageResource(com.example.core.R.drawable.ic_bookmark)
                btnLike.imageTintList = ColorStateList.valueOf(Color.WHITE)
            }

            itemView.setOnClickListener { onItemClick(item) }
        }
    }
