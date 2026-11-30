package com.example.v427_flashlight_sanbox.utils

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.SystemClock
import android.view.View
import androidx.core.view.isVisible

fun View.visible() {
    this.visibility = View.VISIBLE
}

fun View.gone() {
    this.visibility = View.GONE
}

fun View.invisible() {
    this.visibility = View.INVISIBLE
}

var View.visibleOrGone: Boolean
    get() = isVisible
    set(value) {
        visibility = if (value) View.VISIBLE else View.GONE
    }

fun Context.findActivity(): Activity? {
    var ctx = this
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}

fun View.tap(debounceTime: Long = 500L, action: (view: View) -> Unit) {
    var lastClickTimestamp = 0L
    setOnClickListener { v ->
        val currentTime = SystemClock.elapsedRealtime()
        if (currentTime - lastClickTimestamp >= debounceTime) {
            lastClickTimestamp = currentTime
            action(v)
        }
    }
}
