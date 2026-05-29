package com.vishal.android.pl.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.vishal.android.pl.data.local
import com.vishal.android.pl.data.model.Movie
import com.vishal.android.pl.databinding.MovieItemViewBinding
import com.vishal.android.pl.util.vlog

class MovieAdapter(
    val like: (like: Boolean, id: Int) -> Unit,
    val trigger: () -> Unit
): ListAdapter<Movie, MovieAdapter.MovieViewHolder>(MovieDiffUtil()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        return MovieViewHolder(
            MovieItemViewBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        )
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {
        val movie = getItem(position)
        holder.bind(movie)
        if (position >= local.last){
            trigger()
        }
    }

    inner class MovieViewHolder(val binding: MovieItemViewBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(movie: Movie){
            binding.title.text = movie.title
            Glide.with(this.itemView.context)
                .load("https://image.tmdb.org/t/p/w500${movie.poster_path}")
                .into(binding.image)
            if (movie.liked){
                binding.like.setBackgroundColor(Color.RED)
            }else{
                binding.like.setBackgroundColor(Color.BLACK)
            }
            binding.like.setOnClickListener {
                like(!movie.liked,movie.id)
            }
            "show ${movie.id}".vlog()
        }
    }

}

class MovieDiffUtil(): DiffUtil.ItemCallback<Movie>(){
    override fun areItemsTheSame(
        oldItem: Movie,
        newItem: Movie
    ): Boolean {
        return  oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Movie,
        newItem: Movie
    ): Boolean {
        return (oldItem.id == newItem.id && oldItem.title == newItem.title && oldItem.liked == newItem.liked).also { }
    }

}