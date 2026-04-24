package com.fluper.curve_user_android.ui.m4

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.*

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ScheduleOrderScreen(activity: Activity,
                        navHostController: NavHostController,
                        viewModel: M1ViewModel) {

    var selectedDate by remember { mutableStateOf("") }
    var selectedHour by remember { mutableStateOf(0) }
    var selectedMinute by remember { mutableStateOf(0) }
    var isAM by remember { mutableStateOf(true) }

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        activity.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") activity.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    activity.window.statusBarColor = ContextCompat.getColor(activity, R.color.hhhh)

    androidx.compose.material3.Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(top = 40.dp)) {

        var enteredText by remember { mutableStateOf(viewModel.text.value) }
        Log.d("TAG", "ScheduleOrderScreen:Date ${viewModel.scheduleTime.value}")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)) {
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color(0xFFF7F7F7))) {
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {

                    Image(painter = painterResource(id = R.drawable.back),
                        contentDescription = "Back Button",
                        modifier = Modifier
                            .size(18.dp)
                            .clickable {
                                navHostController.popBackStack()
                            })

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        androidx.compose.material3.Text(
                            text = stringResource(R.string.schedule_order),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)) {
                Text(
                    text = stringResource(R.string.select_date),
                    color = Color(0xFF333333),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))

                CalendarView(onDateSelected = { date ->
                    selectedDate = date
                    enteredText = date
                    val inputFormatter = DateTimeFormatter.ofPattern("d/M/yyyy")
                    val outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
                    try {
                        val parsedDate = LocalDate.parse(enteredText, inputFormatter)
                        enteredText = parsedDate.format(outputFormatter)
                    } catch (e: DateTimeParseException) {
                    }
                })

                Text(
                    text = stringResource(R.string.select_time),
                    color = Color(0xFF333333),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                Spacer(modifier = Modifier.height(16.dp))

                TimePicker(selectedHour = selectedHour,
                    selectedMinute = selectedMinute,
                    isAM = isAM,
                    onHourChange = { hour -> selectedHour = hour },
                    onMinuteChange = { minute -> selectedMinute = minute },
                    onPeriodChange = { isAM = it })

                Spacer(modifier = Modifier.height(80.dp))
                androidx.compose.material3.Button(
                    onClick = {
                        var amPm = if (isAM) "AM" else "PM"
                        val formattedTime =
                            String.format("%02d:%02d %s", selectedHour, selectedMinute, amPm)
                        val currentDate = LocalDate.now()
                        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
                        val formattedDate = currentDate.format(formatter)
                        val currentTime = LocalTime.now()
                        val amPmValue = amPm
                        val hourIn24 =
                            if (amPmValue == "PM" && selectedHour != 12) selectedHour + 12 else if (amPmValue == "AM" && selectedHour == 12) 0 else selectedHour
                        val selectedTime = LocalTime.of(hourIn24, selectedMinute)

                        if(enteredText.equals("")){
                            enteredText = formattedDate
                        }

                        if (!enteredText.equals("") && !formattedTime.equals("")) {
                            if (enteredText == formattedDate) {
                                val oneHourLater = currentTime.plusHours(1)
                                if (selectedTime.isAfter(oneHourLater)) {
                                    val formattedTime = String.format(
                                        "%02d:%02d %s",
                                        selectedHour,
                                        selectedMinute,
                                        amPmValue)
                                    viewModel.text.value = enteredText
                                    viewModel.scheduleTime.value = formattedTime
                                    navHostController.popBackStack()
                                } else {
                                    showToastC(activity,
                                        activity.getString(R.string.selected_time_should_be_at_least_2_hours_later_than_the_current_time))
                                }
                            } else {
                                viewModel.text.value = enteredText
                                viewModel.scheduleTime.value = formattedTime
                                navHostController.popBackStack()
                            }
                        } else {
                            showToastC(activity,
                                activity.getString(R.string.please_select_date_and_time))
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = Color(0XFF33BD8C)),

                    contentPadding = PaddingValues(10.dp)) {
                    androidx.compose.material3.Text(
                        text = stringResource(R.string.schedule),
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 5.dp),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                }
            }
        }
    }
}

@Composable
fun CalendarView(onDateSelected: (String) -> Unit) {
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(400.dp), contentAlignment = Alignment.Center) {
        var selectedDate by remember { mutableStateOf("") }
        var currentMonth by remember {
            mutableStateOf(
                Calendar.getInstance().get(Calendar.MONTH))
        }
        var currentYear by remember {
            mutableStateOf(
                Calendar.getInstance().get(Calendar.YEAR))
        }

        CalendarView(currentMonth = currentMonth,
            currentYear = currentYear,
            onDateSelected = onDateSelected,
            /*   {
                   date -> selectedDate = date
               },*/
            onMonthChanged = { newMonth, newYear ->
                currentMonth = newMonth
                currentYear = newYear
            })
    }
}

