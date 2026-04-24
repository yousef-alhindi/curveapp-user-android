package com.fluper.curve_user_android.request

import android.content.Context
import com.google.gson.Gson

data class UserProfileSaveModel(
//    val email:String?,
    val profileImage:String?,
    val countryCode: String?,
    val mobileNumber: String?,
    val fullName: String?,
    val gender: Int?,
    val genderType:String?,
    val dob:String?,
    val height: String?,
    val weight: String?)

fun saveUserToPreferences(context: Context, user: UserProfileSaveModel?=null) {
    val sharedPreferences = context.getSharedPreferences("MyAppPreferences", Context.MODE_PRIVATE)
    val editor = sharedPreferences.edit()
    // Convert the User object to JSON string
    val gson = Gson()
    val userJson = gson.toJson(user)
    // Save the JSON string in SharedPreferences
    editor.putString("user", userJson)
    editor.apply()
}


/*fun saveUserToPreferences(context: Context, user: UserProfileSaveModel?) {
    val sharedPreferences = context.getSharedPreferences("MyAppPreferences", Context.MODE_PRIVATE)
    val editor = sharedPreferences.edit()
    val gson = Gson()

    if (user == null) {
        // Remove key instead of saving "null"
        editor.remove("user")
    } else {
        val userJson = gson.toJson(user)
        editor.putString("user", userJson)
    }

    editor.apply()
}*/


fun getUserFromPreferences(context: Context): UserProfileSaveModel? {
    val sharedPreferences = context.getSharedPreferences("MyAppPreferences", Context.MODE_PRIVATE)
    val gson = Gson()
    // Retrieve the JSON string
    val userJson = sharedPreferences.getString("user", null)
    // Convert JSON string back to User object
    return if (userJson != null) {
        gson.fromJson(userJson, UserProfileSaveModel::class.java)
    } else {
        null
    }
}