package com.example.myapplication.ui

data class FeedViewState(
    val isLoading: Boolean = false,
    val items: List<DisplayItem> = emptyList(),
    val error: String? = null
)
