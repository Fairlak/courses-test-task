package com.example.home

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
            val btnLike: android.widget.ImageView = findViewById(R.id.btnLike)
            title.text = item.title
            description.text = item.text
            price.text = "${item.price} ₽"
            rating.text = item.rate
            startDate.text = item.startDate

            if (item.hasLike) {
                btnLike.imageTintList = android.content.res.ColorStateList.valueOf(
                    android.graphics.Color.parseColor("#12B956")
                )
            } else {
                btnLike.imageTintList = android.content.res.ColorStateList.valueOf(
                    android.graphics.Color.WHITE
                )
            }

            itemView.setOnClickListener { onItemClick(item) }
        }
    }
