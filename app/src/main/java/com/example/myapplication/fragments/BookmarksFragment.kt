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
import com.example.myapplication.databinding.FragmentBookmarksBinding

class BookmarksFragment : Fragment(R.layout.fragment_bookmarks) {

    private var _binding: FragmentBookmarksBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentBookmarksBinding.bind(view)

        val bookmarkManager = BookmarkManager(requireContext())
        val bookmarkedIds = bookmarkManager.getBookmarkedIds()
        val bookmarkedNews = NewsRepository.allNews.filter { it.id in bookmarkedIds }

        if (bookmarkedNews.isEmpty()) {
            binding.tvEmptyState.visibility = View.VISIBLE
        } else {
            binding.tvEmptyState.visibility = View.GONE
            val adapter = NewsAdapter(bookmarkedNews) { item ->
                navigateToDetail(item)
            }
            binding.rvBookmarks.layoutManager = LinearLayoutManager(requireContext())
            binding.rvBookmarks.adapter = adapter
        }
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
