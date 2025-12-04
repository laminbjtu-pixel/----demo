package com.example.myapplication.ui.binder

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.databinding.ItemVideoHorizontalInnerBinding
import com.example.myapplication.model.VideoItem
import com.example.myapplication.ui.VideoPlayerActivity
import com.example.myapplication.ui.listener.OnFeedItemInteractionListener

class VideoHorizontalInnerAdapter(
    private val items: List<VideoItem>,
    private val listener: OnFeedItemInteractionListener
) : RecyclerView.Adapter<VideoHorizontalInnerAdapter.InnerViewHolder>() {

    class InnerViewHolder(val binding: ItemVideoHorizontalInnerBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InnerViewHolder {
        val binding = ItemVideoHorizontalInnerBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return InnerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: InnerViewHolder, position: Int) {
        val item = items[position]
        val b = holder.binding

        b.title.text = item.title
        Glide.with(b.cover)
            .load(item.coverUrl)
            .into(b.cover)

        // 点击播放进入真正的视频播放页
        b.root.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, VideoPlayerActivity::class.java)
            intent.putExtra("videoUrl", item.videoUrl)
            intent.putExtra("title", item.title)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = items.size
}
