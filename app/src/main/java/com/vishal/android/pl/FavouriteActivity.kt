package com.vishal.android.pl

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vishal.android.pl.data.local
import com.vishal.android.pl.databinding.ActivityFavouriteBinding
import com.vishal.android.pl.databinding.ActivityMainBinding
import com.vishal.android.pl.ui.MovieViewModel
import com.vishal.android.pl.ui.adapter.MovieAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue

class FavouriteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavouriteBinding
    private val viewModel: MovieViewModel by viewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFavouriteBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val adapter = MovieAdapter({a,b ->}){
            viewModel.moviesLiveData.postValue(viewModel.moviesLiveData.value)
        }
        binding.movieAdapter.adapter = adapter

        val fav = local.latestMovies.filter { local.liked.contains(it.id) }
        adapter.submitList(fav)
    }
}