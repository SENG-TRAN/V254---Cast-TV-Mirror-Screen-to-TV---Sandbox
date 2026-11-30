package com.example.v427_flashlight_sanbox.base

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.viewbinding.ViewBinding
import com.example.v427_flashlight_sanbox.R

abstract class BaseDialog<T : ViewBinding>(context: Context) :
    Dialog(context, R.style.reskin_full_screen_dialog) {

    lateinit var binding: T

    open fun initView() {}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(getInflatedLayout(layoutInflater))
        setCancelable(false)
        setCanceledOnTouchOutside(false)
        initView()
        listener()
    }

    private fun getInflatedLayout(inflater: LayoutInflater): View {
        binding = setBinding(inflater)
        return binding.root
    }

    open fun listener() {}

    abstract fun setBinding(layoutInflater: LayoutInflater): T
}
