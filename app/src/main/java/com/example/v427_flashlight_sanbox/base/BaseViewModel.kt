package com.example.v427_flashlight_sanbox.base

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

open class BaseViewModel : ViewModel() {
    private val _isLoading = MutableLiveData<Boolean>()
    private var countLoading = 0
    val isLoading: LiveData<Boolean> get() = _isLoading

    protected fun hideLoading() {
        synchronized(this) {
            countLoading--
            _isLoading.postValue(countLoading > 0)
        }
    }

    protected fun showLoading() {
        synchronized(this) {
            countLoading++
            _isLoading.postValue(countLoading > 0)
        }
    }
}
