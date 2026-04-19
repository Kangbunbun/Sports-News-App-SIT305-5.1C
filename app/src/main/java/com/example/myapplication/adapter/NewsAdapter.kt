package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.NewsItem
import com.example.myapplication.databinding.ItemNewsHorizontalBinding
import com.example.myapplication.databinding.ItemNewsVerticalBinding

class NewsAdapter(
    private var newsList: List<NewsItem>,
    private val isHorizontal: Boolean = false,
    private val onItemClick: (NewsItem) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    fun updateList(newList: List<NewsItem>) {
        newsList = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (isHorizontal) {
            HorizontalViewHolder(ItemNewsHorizontalBinding.inflate(inflater, parent, false))
        } else {
            VerticalViewHolder(ItemNewsVerticalBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = newsList[position]
        (holder as? HorizontalViewHolder)?.bind(item)
        (holder as? VerticalViewHolder)?.bind(item)
    }

    override fun getItemCount(): Int = newsList.size

    inner class HorizontalViewHolder(private val binding: ItemNewsHorizontalBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: NewsItem) {
            binding.tvFeaturedTitle.text = item.title
            binding.ivFeaturedImage.setImageResource(item.imageResId)
            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    inner class VerticalViewHolder(private val binding: ItemNewsVerticalBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: NewsItem) {
            binding.tvNewsTitle.text = item.title
            binding.tvNewsCategory.text = item.category
            binding.ivNewsImage.setImageResource(item.imageResId)
            binding.root.setOnClickListener { onItemClick(item) }
        }
    }
}
