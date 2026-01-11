package com.example.home

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import com.example.core.CourseData
import com.example.core.CourseEntity
import com.example.core.CourseRepository
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject

class CourseDetailActivity : AppCompatActivity() {

    private val repository: CourseRepository by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_course_detail)

        val isFromFavorites = intent.getBooleanExtra("IS_FROM_FAVORITES", false)


        val homeButton = findViewById<LinearLayout>(R.id.home_liner)

        homeButton.setOnClickListener {
            if (isFromFavorites) {
                val intent = Intent(this, HomeScreenActivity::class.java).apply {
                    addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                    addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
                }
                startActivity(intent)
                finish()
                overridePendingTransition(0, 0)
            } else {
                handleBackNavigation()
            }
        }

        if (isFromFavorites) {
            val homeIcon = findViewById<ImageView>(R.id.home)
            val homeText = findViewById<TextView>(R.id.home_text)
            homeIcon.imageTintList = ColorStateList.valueOf(Color.WHITE)
            homeText.setTextColor(Color.WHITE)
            homeIcon.background = null

            val favIcon = findViewById<ImageView>(R.id.favorites_icon)
            val favText = findViewById<TextView>(R.id.favorites_text)
            favIcon.imageTintList = ColorStateList.valueOf(Color.parseColor("#12B956"))
            favText.setTextColor(Color.parseColor("#12B956"))


            favIcon.background = androidx.core.content.ContextCompat.getDrawable(
                this,
                com.example.core.R.drawable.bg_active_nav
            )
        }





            val course = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("COURSE_EXTRA", CourseData::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("COURSE_EXTRA") as? CourseData
        }

        val navFavoritesButton = findViewById<LinearLayout>(R.id.favorites)
        navFavoritesButton.setOnClickListener {
            val intent = Intent(this, FavoritesActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
            }
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            handleBackNavigation()
        }

        course?.let { data ->
            findViewById<TextView>(R.id.tvDetailTitle).text = data.title
            findViewById<TextView>(R.id.tvDetailDescription).text = data.text
            findViewById<TextView>(R.id.tvRating).text = data.rate
            findViewById<TextView>(R.id.tvStartDate).text = data.startDate

            val btnFav = findViewById<ImageView>(R.id.btnDetailFav)
            var isFavorite = false

            lifecycleScope.launch {
                isFavorite = repository.isFavorite(data.id)
                updateFavIcon(btnFav, isFavorite)
            }

            btnFav.setOnClickListener {
                lifecycleScope.launch {
                    val entity = CourseEntity(
                        data.id,
                        data.title,
                        data.text,
                        data.price,
                        data.rate,
                        data.startDate,
                        data.publishDate
                    )

                    if (isFavorite) {
                        repository.removeFromFavorite(entity)
                    } else {
                        repository.addToFavorite(entity)
                    }

                    isFavorite = !isFavorite
                    updateFavIcon(btnFav, isFavorite)
                }
            }
        }

        onBackPressedDispatcher.addCallback(this) {
            handleBackNavigation()
        }
    }

    private fun updateFavIcon(view: ImageView, active: Boolean) {
        if (active) {
            view.setImageResource(com.example.core.R.drawable.ic_bookmark_filled)
            view.imageTintList = ColorStateList.valueOf(Color.parseColor("#12B956"))
        } else {
            view.setImageResource(com.example.core.R.drawable.ic_bookmark)
            view.imageTintList = ColorStateList.valueOf(Color.BLACK)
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