/*@Composable
fun CalendarView(currentMonth: Int,
                 currentYear: Int,
                 onDateSelected: (String) -> Unit,
                 onMonthChanged: (Int, Int) -> Unit
) {
    val calendar = Calendar.getInstance().apply {
        firstDayOfWeek = Calendar.MONDAY
        set(Calendar.MONTH, currentMonth)
        set(Calendar.YEAR, currentYear)
        set(Calendar.DAY_OF_MONTH, 1)
    }
    val today = Calendar.getInstance()
    val monthFormat = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
    val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)

    // Adjust the first day of the month for Monday-start week
    val firstDayOfWeek = (calendar.get(Calendar.DAY_OF_WEEK) + 5) % 7
    val previousMonth = (currentMonth - 1).let { if (it < 0) 11 else it }
    val nextMonth = (currentMonth + 1).let { if (it > 11) 0 else it }
    val previousMonthCalendar = Calendar.getInstance().apply {
        set(Calendar.MONTH, previousMonth)
        set(Calendar.YEAR, currentYear.takeIf { currentMonth > 0 } ?: currentYear - 1)
        set(Calendar.DAY_OF_MONTH, 1)
    }
    val nextMonthCalendar = Calendar.getInstance().apply {
        set(Calendar.MONTH, nextMonth)
        set(Calendar.YEAR, currentYear.takeIf { currentMonth < 11 } ?: currentYear + 1)
        set(Calendar.DAY_OF_MONTH, 1)
    }

    val daysInPreviousMonth = previousMonthCalendar.getActualMaximum(Calendar.DAY_OF_MONTH)
    var selectedDate by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color(0xFFFFFFFF))
            .border(width = 1.dp, color = Color(0xFFF6F6F6))) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(color = Color(0xFFE2E2E2)),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = {
                if (currentMonth == 0) {
                    onMonthChanged(11, currentYear - 1)
                } else {
                    onMonthChanged(currentMonth - 1, currentYear)
                }
            }) {
                Image(
                    painter = painterResource(id = R.drawable.back),
                    modifier = Modifier.size(8.dp, 16.dp),
                    contentDescription = "Previous Month")
            }

            Text(
                text = monthFormat.format(calendar.time),
                fontSize = 14.sp,
                color = Color(0xFF051117),
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                modifier = Modifier.align(Alignment.CenterVertically))

            IconButton(onClick = {
                if (currentMonth == 11) {
                    onMonthChanged(0, currentYear + 1)
                } else {
                    onMonthChanged(currentMonth + 1, currentYear)
                }
            }) {
                Image(
                    painter = painterResource(id = R.drawable.skip_arrow),
                    modifier = Modifier.size(8.dp, 16.dp),
                    contentDescription = "Next Month",
                    colorFilter = ColorFilter.tint(color = Color(0xFF000000)))
            }
        }

        // Days of the Week Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(color = Color(0xFFF6F6F6)),
            horizontalArrangement = Arrangement.SpaceEvenly) {
            val daysOfWeek = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
            daysOfWeek.forEach { day ->
                Text(
                    text = day,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    fontSize = 12.sp,
                    modifier = Modifier
                        .weight(1f)
                        .padding(top = 14.dp),
                    textAlign = TextAlign.Center)
            }
        }
        Divider(color = Color(0xFFF6F6F6), thickness = 1.dp)

        // Grid for the Days in the Month
        LazyVerticalGrid(
            columns = GridCells.Fixed(7), modifier = Modifier.fillMaxWidth()) {
            // Show dates from the previous month
            val daysToShowFromPreviousMonth = firstDayOfWeek
            for (i in (daysInPreviousMonth - daysToShowFromPreviousMonth + 1)..daysInPreviousMonth) {
                val prevMonthYear = if (currentMonth == 0) currentYear - 1 else currentYear
                val formattedDate = "$i/${previousMonth + 1}/$prevMonthYear"

                item {
                    Box(modifier = Modifier
                        .size(40.dp)
                        .background(Color(0xFFF0F0F0))
                        .border(0.5.dp, Color(0xFFF6F6F6))
                        .clickable {
                            selectedDate = formattedDate
                            onDateSelected(formattedDate)
                        }, contentAlignment = Alignment.Center) {
                        Text(
                            text = i.toString(),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color(0xFF9D9D9D),
                            textAlign = TextAlign.Center)
                    }
                }
            }

            // Show current month days
            for (day in 1..daysInMonth) {
                val date = Calendar.getInstance().apply {
                    set(currentYear, currentMonth, day)
                }
                val isPastDate = date.before(today)
                val formattedDate = "$day/${currentMonth + 1}/$currentYear"
                val isSelected = selectedDate == formattedDate

                item {
                    Box(modifier = Modifier
                        .size(40.dp)
                        .background(
                            if (isSelected) Color.Black else if (isPastDate) Color(0xFFF0F0F0) else Color.White)
                        .border(0.5.dp, Color(0xFFF6F6F6))
                        .clickable(enabled = !isPastDate) {
                            selectedDate = formattedDate
                            onDateSelected(formattedDate)
                        }, contentAlignment = Alignment.Center) {
                        Text(
                            text = day.toString(),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = if (isSelected) Color.White else if (isPastDate) Color(
                                0xFF9D9D9D) else Color(0xFF051117),
                            textAlign = TextAlign.Center)
                    }
                }
            }

            // Show next month's dates
            val remainingCells = (7 - (daysInMonth + daysToShowFromPreviousMonth) % 7) % 7
            for (i in 1..remainingCells) {
                val nextMonthYear = if (currentMonth == 11) currentYear + 1 else currentYear
                val formattedDate = "$i/${nextMonth + 1}/$nextMonthYear"

                item {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFF0F0F0))
                            .border(0.5.dp, Color(0xFFF6F6F6))
                            .clickable(enabled = false) {},
                        contentAlignment = Alignment.Center) {
                        Text(
                            text = i.toString(),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color(0xFF9D9D9D),
                            textAlign = TextAlign.Center)
                    }
                }
            }
        }
    }
}*/

