package com.example.caloriecounter.utils

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import java.util.*

object LocalizationManager {

    val supportedLanguages = mapOf(
        "en" to "English",
        "ar" to "العربية",
        "fr" to "Français",
        "es" to "Español",
        "de" to "Deutsch"
    )

 //تغير اللغة مباشرةً
    fun setLocale(context: Context, languageCode: String): Context {
        return if (supportedLanguages.containsKey(languageCode)) {
            val locale = Locale(languageCode)
            Locale.setDefault(locale)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                val config = Configuration(context.resources.configuration)
                config.setLocale(locale)
                config.setLayoutDirection(locale)

                val localeList = LocaleList(locale)
                LocaleList.setDefault(localeList)
                config.setLocales(localeList)

                context.createConfigurationContext(config)
            } else {
                val config = Configuration(context.resources.configuration)
                config.locale = locale
                config.setLayoutDirection(locale)
                context.resources.updateConfiguration(config, context.resources.displayMetrics)
                context
            }
        } else {
            context
        }
    }

    /**
     * تغيير اللغة وحفظها
     */
    fun setLocaleAndSave(context: Context, languageCode: String) {
        LanguagePrefs.saveLanguage(context, languageCode)
        setLocale(context, languageCode)
    }

    /**
     * جلب اللغة الحالية
     */
    fun getCurrentLanguage(context: Context): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            context.resources.configuration.locales.get(0).language
        } else {
            @Suppress("DEPRECATION")
            context.resources.configuration.locale.language
        }
    }

    fun getLanguageDisplayName(code: String): String {
        return supportedLanguages[code] ?: code
    }

    fun isLanguageSupported(code: String): Boolean {
        return supportedLanguages.containsKey(code)
    }
}