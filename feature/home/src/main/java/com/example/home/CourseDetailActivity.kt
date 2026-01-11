package com.example.home

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.core.CourseData
import androidx.core.view.WindowCompat

class CourseDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_course_detail)

        val course = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("COURSE_EXTRA", CourseData::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("COURSE_EXTRA") as? CourseData
        }

        course?.let { data ->
            findViewById<TextView>(R.id.tvDetailTitle).text = data.title
            findViewById<TextView>(R.id.tvDetailDescription).text = data.text
            findViewById<TextView>(R.id.tvRating).text = data.rate
            findViewById<TextView>(R.id.tvStartDate).text = data.startDate
        }

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            handleBackNavigation()
        }

        onBackPressedDispatcher.addCallback(this) {
            handleBackNavigation()
        }
    }

    private fun handleBackNavigation() {
        finish()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, 0, 0)
        } else {
            @Suppress("DEPRECATION")
            overridePendingTransition(0, 0)
        }
    }
}
