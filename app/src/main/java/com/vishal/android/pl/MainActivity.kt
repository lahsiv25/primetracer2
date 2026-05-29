package com.vishal.android.pl

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vishal.android.pl.data.local
import com.vishal.android.pl.databinding.ActivityMainBinding
import com.vishal.android.pl.ui.MovieViewModel
import com.vishal.android.pl.ui.adapter.MovieAdapter
import com.vishal.android.pl.util.vlog
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MovieViewModel by viewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        viewModel.getMovies(1)
        val adapter = MovieAdapter(
            { liked , id ->
                viewModel.moviesLiveData.postValue(
                    buildList {
                        viewModel.moviesLiveData.value?.forEach {
                            if (it.id == id){
                                add(it.copy(liked = liked))
                            }
                            add(it)
                        }
                    }
                )
            }
        ){
            viewModel.getMovies(local.triggered+1)
        }
        binding.movieAdapter.adapter = adapter

        viewModel.moviesLiveData.observe(this) {
            "observe $it".vlog()
            adapter.submitList(it.distinctBy { it.id }.also { local.last = it.lastIndex })
        }

        binding.fav.setOnClickListener {
            val intent = Intent(this, FavouriteActivity::class.java)
            startActivity(intent)
        }

    }
}