package com.example.v427_flashlight_sanbox.base

import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

abstract class BaseViewHolder<T, VB : ViewBinding>(
    protected val binding: VB
) : RecyclerView.ViewHolder(binding.root) {

    abstract fun onBindData(item: T)

    open fun onBindData(item: T, position: Int): Boolean {
        return false
    }
}
