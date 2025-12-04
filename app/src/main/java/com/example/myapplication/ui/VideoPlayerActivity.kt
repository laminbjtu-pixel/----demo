package com.example.myapplication.ui

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityVideoPlayerBinding
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.SimpleExoPlayer

class VideoPlayerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVideoPlayerBinding
    private var player: SimpleExoPlayer? = null
    private var playbackPosition: Long = 0L  // 保存进度

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVideoPlayerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val resourceId = resources.getIdentifier("status_bar_height", "dimen", "android")
        if (resourceId > 0) {
            val statusBarHeight = resources.getDimensionPixelSize(resourceId)
            binding.root.setPadding(0, statusBarHeight, 0, 0)
        }


        val url = intent.getStringExtra("videoUrl") ?: ""
        val title = intent.getStringExtra("title") ?: "视频播放"

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.title = title

    }

    private fun initPlayer(url: String) {
        player = SimpleExoPlayer.Builder(this).build()
        binding.playerView.player = player

        val mediaItem = MediaItem.fromUri(Uri.parse(url))
        player?.apply {
            setMediaItem(mediaItem)
            // 恢复进度
            seekTo(playbackPosition)
            prepare()
            playWhenReady = true
        }
    }

    override fun onStart() {
        super.onStart()
        val url = intent.getStringExtra("videoUrl") ?: ""
        initPlayer(url)
    }

    override fun onPause() {
        super.onPause()
        // 保存播放进度
        playbackPosition = player?.currentPosition ?: 0L
        player?.pause()  // 只暂停，不销毁
    }

    override fun onStop() {
        super.onStop()
        player?.release()  // 正式释放
        player = null
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
