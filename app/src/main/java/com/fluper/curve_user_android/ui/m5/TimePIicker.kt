package com.fluper.curve_user_android.ui.m5

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.util.Log
import com.fluper.curve_user_android.R
import java.util.Calendar

fun showTimePickerDialog(
    context: Context,

    initialHour: Int = Calendar.getInstance().get(Calendar.HOUR_OF_DAY),
    initialMinute: Int = Calendar.getInstance().get(Calendar.MINUTE),
    onTimeSelected: (Long) -> Unit,
    themeResId: Int = R.style.CustomDatePicker) {
    val timePickerDialog = TimePickerDialog(
        context,
        themeResId,
        { _, hourOfDay, minute ->
            val selectedTime = String.format("%02d:%02d", hourOfDay, minute)
            var cal=Calendar.getInstance()
            cal.set(Calendar.HOUR_OF_DAY,hourOfDay)
            cal.set(Calendar.MINUTE,minute)
            cal.time.time
            onTimeSelected(cal.time.time)
        },
        initialHour,
        initialMinute,
        false
    )
    timePickerDialog.show()
}

/*
fun showDatePickerDialog(
    context: Context,
    initialYear: Int = Calendar.getInstance().get(Calendar.YEAR),
    initialMonth: Int = Calendar.getInstance().get(Calendar.MONTH),
    initialDay: Int = Calendar.getInstance().get(Calendar.DAY_OF_MONTH),
    onDateSelected: (String) -> Unit,
    themeResId: Int = R.style.CustomDatePicker
) {
    val datePickerDialog = DatePickerDialog(
        context,
        themeResId,
        { _, year, monthOfYear, dayOfMonth ->
            // Note: monthOfYear is 0-indexed, so add 1 to display it correctly.
            val selectedDate = String.format("%02d/%02d/%04d", dayOfMonth, monthOfYear + 1, year)
            onDateSelected(selectedDate)
        },
        initialYear,
        initialMonth,
        initialDay
    )
    datePickerDialog.show()
}
*/

fun showDatePickerDialog(
    context: Context,
    initialYear: Int = Calendar.getInstance().get(Calendar.YEAR),
    initialMonth: Int = Calendar.getInstance().get(Calendar.MONTH),
    initialDay: Int = Calendar.getInstance().get(Calendar.DAY_OF_MONTH),
    onDateSelected: (String) -> Unit,
    themeResId: Int = R.style.CustomDatePicker) {
    val datePickerDialog = DatePickerDialog(
        context,
        themeResId,
        { _, year, monthOfYear, dayOfMonth ->
            // Note: monthOfYear is 0-indexed, so add 1 to display it correctly.
            val selectedDate = String.format("%02d/%02d/%04d", dayOfMonth, monthOfYear + 1, year)
            val cal  = Calendar.getInstance()
            onDateSelected(selectedDate)
        },
        initialYear,
        initialMonth,
        initialDay)

    // Prevent selecting past dates
    val calendar = Calendar.getInstance()
    datePickerDialog.datePicker.minDate = calendar.timeInMillis

    datePickerDialog.show()
}

