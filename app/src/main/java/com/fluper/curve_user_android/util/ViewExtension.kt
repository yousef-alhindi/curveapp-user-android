package com.fluper.curve_user_android.util

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.location.Geocoder
import android.location.LocationManager
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.response.restaurant.HomePageRestaurantResponse
import com.google.gson.Gson
import com.lanistafottball.base.ErrorModel
import com.fluper.curve_user_android.util.Constant.PASSWORD_PATTERN
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import org.json.JSONObject
import retrofit2.HttpException
import retrofit2.Response
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale
import java.util.regex.Matcher
import java.util.regex.Pattern

suspend fun <T> handleApiResponse(
    call: suspend () -> Response<T>,
    onSuccess: (T) -> Unit,
    onError: (String) -> Unit
) {
    try {
        val response = call.invoke()
        if (response.isSuccessful) {
            onSuccess(response.body()!!)
        } else {
            val errorMessage = ErrorUtil.parseApiError(response.errorBody())
            Log.d("TAG", "handleApiResponse: $errorMessage")
            onError("Something went wrong, please try again later")
        }
    } catch (e: HttpException) {
        val errorMessage = ErrorUtil.parseApiError(e.response()?.errorBody())
        onError(errorMessage)
    } catch (e: Exception) {
        onError(e.message ?: "Something went wrong, please try again later")
    }
}
fun String?.toDateFormat(): String {
    return try {
        if (this.isNullOrEmpty()) return ""
        val timestamp = this.toLong()
        val date = Date(timestamp)
        val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        format.format(date)
    } catch (e: Exception) {
        ""
    }
}
fun shareApp(context: Context) {
    val appPackageName = context.packageName
    val playStoreUrl = "https://play.google.com/store/apps/details?id=$appPackageName"
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Check out this app")
        putExtra(Intent.EXTRA_TEXT, "Download the app from Play Store:\n$playStoreUrl")
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    context.startActivity(Intent.createChooser(shareIntent, "Share via"))
}

fun rateApp(context: Context) {
    val appPackageName = context.packageName
    try {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("market://details?id=$appPackageName")
        )
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)

    } catch (e: ActivityNotFoundException) {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")
        )
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}




fun String?.toDateFormatWithTime(): String {
    return try {
        if (this.isNullOrEmpty()) return ""
        val timestamp = this.toLong()
        val date = Date(timestamp)
        val format = SimpleDateFormat("dd MMM yyyy, hh a", Locale.getDefault())
        format.format(date).uppercase(Locale.getDefault())
    } catch (e: Exception) {
        ""
    }
}


fun Double.removeZero(): String {
    return if (this % 1.0 == 0.0) {
        this.toInt().toString()
    } else {
        this.toString()
    }
}


suspend fun <T> handleApiResponse1(
    call: suspend () -> Response<T>,
    onSuccess: (T) -> Unit,
    onError: (String) -> Unit
) {
    try {
        val response = call.invoke()
        if (response.isSuccessful) {
            onSuccess(response.body()!!)
        } else {
            val errorMessage = ErrorUtil.parseApiError(response.errorBody())
            onError(errorMessage)
        }
    } catch (e: HttpException) {
        val errorMessage = ErrorUtil.parseApiError(e.response()?.errorBody())
        onError(errorMessage)
    } catch (e: Exception) {
        onError(e.message ?: "Something went wrong, please try again later")
    }
}


fun ComponentActivity.dialog1(message: String) {
    var dialog = AlertDialog.Builder(this).create()
    val v = LayoutInflater.from(this).inflate(R.layout.error_dialog, null)
    dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
        setCancelable(false)
        val btn = v.findViewById<TextView>(R.id.okBtn)
        val msg = v.findViewById<TextView>(R.id.msg)
        msg.text = message
        btn.setOnClickListener {
            dialog.dismiss()
        }

    }.show()

}

fun String.toColorOrDefault(defaultColor: Color = Color.Black): Color {
    return try {
        Log.d("toColorOrDefault", "toColorOrDefault->>>:$this")
        Color(android.graphics.Color.parseColor(this))
    } catch (e: Exception) {
        defaultColor
    }
}


fun String.toColor(): Color {
    val colorString = if (this.startsWith("#")) this else "#$this"
    return Color(android.graphics.Color.parseColor(colorString))
}
fun String?.toColorSafe(defaultColor: Color = Color.Black): Color {
    return try {
        val colorString = if (!this.isNullOrBlank()) {
            if (this.startsWith("#")) this else "#$this"
        } else {
            return defaultColor
        }
        Color(android.graphics.Color.parseColor(colorString))
    } catch (e: Exception) {
        defaultColor
    }
}

fun String?.toColorIntWithAlpha(alpha: Float, defaultColor: Int = android.graphics.Color.BLACK): Int {
    return try {
        val rawColor = this.toColorIntSafe(defaultColor)
        val a = (alpha * 255).toInt()  // convert 0–1 alpha into 0–255
        (rawColor and 0x00FFFFFF) or (a shl 24)
    } catch (e: Exception) {
        defaultColor
    }
}


fun String?.toColorIntSafe(defaultColor: Int = android.graphics.Color.BLACK): Int {
    return try {
        val colorString = if (!this.isNullOrBlank()) {
            if (this.startsWith("#")) this else "#$this"
        } else {
            return defaultColor
        }
        android.graphics.Color.parseColor(colorString)
    } catch (e: Exception) {
        defaultColor
    }
}



fun ComponentActivity.checkPermissions(): Boolean {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        return (ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.READ_MEDIA_IMAGES
        ) == PackageManager.PERMISSION_GRANTED)
    } else {
        return (ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
        ) == PackageManager.PERMISSION_GRANTED)
    }
}

