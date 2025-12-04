package com.example.myapplication.ui.binder

import android.view.LayoutInflater
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.drakeet.multitype.ItemViewBinder
import com.example.myapplication.databinding.ItemSmallImageBinding
import com.example.myapplication.model.SmallImageItem
import com.example.myapplication.ui.listener.OnFeedItemInteractionListener

class SmallImageItemBinder(
    private val listener: OnFeedItemInteractionListener
) : ItemViewBinder<SmallImageItem, SmallImageItemBinder.ViewHolder>() {

    class ViewHolder(val binding: ItemSmallImageBinding) :
        androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(inflater: LayoutInflater, parent: ViewGroup): ViewHolder {
        val binding = ItemSmallImageBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, item: SmallImageItem) {
        val b = holder.binding

        b.title.text = item.title
        Glide.with(b.root).load(item.thumbUrl).into(b.thumb)
        b.meta.text = "${item.author} · ${item.publishTime}"

        b.root.setOnClickListener {
            listener.onItemClick(
                holder.bindingAdapterPosition,
                item.id,
                item.title,
                item.desc,
                item.thumbUrl,
                item.author,
                item.publishTime
            )
        }

        b.root.setOnLongClickListener {
            listener.onItemLongPress(holder.bindingAdapterPosition)
            true
        }
    }
}
