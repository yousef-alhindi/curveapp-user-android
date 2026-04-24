package com.fluper.curve_user_android.ui.dialog

import android.content.pm.PackageManager
import android.os.Build
import androidx.annotation.RequiresApi
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.Duration
import java.time.Instant
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone


object CommonUtils {

    fun changeDateFormat(inputDate: String): String {
        val originalFormat: SimpleDateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH)
        val targetFormat: SimpleDateFormat = SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)
        val date: Date
        try {
            date = originalFormat.parse(inputDate)
            return targetFormat.format(date)
        } catch (e: ParseException) {
            e.printStackTrace()
            return ""
        }
    }

    fun convertTimestampToTime(timestamp: Long): String {
        val date = Date(timestamp)
        val formatter =
            SimpleDateFormat("h a", Locale.getDefault()) // Format: 12-hour time with AM/PM
        return formatter.format(date)
    }

    fun formatTimestampToHoursAndMinutes(timestamp: Long): String {
        val instant = Instant.ofEpochMilli(timestamp)
        val formatter =
            DateTimeFormatter.ofPattern("hh:mm a") // h: hour in 12-hour format, a: AM/PM marker
                .withZone(ZoneId.systemDefault()) // Use system's default time zone or specify one

        return formatter.format(instant)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun formatTimestampToDateString(timestamp: Long): String {
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.getDefault())
        val dateTime = Instant.ofEpochMilli(timestamp).atZone(ZoneId.systemDefault())
        return dateTime.format(formatter)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun formatTimestampToDateMMMString(timestamp: Long): String {
        val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.getDefault())
        val dateTime = Instant.ofEpochMilli(timestamp).atZone(ZoneId.systemDefault())
        return dateTime.format(formatter)
    }

    fun convertToISO(inputDate: String): String? {
        return try {
            // Input date format (assuming local time)
            val inputFormat = SimpleDateFormat("MM/dd/yyyy hh:mm a", Locale.getDefault())
            // Assuming the input time is in the device's default timezone
            inputFormat.timeZone = TimeZone.getDefault()

            // Parse the input date string
            val date: Date? = inputFormat.parse(inputDate)

            // Output ISO format in UTC
            val outputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
            outputFormat.timeZone = TimeZone.getTimeZone("UTC")

            // Format the date to ISO string
            date?.let { outputFormat.format(it) }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun convertTimestampToDate(timestamp: Long): String {
        val date = Date(timestamp)
        val dayFormat = SimpleDateFormat("d", Locale.getDefault())
        val day = dayFormat.format(date).toInt()
        val dayWithSuffix = "$day${getDayOfMonthSuffix(day)}"
        val dateFormat = SimpleDateFormat("MMM yyyy", Locale.getDefault())
        return "$dayWithSuffix ${dateFormat.format(date)}"
    }

    fun convertTimestampToDateTime(timestamp: Long): String {
        val date = Date(timestamp)
        val dayFormat = SimpleDateFormat("d", Locale.getDefault())
        val day = dayFormat.format(date).toInt()
        val dayWithSuffix = "$day${getDayOfMonthSuffix(day)}"
        val dateFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return "${dateFormat.format(date).uppercase()}"
    }

    fun convertISOTODate(timestamp: String): String {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC") // Parse in UTC

        val outputFormat = SimpleDateFormat("MMM yyyy | h a", Locale.getDefault())
        val date = inputFormat.parse(timestamp)
        return outputFormat.format(date!!)
    }

    fun getDayOfMonthSuffix(day: Int): String {
        return if (day in 11..13) {
            "th"
        } else {
            when (day % 10) {
                1 -> "st"
                2 -> "nd"
                3 -> "rd"
                else -> "th"
            }
        }
    }


    fun parseDateStringToTimestampLegacy(dateString: String): Long? {
        // Define the date format that matches the input string
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        return try {
            // Parse the date string into a Date object
            val date: Date = sdf.parse(dateString) ?: return null

            // Convert Date to epoch milliseconds
            date.time
        } catch (e: ParseException) {
            // Handle parsing exceptions
            e.printStackTrace()
            null
        }
    }


    fun isInputValid(input: String): Boolean {
        val regex = Regex("^\\d{0,3}(\\.\\d{0,2})?$")
        return input.matches(regex)
    }

    fun isPackageInstalled(packageName: String, packageManager: PackageManager): Boolean {
        try {
            packageManager.getPackageInfo(packageName, 0)
            return true
        } catch (e: PackageManager.NameNotFoundException) {
            return false
        }
    }


    //chat

    fun formatDate(timestamp: Long): String {
        val calendar = Calendar.getInstance()
        val currentDate = calendar.time

        val messageCalendar = Calendar.getInstance().apply { timeInMillis = timestamp }
        val messageDate = messageCalendar.time

        val dateFormat = SimpleDateFormat("MMM dd", Locale.getDefault())

        return when {
            isSameDay(messageDate, currentDate) -> "Today"
            isYesterday(messageDate) -> "Yesterday"
            else -> dateFormat.format(messageDate)
        }
    }

    //orders
    @RequiresApi(Build.VERSION_CODES.O)
    fun formatDateZone(isoDate: String): String {
        val zonedDateTime = ZonedDateTime.parse(isoDate)
        val formatter = DateTimeFormatter.ofPattern("d MMM yyyy")
        return zonedDateTime.format(formatter)
    }

    fun isSameDay(date1: Date, date2: Date): Boolean {
        val calendar1 = Calendar.getInstance().apply { time = date1 }
        val calendar2 = Calendar.getInstance().apply { time = date2 }
        return calendar1.get(Calendar.YEAR) == calendar2.get(Calendar.YEAR) && calendar1.get(
            Calendar.DAY_OF_YEAR) == calendar2.get(Calendar.DAY_OF_YEAR)
    }

    fun isYesterday(date: Date): Boolean {
        val yesterdayCalendar = Calendar.getInstance().apply { add(Calendar.DATE, -1) }
        return isSameDay(date, yesterdayCalendar.time)
    }


    fun getDayWithSuffix(day: Int): String {
        return when {
            day in 11..13 -> "${day}th"
            day % 10 == 1 -> "${day}st"
            day % 10 == 2 -> "${day}nd"
            day % 10 == 3 -> "${day}rd"
            else -> "${day}th"
        }
    }

    fun formatDateWords(inputDate: String): String {
        val inputFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val date: Date = inputFormat.parse(inputDate)

        // Extract day and month
        val calendar = Calendar.getInstance()
        calendar.time = date
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val monthFormat = SimpleDateFormat("MMMM", Locale.getDefault())
        val month = monthFormat.format(date)

        return "${getDayWithSuffix(day)} $month"
    }


    /*fun convertDateToLong(dateString: String): Long {
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val date = formatter.parse(dateString)
        return date?.time ?: 0L
    }*/

    fun convertDateToLong(dateString: String): Long {
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).apply {
            timeZone = TimeZone.getTimeZone("UTC")  // Force UTC to avoid shifting
        }
        val date = formatter.parse(dateString)
        return date?.time ?: 0L
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun convertTimeToLong(timeString: String): Long {
        val localTime = LocalTime.parse(timeString)
        return Duration.between(LocalTime.MIN, localTime).toMillis()
    }


    fun convertTimestampToDateNew(timestamp: Long): String {
        val date = Date(timestamp)
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())  // Create a SimpleDateFormat for HH:mm
        return sdf.format(date)
    }

    fun convertTimestampToCustomDateString(timestamp: Long): String {
        val formatter = SimpleDateFormat("dd MMM, yyyy", Locale.getDefault())
        val date = Date(timestamp)
        return formatter.format(date)
    }

    fun formatTimestamp(timestamp: Long): String {
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        val date = Date(timestamp)
        return sdf.format(date)
    }

    enum class ITEMTYPE(val type: String) {
        VEG("1"), NON_VEG("2"), BOTH("3")
    }

    enum class CARTTYPE(val type: String) {
        PLUS("1"), MINUS("2")
    }

    enum class ORDERTYPE(val type: Int) {
        SCHEDULED(1), TAKEAWAY(2)
    }

    enum class ORDERSTATUS(val type: Int) {
        PENDING(1), PREPARING(2), ONTHEWAY(3), DELIVERED(4), CANCEL(5)
    }

    enum class PAYMENTMETHOD(val type: Int) {
        APPLEPAY(1), VISA(2), WALLET(3)
    }

    enum class deliveryOption(val type: Int) {
        DELIVERY(1), TAKEAWAY(0)
    }

    enum class GOAL(val type:Int){
        GAIN_WEIGHT(1),
        LOSE_WEIGHT(2),
        MAINTAIN_WEIGHT(3)
    }

    enum class CATEGORY(val type:Int){
        BREAKFAST(1),
        LUNCH(2),
        DINNER(3)
    }

    enum class DURATION(val type:Int){
        WEEKLY(1),
        MONTHLY(2),
        BOTH(0)
    }
}