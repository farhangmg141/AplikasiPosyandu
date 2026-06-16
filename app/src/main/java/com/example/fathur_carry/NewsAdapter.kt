package com.example.fathur_carry

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.fathur_carry.api.PicsumImage
import com.example.fathur_carry.databinding.ItemNewsBinding

class NewsAdapter(private val newsList: List<PicsumImage>) :
    RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        return NewsViewHolder(
            ItemNewsBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(newsList[position])
    }

    override fun getItemCount(): Int = newsList.size

    inner class NewsViewHolder(private val binding: ItemNewsBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(newsItem: PicsumImage) {
            binding.tvNewsTitle.text = "Info Kesehatan: ${newsItem.author}"
            binding.tvNewsAuthor.text = "Oleh: ${newsItem.author}"
            
            Glide.with(binding.ivNews.context)
                .load(newsItem.downloadUrl)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivNews)
        }
    }
}
