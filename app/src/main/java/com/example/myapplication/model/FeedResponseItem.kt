package com.example.myapplication.model

// 单个视频项（服务器用于横向列表）
data class VideoResponseItem(
    val id: String,
    val title: String,
    val desc: String,
    val coverUrl: String?,
    val videoUrl: String?
)

// 通用返回项
data class FeedResponseItem(
    val id: String?,
    val title: String?,
    val desc: String?,
    val imageUrl: String?,
    val thumbUrl: String?,
    val videoUrl: String?,
    val author: String?,         // ★新增
    val publishTime: String?,    // ★新增
    val type: String,  // big_image, small_image, video, horizontal_video_list
    val videos: List<VideoResponseItem>? = null  // ← 新增
)
