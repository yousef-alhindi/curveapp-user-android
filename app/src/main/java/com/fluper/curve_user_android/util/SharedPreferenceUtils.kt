package com.fluper.curve_user_android.util

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.UserProfileSaveModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


//--------------------------------Define Preference:: DeveloperDaya--------------------------------//

class SharedPreference(context: Context) {

    val preference: SharedPreferences =
        context.getSharedPreferences(context.getString(R.string.app_name), Context.MODE_PRIVATE)
    val editor: SharedPreferences.Editor = preference.edit()

    companion object {
        const val  IS_USER_EXIST="isUserExist"

        var instance: SharedPreference? = null
        fun get(ctx: Context): SharedPreference {
            if (instance == null) {
                instance = SharedPreference(ctx)
            }
            return instance!!
        }
    }


    operator fun SharedPreferences.set(key: String, value: Any?) {
        when (value) {
            is Int -> edit { it.putInt(key, value) }
            is String? -> edit { it.putString(key, value) }
            is Boolean -> edit { it.putBoolean(key, value) }
            is Float -> edit { it.putFloat(key, value) }
            is Long -> edit { it.putLong(key, value) }
            else -> Log.e("TAG", "Setting shared pref failed for key: $key and value: $value ")
        }
    }

    private inline fun SharedPreferences.edit(operation: (SharedPreferences.Editor) -> Unit) {
        val editor = this.edit()
        operation(editor)
        editor.apply()
    }

    inline operator fun <reified T : Any> SharedPreferences.get(
        key: String,
        defaultValue: T? = null
    ): T? {
        return when (T::class) {
            String::class -> getString(key, defaultValue as? String) as T?
            Int::class -> getInt(key, defaultValue as? Int ?: -1) as T?
            Boolean::class -> getBoolean(key, defaultValue as? Boolean ?: false) as T?
            Float::class -> getFloat(key, defaultValue as? Float ?: -1f) as T?
            Long::class -> getLong(key, defaultValue as? Long ?: -1) as T?
            else -> throw UnsupportedOperationException("Not yet implemented")
        }
    }
    //--------------------------------Define Your Global Variable Here:: DeveloperDaya--------------------------------//

    var dob: String?
        get() = preference.getString("dob", "")
        set(value) = preference.edit().putString("dob", value).apply()

    var height: String?
        get() = preference.getString("height", "")
        set(value) = preference.edit().putString("height", value).apply()

    var weight: String?
        get() = preference.getString("weight", "")
        set(value) = preference.edit().putString("weight", value).apply()

    var gender: Int
        get() = preference.getInt("gender", 0)
        set(value) = preference.edit().putInt("gender", value).apply()

    var senderImage1: String?
        get() = preference.getString("senderImage", "")
        set(value) = preference.edit().putString("senderImage", value).apply()


    var fullName: String
        get() = preference["fullName", ""]?:""
        set(value) = preference.set("fullName", value)



    var accessToken: String
        get() = preference["accessToken", ""]?:""
        set(value) = preference.set("accessToken", value)

    var deviceToken: String
        get() = preference["deviceToken", ""]?:""
        set(value) = preference.set("deviceToken", value)


    var mobileNumber: String
        get() = preference["mobileNumber1", ""]?:""
        set(value) = preference.set("mobileNumber1", value)


    var userID: String
        get() = preference["userID", ""]?:""
        set(value) = preference.set("userID", value)

    var senderImage: String
        get() = preference["senderImage", ""]?:""
        set(value) = preference.set("senderImage", value)

    var userExist:Boolean
        get() = preference[IS_USER_EXIST,false]?:false
        set(value) = preference.set(IS_USER_EXIST,value)

    var isLogin: Boolean
        get() = preference["isLogin", false]?:false
        set(value) = preference.set("isLogin", value)
    
    var isSocialLogin: Boolean
        get() = preference["isSocialLogin", false]?:false
        set(value) = preference.set("isSocialLogin", value)

