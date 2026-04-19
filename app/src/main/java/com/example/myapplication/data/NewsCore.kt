package com.example.myapplication.data

import android.content.Context
import com.example.myapplication.R
import java.io.Serializable

// 1. DATA MODEL
data class NewsItem(
    val id: Int,
    val title: String,
    val category: String,
    val description: String,
    val imageResId: Int,
    val isFeatured: Boolean = false
) : Serializable

// 2. DUMMY DATA REPOSITORY
object NewsRepository {
    val allNews = listOf(
        // TOP STORIES (Featured)
        NewsItem(1, "Champions League Results", "Football", "Real Madrid and Manchester City advance to the next round after thrilling matches.", R.drawable.football, true),
        NewsItem(2, "NBA Season Update", "Basketball", "The playoffs race heats up as the Lakers secure a crucial win tonight.", R.drawable.basketball, true),
        NewsItem(3, "World Cup Qualifiers", "Cricket", "Australia wins the opening match of the series against India in a close finish.", R.drawable.cricket, true),

        // NEWS (Latest News)
        NewsItem(4, "Premier League Transfers", "Football", "Top clubs are looking to sign new players before the winter window closes.", R.drawable.football2),
        NewsItem(5, "Local Basketball Finals", "Basketball", "The regional basketball finals will take place this weekend at the city stadium.", R.drawable.basketball2),
        NewsItem(6, "Cricket County News", "Cricket", "New training facilities are being built to support local cricket teams.", R.drawable.cricket2),
        NewsItem(7, "Football Skills Clinic", "Football", "A new coaching program for young football players is launching next month.", R.drawable.fooball3),
        NewsItem(8, "Basketball Training Tips", "Basketball", "Professional coaches share their daily routine and basic training advice.", R.drawable.basketball3),
        NewsItem(9, "Cricket League Scores", "Cricket", "The weekend matches saw high scores across the national cricket league.", R.drawable.cricket3)
    )
}

// 3. LOCAL STORAGE LOGIC
class BookmarkManager(context: Context) {
    private val prefs = context.getSharedPreferences("bookmarks", Context.MODE_PRIVATE)
    fun toggleBookmark(id: Int) = prefs.edit().putBoolean(id.toString(), !isBookmarked(id)).apply()
    fun isBookmarked(id: Int) = prefs.getBoolean(id.toString(), false)
    fun getBookmarkedIds() = prefs.all.filter { it.value == true }.keys.mapNotNull { it.toIntOrNull() }
}
