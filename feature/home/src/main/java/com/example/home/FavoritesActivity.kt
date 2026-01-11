package com.example.home

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoritesActivity : AppCompatActivity() {

    private val viewModel: FavoritesViewModel by viewModel()

    private val adapter = ListDelegationAdapter(courseAdapterDelegate { course ->
        val intent = Intent(this, CourseDetailActivity::class.java).apply {
            putExtra("COURSE_EXTRA", course)
            putExtra("IS_FROM_FAVORITES", true)
            addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
        }
        startActivity(intent)
        overridePendingTransition(0, 0)
    })

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_favorites)

        val recyclerView = findViewById<RecyclerView>(R.id.coursesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val homeButton = findViewById<LinearLayout>(R.id.home)
        homeButton.setOnClickListener {
            finish()
            overridePendingTransition(0, 0)
        }

        lifecycleScope.launch {
            viewModel.favoriteCourses.collect { courses ->
                adapter.items = courses
                adapter.notifyDataSetChanged()
            }
        }
    }
}
