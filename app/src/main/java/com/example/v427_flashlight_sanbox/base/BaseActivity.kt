package com.example.v427_flashlight_sanbox.base

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.viewbinding.ViewBinding
import com.example.v427_flashlight_sanbox.utils.FrameworkUtil

abstract class BaseActivity<VB : ViewBinding>(
    private val inflater: (LayoutInflater) -> VB
) : AppCompatActivity() {

    // Set to false to draw content behind status bar (fullscreen)
    // Set to true to draw content below status bar (default)
    protected open val belowStatusBar: Boolean = true

    protected val binding: VB by lazy { inflater(layoutInflater) }

    open fun bindViewModel() {}
    open fun bindView() {}
    open fun initView() {}

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus && Build.VERSION.SDK_INT <= Build.VERSION_CODES.Q) {
            hideNavigationBarInLowerAndroid()
        }
    }

    private fun hideNavigationBar() {
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.Q) {
            hideNavigationBarInLowerAndroid()
        } else {
            WindowInsetsControllerCompat(window, binding.root).let { controller ->
                controller.hide(WindowInsetsCompat.Type.navigationBars())
                controller.systemBarsBehavior =
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        }
    }

    @Suppress("DEPRECATION")
    private fun hideNavigationBarInLowerAndroid() {
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION or
                    View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
    }

    private fun setEdgeToEdge() {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = Color.TRANSPARENT
        window.navigationBarColor = Color.TRANSPARENT

        val targetView = binding.root
        WindowInsetsControllerCompat(window, targetView).apply {
            isAppearanceLightStatusBars = true
        }

        ViewCompat.setOnApplyWindowInsetsListener(targetView) { view, insets ->
            val systemBarsInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())

            if (belowStatusBar) {
                val insetBottom = if (imeVisible) imeInsets.bottom else 0
                view.setPadding(
                    systemBarsInsets.left,
                    systemBarsInsets.top,
                    systemBarsInsets.right,
                    insetBottom
                )
            } else {
                val insetBottom = if (imeVisible) imeInsets.bottom else 0
                view.setPadding(0, 0, 0, insetBottom)
            }
            insets
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FrameworkUtil.setLocale(this)

        setContentView(binding.root)
        setEdgeToEdge()
        hideNavigationBar()

        initView()
        bindView()
        bindViewModel()
    }
}