@Composable
fun CalendarView(
    currentMonth: Int,
    currentYear: Int,
    onDateSelected: (String) -> Unit,
    onMonthChanged: (Int, Int) -> Unit) {
    val calendar = Calendar.getInstance().apply {
        firstDayOfWeek = Calendar.MONDAY
        set(Calendar.MONTH, currentMonth)
        set(Calendar.YEAR, currentYear)
        set(Calendar.DAY_OF_MONTH, 1)
    }
    val today = Calendar.getInstance()
    val todayFormatted = "${today.get(Calendar.DAY_OF_MONTH)}/${today.get(Calendar.MONTH) + 1}/${today.get(Calendar.YEAR)}"
    val monthFormat = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
    val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)

    val firstDayOfWeek = (calendar.get(Calendar.DAY_OF_WEEK) + 5) % 7
    val previousMonth = (currentMonth - 1).let { if (it < 0) 11 else it }
    val nextMonth = (currentMonth + 1).let { if (it > 11) 0 else it }
    val previousMonthCalendar = Calendar.getInstance().apply {
        set(Calendar.MONTH, previousMonth)
        set(Calendar.YEAR, currentYear.takeIf { currentMonth > 0 } ?: currentYear - 1)
        set(Calendar.DAY_OF_MONTH, 1)
    }
    val daysInPreviousMonth = previousMonthCalendar.getActualMaximum(Calendar.DAY_OF_MONTH)

    var selectedDate by remember { mutableStateOf(todayFormatted) }

    Column(modifier = Modifier
        .fillMaxWidth()
        .background(color = Color(0xFFFFFFFF))
        .border(width = 1.dp, color = Color(0xFFF6F6F6))) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(color = Color(0xFFE2E2E2)),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = {
                if (currentMonth == 0) {
                    onMonthChanged(11, currentYear - 1)
                } else {
                    onMonthChanged(currentMonth - 1, currentYear)
                }
            }) {
                Image(
                    painter = painterResource(id = R.drawable.back),
                    modifier = Modifier.size(8.dp, 16.dp),
                    contentDescription = "Previous Month")
            }

            Text(
                text = monthFormat.format(calendar.time),
                fontSize = 14.sp,
                color = Color(0xFF051117),
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                modifier = Modifier.align(Alignment.CenterVertically)
            )

            IconButton(onClick = {
                if (currentMonth == 11) {
                    onMonthChanged(0, currentYear + 1)
                } else {
                    onMonthChanged(currentMonth + 1, currentYear)
                }
            }) {
                Image(
                    painter = painterResource(id = R.drawable.skip_arrow),
                    modifier = Modifier.size(8.dp, 16.dp),
                    contentDescription = "Next Month",
                    colorFilter = ColorFilter.tint(color = Color(0xFF000000))
                )
            }
        }

        // Days of the Week Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(color = Color(0xFFF6F6F6)),
            horizontalArrangement = Arrangement.SpaceEvenly) {
            val daysOfWeek = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
            daysOfWeek.forEach { day ->
                Text(text = day,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    fontSize = 12.sp,
                    modifier = Modifier
                        .weight(1f)
                        .padding(top = 14.dp),
                    textAlign = TextAlign.Center)
            }
        }
        Divider(color = Color(0xFFF6F6F6), thickness = 1.dp)

        LazyVerticalGrid(
            columns = GridCells.Fixed(7), modifier = Modifier.fillMaxWidth()) {
            val daysToShowFromPreviousMonth = firstDayOfWeek
            for (i in (daysInPreviousMonth - daysToShowFromPreviousMonth + 1)..daysInPreviousMonth) {
                val prevMonthYear = if (currentMonth == 0) currentYear - 1 else currentYear
                val formattedDate = "$i/${previousMonth + 1}/$prevMonthYear"

                item {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFF0F0F0))
                            .border(0.5.dp, Color(0xFFF6F6F6))
                            .clickable {
                                selectedDate = formattedDate
                                onDateSelected(formattedDate)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = i.toString(),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color(0xFF9D9D9D),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            for (day in 1..daysInMonth) {
                val date = Calendar.getInstance().apply {
                    set(currentYear, currentMonth, day)
                }
                val isPastDate = date.before(today)
                val formattedDate = "$day/${currentMonth + 1}/$currentYear"
                val isSelected = selectedDate == formattedDate

                item {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                if (isSelected) Color.Black else if (isPastDate) Color(0xFFF0F0F0) else Color.White
                            )
                            .border(0.5.dp, Color(0xFFF6F6F6))
                            .clickable(enabled = !isPastDate) {
                                selectedDate = formattedDate
                                onDateSelected(formattedDate)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = day.toString(),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = if (isSelected) Color.White else if (isPastDate) Color(0xFF9D9D9D) else Color(0xFF051117),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            val remainingCells = (7 - (daysInMonth + daysToShowFromPreviousMonth) % 7) % 7
            for (i in 1..remainingCells) {
                val nextMonthYear = if (currentMonth == 11) currentYear + 1 else currentYear
                val formattedDate = "$i/${nextMonth + 1}/$nextMonthYear"

                item {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFF0F0F0))
                            .border(0.5.dp, Color(0xFFF6F6F6))
                            .clickable(enabled = false) {},
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = i.toString(),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color(0xFF9D9D9D),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TimePicker(selectedHour: Int,
               selectedMinute: Int,
               isAM: Boolean,
               onHourChange: (Int) -> Unit,
               onMinuteChange: (Int) -> Unit,
               onPeriodChange: (Boolean) -> Unit) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()) {
        // Hour picker
        NumberPickerWithLabel(
            value = selectedHour, range = 1..12, onValueChange = onHourChange, label = "h")

        Spacer(modifier = Modifier.width(4.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = ".",
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                modifier = Modifier
                    .size(8.dp)
                    .background(shape = CircleShape, color = Color(0xFF333333)))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = ".",
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                modifier = Modifier
                    .size(8.dp)
                    .background(shape = CircleShape, color = Color(0xFF333333)))
        }
        Spacer(modifier = Modifier.width(4.dp))
        // Minute picker
        NumberPickerWithLabel(
            value = selectedMinute, range = 0..59, onValueChange = onMinuteChange, label = "m")

        Spacer(modifier = Modifier.width(16.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround,
            modifier = Modifier
                .width(64.dp)
                .height(100.dp)
                .background(color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))) {

            Spacer(modifier = Modifier.height(4.dp))

            Image(painter = painterResource(id = R.drawable.time_arrow_up),
                contentDescription = null,
                modifier = Modifier
                    .size(16.dp)
                    .clickable {
                        onPeriodChange(true)
                    })

            Text(text = if (isAM) "AM" else "PM",
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_medium)))

            Image(painter = painterResource(id = R.drawable.time_arrow_up),
                contentDescription = null,
                modifier = Modifier
                    .size(16.dp)
                    .clickable {
                        onPeriodChange(false)
                    })
            Spacer(modifier = Modifier.height(4.dp))

        }
    }
}

@Composable
fun NumberPickerWithLabel(value: Int, range: IntRange, onValueChange: (Int) -> Unit, label: String) {
    Column(verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(100.dp)
            .height(100.dp)
            .background(color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))) {

        Spacer(modifier = Modifier.height(4.dp))
        Image(painter = painterResource(id = R.drawable.time_arrow_up),
            contentDescription = null,
            modifier = Modifier
                .size(16.dp)
                .clickable {
                    if (value < range.last) onValueChange(value + 1)
                })

        Row(
            verticalAlignment = Alignment.Bottom,) {
            Text(text = String.format("%02d", value),
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = label,
                fontSize = 16.sp,
                color = Color(0xFFE2E2E2),
                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                modifier = Modifier.padding(bottom = 6.dp))
        }

        Image(painter = painterResource(id = R.drawable.time_arrow_down),
            contentDescription = null,
            modifier = Modifier
                .size(16.dp)
                .clickable {
                    if (value > range.first) onValueChange(value - 1)
                })
        Spacer(modifier = Modifier.height(4.dp))

    }
}
