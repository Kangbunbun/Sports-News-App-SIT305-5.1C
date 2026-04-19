package com.example.myapplication.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.adapter.NewsAdapter
import com.example.myapplication.data.NewsItem
import com.example.myapplication.data.NewsRepository
import com.example.myapplication.data.BookmarkManager
import com.example.myapplication.databinding.FragmentDetailBinding

class DetailFragment : Fragment(R.layout.fragment_detail) {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDetailBinding.bind(view)

        val newsItem = arguments?.getSerializable("news_item") as? NewsItem ?: return
        val bookmarkManager = BookmarkManager(requireContext())

        binding.tvDetailTitle.text = newsItem.title
        binding.tvDetailDescription.text = newsItem.description
        binding.ivDetailImage.setImageResource(newsItem.imageResId)

        updateBookmarkButton(bookmarkManager.isBookmarked(newsItem.id))
        binding.btnBookmark.setOnClickListener {
            bookmarkManager.toggleBookmark(newsItem.id)
            updateBookmarkButton(bookmarkManager.isBookmarked(newsItem.id))
        }

        val relatedList = NewsRepository.allNews.filter { it.category == newsItem.category && it.id != newsItem.id }
        val adapter = NewsAdapter(relatedList) { item ->
            navigateToDetail(item)
        }
        binding.rvRelated.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRelated.adapter = adapter
    }

    private fun navigateToDetail(item: NewsItem) {
        val fragment = DetailFragment().apply {
            arguments = Bundle().apply { putSerializable("news_item", item) }
        }
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun updateBookmarkButton(isBookmarked: Boolean) {
        binding.btnBookmark.text = if (isBookmarked) "Remove Bookmark" else "Save Bookmark"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
