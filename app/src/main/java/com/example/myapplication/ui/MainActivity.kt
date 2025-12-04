package com.example.myapplication.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.drakeet.multitype.MultiTypeAdapter
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.model.*
import com.example.myapplication.ui.binder.*
import com.example.myapplication.ui.listener.OnFeedItemInteractionListener
import com.example.myapplication.R
import com.example.myapplication.network.NetworkModule

class MainActivity : AppCompatActivity(), OnFeedItemInteractionListener {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: FeedViewModel by viewModels()
    private val adapter = MultiTypeAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NetworkModule.init(applicationContext)  // 初始化
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 下移部分空间
        val resourceId = resources.getIdentifier("status_bar_height", "dimen", "android")
        if (resourceId > 0) {
            val statusBarHeight = resources.getDimensionPixelSize(resourceId)
            binding.root.setPadding(0, statusBarHeight, 0, 0)
        }


        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)   // 不要默认标题

        val customView = layoutInflater.inflate(R.layout.toolbar_custom, null)
        binding.toolbar.addView(customView)

        setupRecyclerView()
        setupSwipeRefresh()
        setupErrorRetry()
        observeViewModel()

        viewModel.loadInitial()
    }

    // RecyclerView 设置
    private fun setupRecyclerView() {
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        adapter.register(BigImageItem::class.java, BigImageItemBinder(this))
        adapter.register(SmallImageItem::class.java, SmallImageItemBinder(this))
        adapter.register(VideoHorizontalListItem::class.java, VideoHorizontalListBinder(this))
        adapter.register(VideoItem::class.java, VideoItemBinder(this))

        adapter.items = emptyList()
        binding.recyclerView.adapter = adapter
    }


    // 下拉刷新
    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refresh()
        }
    }

    // 重试按钮
    private fun setupErrorRetry() {
        binding.retryButton.setOnClickListener {
            binding.errorView.visibility = View.GONE
            binding.progressBar.visibility = View.VISIBLE
            viewModel.refresh()
        }
    }

    // ViewModel state 观察
    private fun observeViewModel() {
        viewModel.state.observe(this) { state ->

            // 1) 控制加载中
            binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

            // 2) 控制下拉刷新动画
            binding.swipeRefresh.isRefreshing = false

            // 3) 错误状态处理
            if (state.error != null) {

                // 有错误 → 显示错误界面
                binding.errorView.visibility = View.VISIBLE
                binding.errorText.text = state.error

                // 隐藏列表
                binding.recyclerView.visibility = View.GONE

            } else {
                // 无错误 → 显示正常内容
                binding.errorView.visibility = View.GONE
                binding.recyclerView.visibility = View.VISIBLE
            }

            // 4) 列表内容更新
            adapter.items = state.items
            adapter.notifyDataSetChanged()
        }
    }

    // 点击详情
    override fun onItemClick(
        position: Int,
        id: String,
        title: String,
        desc: String,
        imageUrl: String?,
        author: String,
        publishTime: String
    ) {
        VideoPlayerManager.pauseAll()   // 进入播放页前暂停主界面视频
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("id", id)
        intent.putExtra("title", title)
        intent.putExtra("desc", desc)
        intent.putExtra("imageUrl", imageUrl)
        intent.putExtra("author", author)
        intent.putExtra("publishTime", publishTime)
        startActivity(intent)
    }


    // 长按删除
    override fun onItemLongPress(position: Int) {
        AlertDialog.Builder(this)
            .setTitle("操作")
            .setItems(arrayOf("不感兴趣", "取消")) { dialog, which ->
                if (which == 0) {
                    viewModel.removeItemAt(position)
                }
                dialog.dismiss()
            }.show()
    }

    override fun onPause() {
        super.onPause()
        VideoPlayerManager.pauseAll()
    }

    override fun onStop() {
        super.onStop()
        VideoPlayerManager.pauseAll()
    }

    override fun onDestroy() {
        super.onDestroy()
        VideoPlayerManager.pauseAll()
    }

}
