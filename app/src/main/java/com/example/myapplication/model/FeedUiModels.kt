package com.example.myapplication.model

import com.example.myapplication.ui.DisplayItem

// -----------------------------
// 列表展示的三种类型
// -----------------------------
data class BigImageItem(
    val id: String,
    val title: String,
    val desc: String,
    val imageUrl: String,
    val author: String,          // ★新增
    val publishTime: String      // ★新增
) : DisplayItem


data class SmallImageItem(
    val id: String,
    val title: String,
    val desc: String,
    val thumbUrl: String,
    val author: String,          // ★新增
    val publishTime: String      // ★新增
) : DisplayItem

data class VideoItem(
    val id: String,
    val title: String,
    val desc: String,
    val coverUrl: String,
    val videoUrl: String,
    val author: String,          // ★新增
    val publishTime: String      // ★新增
) : DisplayItem

// -----------------------------
// 横向视频列表（包含多个视频）
// -----------------------------
data class VideoHorizontalListItem(
    val title: String,
    val videos: List<VideoItem>
) : DisplayItem

// -----------------------------
// 网络层 → UI 层 数据转换
// -----------------------------
fun FeedResponseItem.toDisplayItem(): DisplayItem? {
    return when (type) {

        "big_image" -> {
            imageUrl?.let {
                BigImageItem(
                    id ?: "",
                    title ?: "",
                    desc ?: "",
                    it,
                    author ?: "",
                    publishTime ?: ""
                )
            }
        }


        "small_image" -> {
            thumbUrl?.let {
                SmallImageItem(
                    id ?: "",
                    title ?: "",
                    desc ?: "",
                    it,
                    author ?: "",
                    publishTime ?: ""
                )
            }
        }

        "video" -> {
            if (thumbUrl != null && videoUrl != null) {
                VideoItem(
                    id ?: "",
                    title ?: "",
                    desc ?: "",
                    thumbUrl,
                    videoUrl,
                    author ?: "",
                    publishTime ?: ""
                )
            } else null
        }

        "horizontal_video_list" -> {
            // 专门的横向视频列表使用 videos 数组
            videos?.let { list ->
                val converted = list.map { v ->
                    VideoItem(
                        v.id,
                        v.title,
                        v.desc,
                        v.coverUrl ?: "",    // 封面是 coverUrl
                        v.videoUrl ?: "",
                        author ?: "",
                        publishTime ?: ""
                    )
                }
                VideoHorizontalListItem(title ?: "",converted)
            }
        }
        else -> null
    }
}

