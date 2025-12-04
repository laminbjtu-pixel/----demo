package com.example.myapplication.ui.binder

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import com.drakeet.multitype.ItemViewBinder
import com.example.myapplication.databinding.ItemVideoBinding
import com.example.myapplication.model.VideoItem
import com.example.myapplication.ui.VideoPlayerManager
import com.example.myapplication.ui.listener.OnFeedItemInteractionListener
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.Player


class VideoItemBinder(
    private val listener: OnFeedItemInteractionListener
) : ItemViewBinder<VideoItem, VideoItemBinder.ViewHolder>() {

    class ViewHolder(val binding: ItemVideoBinding) :
        androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root) {

        var player: ExoPlayer? = null

        fun bind(item: VideoItem) {
            binding.title.text = item.title
            binding.meta.text = "${item.author} · ${item.publishTime}"

            // 防止 RecyclerView 复用导致 player 累积
            player?.release()

            // 创建 ExoPlayer
            val exoPlayer = ExoPlayer.Builder(binding.root.context).build()
            player = exoPlayer

            binding.playerView.player = exoPlayer
            exoPlayer.setMediaItem(MediaItem.fromUri(Uri.parse(item.videoUrl)))
            exoPlayer.prepare()

            // 自动互斥
            exoPlayer.addListener(object : Player.Listener {
                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    if (isPlaying) {
                        VideoPlayerManager.registerPlayer(exoPlayer)
                    }
                }
            })

            // 点击开始播放（互斥逻辑加入这里）
            binding.playerView.setOnClickListener {
                // 关键：确保全局只允许一个播放器在播
                VideoPlayerManager.registerPlayer(exoPlayer)

                exoPlayer.play()
            }
        }

        fun releasePlayer() {
            player?.release()
            player = null
        }
    }

    override fun onCreateViewHolder(inflater: LayoutInflater, parent: ViewGroup): ViewHolder {
        val binding = ItemVideoBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, item: VideoItem) {
        holder.bind(item)
    }

    override fun onViewRecycled(holder: ViewHolder) {
        holder.releasePlayer()
    }
}
