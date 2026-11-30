package com.example.v427_flashlight_sanbox.utils

import android.content.Context
import android.content.res.Configuration
import androidx.core.content.edit
import java.util.Locale

object FrameworkUtil {

    private const val KEY_LANGUAGE = "KEY_LANGUAGE"
    private var myLocale: Locale? = null

    private fun setPreLanguage(context: Context, language: String?) {
        if (!language.isNullOrEmpty()) {
            val preferences = context.getSharedPreferences("data", Context.MODE_PRIVATE)
            preferences.edit {
                putString(KEY_LANGUAGE, language)
            }
        }
    }

    fun saveLocale(context: Context, lang: String?) {
        setPreLanguage(context, lang)
    }

    fun putBoolean(context: Context, key: String, value: Boolean) {
        val sharedPref = context.getSharedPreferences("MySharedPreferences", Context.MODE_PRIVATE)
        sharedPref.edit { putBoolean(key, value) }
    }

    fun getLocale(context: Context): Locale {
        myLocale = Locale(getPreLanguage(context))
        myLocale?.let { Locale.setDefault(it) }
        return myLocale as Locale
    }

    fun getPreLanguage(mContext: Context?): String {
        if (mContext == null) return "en"
        val preferences = mContext.getSharedPreferences("data", Context.MODE_PRIVATE)
        return preferences.getString(KEY_LANGUAGE, "") ?: "en"
    }

    fun setLocale(context: Context) {
        val language = getPreLanguage(context)
        if (language.isEmpty()) {
            val config = Configuration()
            val locale = Locale.getDefault()
            Locale.setDefault(locale)
            config.locale = locale
            @Suppress("DEPRECATION")
            context.resources.updateConfiguration(config, context.resources.displayMetrics)
        } else {
            changeLang(language, context)
        }
    }

    private fun changeLang(lang: String, context: Context) {
        if (lang.isEmpty()) return
        myLocale = Locale(lang)
        saveLocale(context, lang)
        myLocale?.let { Locale.setDefault(it) }
        val config = Configuration()
        config.locale = myLocale
        @Suppress("DEPRECATION")
        context.resources.updateConfiguration(config, context.resources.displayMetrics)
    }
}
