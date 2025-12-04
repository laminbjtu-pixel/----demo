package com.example.myapplication.ui

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.myapplication.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 整体下移一个“状态栏高度”
        val resourceId = resources.getIdentifier("status_bar_height", "dimen", "android")
        if (resourceId > 0) {
            val statusBarHeight = resources.getDimensionPixelSize(resourceId)
            binding.root.setPadding(0, statusBarHeight, 0, 0)
        }

        // ========== Toolbar ==========
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
//        // 手动设置左上角返回图标
//        binding.toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
//        // 为了操作简单将整个bar设置为返回触发
//        binding.toolbar.setOnClickListener { finish() }


        // ========== 接收数据 ==========
        val rawTitle = intent.getStringExtra("title") ?: ""
        val desc     = intent.getStringExtra("desc") ?: ""
        val imageUrl = intent.getStringExtra("imageUrl")
        val author   = intent.getStringExtra("author") ?: "新华社"
        val publish  = intent.getStringExtra("publishTime") ?: "2025-01-02 10:23"

        // Toolbar 只放主标题，不要太长
        supportActionBar?.title = rawTitle.split("｜")[0]

        // ========== UI 显示 ==========
        // 1) 拆分 title → 主标题 + 副标题
        val parts = rawTitle.split("｜")
        val mainTitle = parts.getOrNull(0) ?: ""
        val subTitle  = parts.getOrNull(1) ?: ""

        binding.title.text = mainTitle
        binding.subtitle.text = subTitle

        // 2) 元信息（作者 + 时间）
        binding.meta.text = "$author · $publish"

        // 3) 正文内容
        binding.desc.text = desc

        // 4) 大图（可无）
        if (!imageUrl.isNullOrEmpty()) {
            binding.image.visibility = android.view.View.VISIBLE
            Glide.with(this).load(imageUrl).into(binding.image)
        } else {
            binding.image.visibility = android.view.View.GONE
        }
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
