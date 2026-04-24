package com.fluper.curve_user_android.util

import android.content.Context
import android.net.ConnectivityManager

//--------------------------------Define NetworkUtils Object:: DeveloperUpendra--------------------------------//
object NetworkUtil {
    fun isConnectionAvailable(context: Context): Boolean {
        var status = false
        return try {
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val netInfo = connectivityManager.activeNetworkInfo
            status = netInfo != null && netInfo.isConnected
            if (!status){
                showToastC(context,"Please check your internet connection and try again")
            }
            status
        } catch (e: Exception) {
            e.printStackTrace()
            showToastC(context,"Please check your internet connection and try again")
            false
        }
    }
}
