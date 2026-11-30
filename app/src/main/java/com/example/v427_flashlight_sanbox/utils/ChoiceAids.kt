package com.example.v427_flashlight_sanbox.utils

import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import androidx.core.content.edit

object ChoiceAids {

    private var mSharePref: SharedPreferences? = null
    const val LANGUAGE_SETTING = "LANGUAGE_SETTING"
    private const val PREF_NAME = "Flashlight_SharePreference"

    fun init(context: Context?) {
        if (mSharePref == null && context != null) {
            mSharePref = PreferenceManager.getDefaultSharedPreferences(context)
        }
    }

    fun getString(context: Context, nameString: String): String? {
        val pre = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pre.getString(nameString, null)
    }

    fun getString(context: Context, key: String, defValue: String = ""): String {
        val pre = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pre.getString(key, defValue) ?: defValue
    }

    fun setString(context: Context, nameString: String, value: String) {
        val pre = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        pre.edit {
            putString(nameString, value)
        }
    }

    fun getInt(context: Context, nameString: String, defValue: Int = 0): Int {
        val pre = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pre.getInt(nameString, defValue)
    }

    fun setInt(context: Context, nameString: String, value: Int) {
        val pre = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        pre.edit {
            putInt(nameString, value)
        }
    }

    fun getBoolean(context: Context, nameString: String, defValue: Boolean = false): Boolean {
        val pre = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pre.getBoolean(nameString, defValue)
    }

    fun setBoolean(context: Context, nameString: String, value: Boolean) {
        val pre = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        pre.edit {
            putBoolean(nameString, value)
        }
    }
}
