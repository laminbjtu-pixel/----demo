package com.example.myapplication.ui.listener

interface OnFeedItemInteractionListener {
    fun onItemClick(position: Int, id: String, title: String, desc: String, imageUrl: String?, author: String, publishTime: String)
    fun onItemLongPress(position: Int)
}