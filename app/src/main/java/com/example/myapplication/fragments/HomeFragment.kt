package com.example.myapplication.fragments

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.adapter.NewsAdapter
import com.example.myapplication.data.NewsRepository
import com.example.myapplication.data.NewsItem
import com.example.myapplication.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var newsAdapter: NewsAdapter
    private lateinit var featuredAdapter: NewsAdapter

    private val latestNewsList: List<NewsItem> by lazy { NewsRepository.allNews.filter { !it.isFeatured } }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        featuredAdapter = NewsAdapter(NewsRepository.allNews.filter { it.isFeatured }, true) { item ->
            navigateToDetail(item)
        }
        binding.rvFeatured.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvFeatured.adapter = featuredAdapter

        newsAdapter = NewsAdapter(latestNewsList) { item ->
            navigateToDetail(item)
        }
        binding.rvNews.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvNews.adapter = newsAdapter

        binding.searchBar.addTextChangedListener { text ->
            val query = text.toString().lowercase()
            val filteredList = if (query.isEmpty()) {
                latestNewsList
            } else {
                latestNewsList.filter {
                    it.category.lowercase().contains(query)
                }
            }
            newsAdapter.updateList(filteredList)
        }

        binding.btnGoToBookmarks.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, BookmarksFragment())
                .addToBackStack(null)
                .commit()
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
