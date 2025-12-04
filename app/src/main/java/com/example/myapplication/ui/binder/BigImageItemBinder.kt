package com.example.myapplication.ui.binder

import android.view.LayoutInflater
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.drakeet.multitype.ItemViewBinder
import com.example.myapplication.databinding.ItemBigImageBinding
import com.example.myapplication.model.BigImageItem
import com.example.myapplication.ui.listener.OnFeedItemInteractionListener

class BigImageItemBinder(
    private val listener: OnFeedItemInteractionListener
) : ItemViewBinder<BigImageItem, BigImageItemBinder.ViewHolder>() {

    class ViewHolder(val binding: ItemBigImageBinding) :
        androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(inflater: LayoutInflater, parent: ViewGroup): ViewHolder {
        val binding = ItemBigImageBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, item: BigImageItem) {
        val b = holder.binding

        b.title.text = item.title
        Glide.with(b.root).load(item.imageUrl).into(b.image)
        b.meta.text = "${item.author} · ${item.publishTime}"

        b.root.setOnClickListener {
            listener.onItemClick(
                holder.bindingAdapterPosition,
                item.id,
                item.title,
                item.desc,
                item.imageUrl,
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
