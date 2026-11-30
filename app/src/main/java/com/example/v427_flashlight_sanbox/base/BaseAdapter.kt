package com.example.v427_flashlight_sanbox.base

import android.annotation.SuppressLint
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

abstract class BaseAdapter<T, VB : ViewBinding, VH : BaseViewHolder<T, VB>> : RecyclerView.Adapter<VH>() {

    private val listData = mutableListOf<T>()
    val currentList: List<T>
        get() = listData

    override fun onBindViewHolder(holder: VH, position: Int) {
        if (position < listData.size) {
            if (!holder.onBindData(listData[position], position)) {
                holder.onBindData(listData[position])
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(data: List<T>) {
        listData.clear()
        listData.addAll(data)
        notifyDataSetChanged()
    }

    override fun getItemCount() = listData.size
}
