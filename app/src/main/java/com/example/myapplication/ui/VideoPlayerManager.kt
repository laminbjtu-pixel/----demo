package com.example.myapplication.ui

import com.google.android.exoplayer2.ExoPlayer

object VideoPlayerManager {

    private var currentPlayer: ExoPlayer? = null

    fun registerPlayer(newPlayer: ExoPlayer) {
        // 如果已有正在播放的播放器，而且不是当前这个 → 暂停
        if (currentPlayer != null && currentPlayer != newPlayer) {
            currentPlayer?.pause()
        }
        currentPlayer = newPlayer
    }

    // 后台暂停视频
    fun pauseAll() {
        currentPlayer?.pause()
    }
    fun release() {
        currentPlayer?.release()
        currentPlayer = null
    }
}
