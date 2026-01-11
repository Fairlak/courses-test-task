package com.example.home

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.core.CourseData
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeScreenActivity : AppCompatActivity() {

    private val viewModel: HomeViewModel by viewModel()

    private val adapter = ListDelegationAdapter(courseAdapterDelegate { course ->
        val intent = Intent(this, CourseDetailActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
            putExtra("COURSE_EXTRA", course)
        }
        startActivity(intent)

    }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.navigationBarColor = android.graphics.Color.parseColor("#1A1B1F")

        setContentView(R.layout.activity_home_screen)

        val mainRoot = findViewById<ConstraintLayout>(R.id.mainRoot)
        val favoritesButton = findViewById<LinearLayout>(R.id.favorites)
        val recyclerView = findViewById<RecyclerView>(R.id.coursesRecyclerView)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val sortTextView = findViewById<android.widget.TextView>(R.id.sortText)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter


        lifecycleScope.launch {
            viewModel.isLoading.collect { isLoading ->
                progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            }
        }

        lifecycleScope.launch {
            viewModel.courses.collect { courses ->
                adapter.items = courses as List<CourseData>
                adapter.notifyDataSetChanged()
            }
        }

        sortTextView.setOnClickListener {
            viewModel.sortCoursesByDate()

            android.widget.Toast.makeText(this, "Список отсортирован", android.widget.Toast.LENGTH_SHORT).show()
        }

        favoritesButton.setOnClickListener {
            val intent = Intent(this, FavoritesActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
            }
            startActivity(intent)

        }

        ViewCompat.setOnApplyWindowInsetsListener(mainRoot) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())

            view.setPadding(0, insets.top, 0, 0)


            windowInsets
        }
    }
}
