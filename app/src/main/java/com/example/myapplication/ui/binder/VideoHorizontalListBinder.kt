package com.example.myapplication.ui.binder

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.drakeet.multitype.ItemViewBinder
import com.example.myapplication.databinding.ItemVideoHorizontalListBinding
import com.example.myapplication.model.VideoHorizontalListItem
import com.example.myapplication.ui.listener.OnFeedItemInteractionListener

class VideoHorizontalListBinder(
    private val listener: OnFeedItemInteractionListener
) : ItemViewBinder<VideoHorizontalListItem, VideoHorizontalListBinder.ViewHolder>() {

    class ViewHolder(val binding: ItemVideoHorizontalListBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        inflater: LayoutInflater,
        parent: ViewGroup
    ): ViewHolder {
        val binding = ItemVideoHorizontalListBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, item: VideoHorizontalListItem) {
        val context = holder.binding.root.context

        // 设置标题
        holder.binding.tvSectionTitle.text = item.title

        val innerAdapter = VideoHorizontalInnerAdapter(
            items = item.videos,
            listener = listener
        )

        holder.binding.recyclerHorizontal.apply {
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = innerAdapter
            setHasFixedSize(true)
        }
    }
}