fun ComponentActivity.getPath(uri: Uri?): String? {
    val projection = arrayOf<String>(MediaStore.Images.Media.DATA)
    val cursor = contentResolver.query(uri!!, projection, null, null, null) ?: return null
    val column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA)
    cursor.moveToFirst()
    val s = cursor.getString(column_index)
    cursor.close()
    return s
}

fun convertFormFileToMultipartBody(key: String, file: File?): MultipartBody.Part? = file?.let {
    MultipartBody.Part.createFormData(
        key, it.name,
        it.asRequestBody("image/*".toMediaTypeOrNull())
    )

}

@RequiresApi(Build.VERSION_CODES.O)
fun formatDate(inputDate: String): String {
    // Parse the input date string
    val formatterInput = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val date = LocalDate.parse(inputDate, formatterInput)

    // Format the date to "dd MMM yyyy" (e.g., "01 Apr 2024")
    val formatterOutput = DateTimeFormatter.ofPattern("dd MMM yyyy")
    val formattedDate = date.format(formatterOutput)

    return formattedDate
}

/*.....................fun getImage Uri........................*/
fun ComponentActivity.getImageUri(inImage: Bitmap): Uri {
    val bytes = ByteArrayOutputStream()
    inImage.compress(Bitmap.CompressFormat.JPEG, 100, bytes)
    val path = MediaStore.Images.Media.insertImage(
        this.contentResolver, inImage, "IMG_${System.currentTimeMillis()}", null
    )
    return Uri.parse(path)
}

fun displayErrorMessage(context: Context, exception: HttpException) {
    try {
        val errorBody = Gson().fromJson(
            exception.response()!!.errorBody()!!.charStream(),
            ErrorModel::class.java
        )

        showToastC(context, errorBody.message)

    } catch (e: Exception) {
        showToastC(context, context.getString(R.string.something_went_wrong))
    }
}

fun ComponentActivity.showToast(message: String) {
    Toast.makeText(this, "$message", Toast.LENGTH_SHORT).show()
}

fun ComponentActivity.showToastLong(msg: String) {
    Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
}

fun showToastC(context: Context, message: String) {
    Toast.makeText(context, "$message", Toast.LENGTH_SHORT).show()
}

//fun ComponentActivity.showToast(msg:String)
//{
//    Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
//}


fun showDialog(context: Context, message: String) {
    var dialog = AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.error_dialog, null)
    dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
        setCancelable(false)
        val btn = v.findViewById<TextView>(R.id.okBtn)
        val msg = v.findViewById<TextView>(R.id.msg)
        msg.text = message
        btn.setOnClickListener {
            dialog.dismiss()
        }

    }.show()

}

fun transparentStatusBar(activity: ComponentActivity) {
    WindowCompat.setDecorFitsSystemWindows(activity.window, false)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        activity.window.setDecorFitsSystemWindows(false)
        activity.window.statusBarColor = Color.Transparent.toArgb()
        activity.window.navigationBarColor = Color.Transparent.toArgb()
    } else {
        @Suppress("DEPRECATION")
        activity.window.decorView.systemUiVisibility =
            activity.window.decorView.systemUiVisibility or
                    android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        @Suppress("DEPRECATION")
        activity.window.statusBarColor = Color.Transparent.toArgb()
    }
}

fun String.isValidPassword(): Boolean {
    return if (this.length < 8) {
        false
    } else {
        val matcher: Matcher
        val pattern = Pattern.compile(PASSWORD_PATTERN)
        matcher = pattern.matcher(this)
        matcher.matches()
    }
}

fun getddDate(times: Long): String {
    val timestamp = times // Replace this with your timestamp

    val date = Date(timestamp)
    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val formattedDate = sdf.format(date)

    return formattedDate
}

fun isGPSEnabled(context: Context): Boolean {
    val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
}

fun getAddress(latitude: Double, longitude: Double, context: Activity): String? {
    if (latitude != 0.0) {
        val geocoder = Geocoder(context, Locale.getDefault())
        var addresses: MutableList<android.location.Address>? = null
        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1)
        } catch (e: IOException) {
            Log.e("AddressHelper", "Error getting address from location: $e")
        }

        return addresses?.get(0)?.getAddressLine(0).toString()
    } else {
        return ""
    }
}

fun getDateYearDate(times: Long): String {
    val date = Date(times)
    val sdf = SimpleDateFormat("dd MMM yy", Locale.getDefault())
    val formattedDate = sdf.format(date)

    return formattedDate
}

fun ComponentActivity.setWHiteStatusBar() {
    window.statusBarColor = Color.White.toArgb()
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
}

fun getAmount(amount: Int, quantity: Int, newQty: Int): Int {
    var price = amount / quantity
    return price * newQty
}

fun showErrorMsg(error: String): String {
    val errorBody = error
    val errorMessage = if (!errorBody.isNullOrEmpty()) {
        try {
            val jsonObj = JSONObject(errorBody)
            jsonObj.getString("message")

        } catch (e: Exception) {
            "Something went wrong"
        }
    } else {
        "Unknown error"
    }
    return errorMessage
}

fun ComponentActivity.transparentStatusBar(activity: ComponentActivity) {
    WindowCompat.setDecorFitsSystemWindows(activity.window, false)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        activity.window.setDecorFitsSystemWindows(false)
        activity.window.statusBarColor = Color.Transparent.toArgb()
        activity.window.navigationBarColor = Color.Transparent.toArgb()
    } else {
        @Suppress("DEPRECATION")
        activity.window.decorView.systemUiVisibility =
            activity.window.decorView.systemUiVisibility or
                    android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        @Suppress("DEPRECATION")
        activity.window.statusBarColor = Color.Transparent.toArgb()
    }
}