    var myCurrentScreen: String
        get() = preference["myCurrentScreen", ""]?:""
        set(value) = preference.set("myCurrentScreen", value)

    var isAppInstalled: Boolean
        get() = preference["isAppInstalled", false]?:false
        set(value) = preference.set("isAppInstalled", value)

    fun removePreferences() {
        editor.clear().apply()
    }
    var selectedLanguage: String?
        get() = preference["selectedLanguage", ""]?:""
        set(value) = preference.set("selectedLanguage", value)

    var addressDetails: String
        get() = preference["addressDetails", ""]?:""
        set(value) = preference.set("addressDetails", value)

    var addressDetailsMigrate: String
        get() = preference["addressDetailsMigrate", ""]?:""
        set(value) = preference.set("addressDetailsMigrate", value)


    var addressID: String
        get() = preference["addressID", ""]?:""
        set(value) = preference.set("addressID", value)





    var addressIDMigrate: String
        get() = preference["addressIDMigrate", ""]?:""
        set(value) = preference.set("addressIDMigrate", value)


    var migrateLatitude: String
        get() = preference["migrateLatitude", ""]?:""
        set(value) = preference.set("migrateLatitude", value)

    var migrateLLong: String
        get() = preference["migrateLLong", ""]?:""
        set(value) = preference.set("migrateLLong", value)
    var migrateLRemark: String
        get() = preference["migrateLRemark", ""]?:""
        set(value) = preference.set("migrateLRemark", value)

    var addresslabel:String
        get() = preference["addresslabel","Select Address"]?:"Select Address"
        set(value) = preference.set("addresslabel",value)

    var addresslabelMigrate:String
        get() = preference["addresslabelMigrate","Select Address"]?:"Select Address"
        set(value) = preference.set("addresslabelMigrate",value)


    var deliveryAmount: Int
        get() = preference["deliveryAmount", 0]?:0
        set(value) = preference.set("deliveryAmount", value)

    var deliveryAmountPackage: Int
        get() = preference["deliveryAmountPackage", 0]?:0
        set(value) = preference.set("deliveryAmountPackage", value)

    var deliveryAdminAmountPackage: Int
        get() = preference["deliveryAdminAmountPackage", 0]?:0
        set(value) = preference.set("deliveryAdminAmountPackage", value)

    var estimatedDeliveryTime: String
        get() = preference["estimatedDeliveryTime", "0"]?:"0"
        set(value) = preference.set("estimatedDeliveryTime", value)

    var selectType: String
        get() = preference["selectType", "other"]?:"other"
        set(value) = preference.set("selectType", value)


    var skipProfile: Boolean
        get() = preference["skipProfile", false]?:false
        set(value) = preference.set("skipProfile", value)

    var packageDuration: Int
        get() = preference["packageDuration", 1]?:1
        set(value) = preference.set("packageDuration", value)

    var selectedScreenPackage: String
        get() = preference["selectedScreenPackage", "pack"]?:"pack"
        set(value) = preference.set("selectedScreenPackage", value)

    var homeAddressCoordinates: List<Double>
        get() {
            val jsonString = preference.getString("homeAddressCoordinates", null)
            return if (jsonString != null) {
                val type = object : TypeToken<List<Double>>() {}.type
                Gson().fromJson(jsonString, type)
            } else {
                emptyList()
            }
        }
        set(value) {
            val jsonString = Gson().toJson(value)
            preference.edit().putString("homeAddressCoordinates", jsonString).apply()
        }

    var restaurantAddressCoordinates: List<Double>
        get() {
            val jsonString = preference.getString("restaurantAddressCoordinates", null)
            return if (jsonString != null) {
                val type = object : TypeToken<List<Double>>() {}.type
                Gson().fromJson(jsonString, type)
            } else {
                emptyList()
            }
        }
        set(value) {
            val jsonString = Gson().toJson(value)
            preference.edit().putString("restaurantAddressCoordinates", jsonString).apply()
        }

}