package com.fluper.curve_user_android.base

import android.app.Application
import android.content.Context
import com.fluper.curve_user_android.Localization.ConvertLanguage
import com.fluper.curve_user_android.util.SharedPreference


class MyApplication:Application() {
    val TAG="CurveUser"
//    override fun attachBaseContext(newBase: Context) {
//        val lang = SharedPreference.get(newBase).selectedLanguage ?: "en"
//        val context = ConvertLanguage.wrap(newBase, lang)
//        super.attachBaseContext(context)
//    }
    companion object {
        lateinit var    appContext: Context
    }

    override fun onCreate() {
        super.onCreate()
        appContext = this
    }
}