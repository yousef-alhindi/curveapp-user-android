package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.PlayPauseRequest
import com.fluper.curve_user_android.response.GetCalenderViewResponse
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import java.sql.Timestamp
import java.text.SimpleDateFormat
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Date
import java.util.Locale

private var hit=false
@Composable
fun PackageEditCalender(navController:NavHostController,foodPackageViewModel: FoodPackageViewModel){
    val context = LocalContext.current
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        (context as Activity).window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    (context as Activity).window.statusBarColor =
        ContextCompat.getColor(context as Activity, R.color.hhhh)
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    var selectedDate by remember { mutableStateOf("") }

    val calenderViewData by foodPackageViewModel.calenderViewResponse.observeAsState()

    val playpauseResponse by foodPackageViewModel.playpauseResponse.observeAsState()

    if(playpauseResponse?.status==true){
        playpauseResponse?.status=false
        foodPackageViewModel.getCalenderView(foodPackageViewModel.packageOrderID.value,
            foodPackageViewModel.restId.value, SharedPreference.get(context).accessToken)
    }

    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context)
        foodPackageViewModel.getCalenderView(foodPackageViewModel.packageOrderID.value, foodPackageViewModel.restId.value,
            SharedPreference.get(context).accessToken)

    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {
        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color.White)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp, bottom = 5.dp),
                verticalAlignment = Alignment.CenterVertically) {

                Image(painter = painterResource(id = R.drawable.back),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(24.dp)
                        .clickable {
                            navController.popBackStack()
                        })
                Spacer(modifier = Modifier.weight(0.6f))
                Text(
                    text = stringResource(R.string.calendar),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    "",
                    fontSize = 10.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
            }

            Spacer(modifier = Modifier.height(8.dp))
            Card(modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 8.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, start = 8.dp, end = 8.dp, bottom = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {

                    Box(modifier = Modifier.size(60.dp),
                        contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(
                            progress = {
                                1f
                            },
                            color = Color(0xFF33BD8C),
                            strokeWidth = 4.dp,
                            modifier = Modifier.size(60.dp)
                        )
                        Text(
                            text = "${calenderViewData?.data?.daysLeft?:"0"}\ndays",
                            color = Color.Black,
                            fontSize = 10.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            textAlign = TextAlign.Center
                        )
                    }

                    Column {
                        Text(text = stringResource(R.string.subscription_ends_on),
                            color = Color.Gray,
                            fontSize = 11.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            modifier = Modifier.padding(start = 10.dp, end = 2.dp))

                        if(calenderViewData?.data?.endDate!=null) {
                            Text(
                                text = "${CommonUtils.convertTimestampToDate(calenderViewData?.data?.endDate?:1735065000000)}",
                                color = Color(0xFF4CAF50),
                                fontSize = 11.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                modifier = Modifier.padding(start = 10.dp))
                        }
                    }

                    Button(onClick = {
                        CustomLoader.showLoader(context)
                        foodPackageViewModel.playpause(SharedPreference.get(context).accessToken,
                            PlayPauseRequest(calenderViewData?.data?.dates?: arrayListOf(),foodPackageViewModel.packageOrderID.value,foodPackageViewModel.restId.value))
                    },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF33BD8C)),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 5.dp)) {

                        Image(painter = painterResource(id = R.drawable.pause), contentDescription =null, modifier = Modifier.size(10.dp))
                        Text(text = "Pause/Resume", color = Color.White, fontSize = 10.sp, fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                    }
                }
            }

            CalendarView(calenderViewData,onDateSelected = { date ->
                selectedDate = date
                val inputFormatter = DateTimeFormatter.ofPattern("d/M/yyyy")
                val outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
                Log.d("TAG", "ScheduleOrderScreen: ")
            })

        }
    }
}

@Composable
fun CalendarView(
    calenderResponse:GetCalenderViewResponse?,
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
    val todayFormatted = "${today.get(Calendar.DAY_OF_MONTH)}/${today.get(Calendar.MONTH) + 1}/${today.get(
        Calendar.YEAR)}"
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

//    var selectedDate by remember { mutableStateOf(todayFormatted) }


    Log.d("TAG", "CalendarView:Response ${calenderResponse?.data?.dates} ")

    Column(modifier = Modifier
        .fillMaxWidth()
        .background(color = Color(0xFFFFFFFF), shape = RoundedCornerShape(8.dp))) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(
                color = Color(0xFFE2E2E2),
                shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
            ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            androidx.compose.material.IconButton(onClick = {
                if (currentMonth == 0) {
                    onMonthChanged(11, currentYear - 1)
                } else {
                    onMonthChanged(currentMonth - 1, currentYear)
                }
            }) {
                Image(painter = painterResource(id = R.drawable.back), modifier = Modifier.size(8.dp, 16.dp),
                    contentDescription = "Previous Month")
            }

            androidx.compose.material.Text(
                text = monthFormat.format(calendar.time),
                fontSize = 14.sp,
                color = Color(0xFF051117),
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                modifier = Modifier.align(Alignment.CenterVertically))

            androidx.compose.material.IconButton(onClick = {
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
                .height(40.dp)
                .background(color = Color(0xFFF6F6F6)),
            horizontalArrangement = Arrangement.SpaceEvenly) {
            val daysOfWeek = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
            daysOfWeek.forEach { day ->
                androidx.compose.material.Text(
                    text = day,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    fontSize = 12.sp,
                    modifier = Modifier
                        .weight(1f)
                        .padding(top = 14.dp),
                    textAlign = TextAlign.Center)
            }
        }

        androidx.compose.material.Divider(color = Color(0xFFF6F6F6), thickness = 1.dp)
        // var selectedDates by remember { mutableStateOf(setOf<String>()) }

        var selectedDates = calenderResponse?.data?.dates?.map { dateObj ->
            val calendar = Calendar.getInstance().apply {
                timeInMillis = dateObj.date
            }
            "${calendar.get(Calendar.DAY_OF_MONTH)}/${calendar.get(Calendar.MONTH) + 1}/${calendar.get(Calendar.YEAR)}"
        }?.toSet() ?: emptySet()

        LazyVerticalGrid(
            columns = GridCells.Fixed(7), modifier = Modifier.fillMaxWidth()
        ) {
            val daysToShowFromPreviousMonth = firstDayOfWeek
            for (i in (daysInPreviousMonth - daysToShowFromPreviousMonth + 1)..daysInPreviousMonth) {
                val prevMonthYear = if (currentMonth == 0) currentYear - 1 else currentYear
                val formattedDate = "$i/${previousMonth + 1}/$prevMonthYear"

                item {
                    Box(modifier = Modifier
                        .size(50.dp)
                        .background(Color.White)
                        .border(0.5.dp, Color(0xFFF6F6F6)),
                        contentAlignment = Alignment.Center) {
                        val isSelected = selectedDates.contains(formattedDate)

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Image(painter = painterResource(id = if(isSelected) R.drawable.checked_green else R.drawable.uncheck_green), contentDescription =null,
                                modifier = Modifier
                                    .size(18.dp)
                                    .clickable() {

                                    })

                            androidx.compose.material.Text(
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

            for (day in 1..daysInMonth) {
                val date = Calendar.getInstance().apply {
                    set(currentYear, currentMonth, day)
                }
                val isPastDate = date.before(today)
                val formattedDate = "$day/${currentMonth + 1}/$currentYear"


                item {
                    var isSelected = selectedDates.contains(formattedDate)
                    var selectedDate by remember { mutableStateOf(if (selectedDates.find { it==formattedDate && checkStatus(formattedDate,calenderResponse?.data!!)==1 }.toString()!="null") true else false ) }
                    Log.e("dfghjkl","$selectedDate----${selectedDates.find { it==formattedDate }}")
                    Box(modifier = Modifier
                        .size(50.dp)
                        .background(
                            if (isSelected) Color.White
                            else if (isPastDate) Color.White
                            else Color.White
                        )
                        .border(0.5.dp, Color(0xFFF6F6F6)),
                        contentAlignment = Alignment.Center
                    ) {

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Image(painter = painterResource(
                                id =if (selectedDates.filter { it==formattedDate && checkStatus(formattedDate,calenderResponse?.data!!)==1  }.isNullOrEmpty()) R.drawable.uncheck_green else R.drawable.checked_green ),
                                contentDescription =null,
                                modifier = Modifier
                                    .size(18.dp)
                                    .clickable(
                                        enabled = !isPastDate && isCurrentDateBetweenTimestamps(
                                            formattedDate,
                                            calenderResponse?.data?.startDate
                                                ?: System.currentTimeMillis(),
                                            calenderResponse?.data?.endDate
                                                ?: System.currentTimeMillis()
                                        )
                                    ) {
                                        selectedDates = if (selectedDate) {
                                            setDateData(formattedDate, calenderResponse?.data!!, 0)
                                            selectedDate = false
                                            selectedDates - formattedDate


                                        } else {
                                            setDateData(formattedDate, calenderResponse?.data!!, 1)
                                            selectedDate = true
                                            selectedDates + formattedDate
                                        }
                                        onDateSelected(
                                            selectedDates
                                                .toList()
                                                .toString()
                                        )
                                    })


                            androidx.compose.material.Text(
                                text = day.toString(),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = if (isSelected) Color(0xFF051117) else if (isPastDate) Color(
                                    0xFF9D9D9D
                                ) else Color(0xFF051117),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            val remainingCells = (7 - (daysInMonth + daysToShowFromPreviousMonth) % 7) % 7
            for (i in 1..remainingCells) {

                val nextMonthYear = if (currentMonth == 11) currentYear + 1 else currentYear
                val formattedDate = "$i/${nextMonth + 1}/$nextMonthYear"


                item {
                    var selectedDate by remember { mutableStateOf(if (selectedDates.find { it==formattedDate&& checkStatus(formattedDate,calenderResponse?.data!!)==1  }.toString()!="null") true else false ) }
                    Box(modifier = Modifier
                        .size(50.dp)
                        .background(Color.White)
                        .border(0.5.dp, Color(0xFFF6F6F6))
                        .clickable(enabled = false) {},
                        contentAlignment = Alignment.Center) {

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Image(painter = painterResource(id =if (selectedDates.filter { it==formattedDate&& checkStatus(formattedDate,calenderResponse?.data!!)==1  }.isNullOrEmpty()) R.drawable.uncheck_green else R.drawable.checked_green ),
                                contentDescription =null,
                                modifier = Modifier
                                    .size(18.dp)
                                    .clickable(
                                        enabled = isCurrentDateBetweenTimestamps(
                                            formattedDate,
                                            calenderResponse?.data?.startDate
                                                ?: System.currentTimeMillis(),
                                            calenderResponse?.data?.endDate
                                                ?: System.currentTimeMillis()
                                        )
                                    ) {
                                        selectedDates = if (selectedDate) {
                                            selectedDate = false
                                            selectedDates - formattedDate
                                        } else {
                                            selectedDate = true
                                            selectedDates + formattedDate
                                        }
                                        onDateSelected(
                                            selectedDates
                                                .toList()
                                                .toString()
                                        )
                                    })

                            androidx.compose.material.Text(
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
    }
}

@Composable
fun CalendarView(calenderViewDat:GetCalenderViewResponse?,onDateSelected: (String) -> Unit) {
    Box(modifier = Modifier
        .padding(start = 16.dp, end = 16.dp)
        .fillMaxWidth()
        .height(500.dp)
        .padding(top = 16.dp)) {

        var currentMonth by remember {
            mutableStateOf(
                Calendar.getInstance().get(Calendar.MONTH))
        }
        var currentYear by remember {
            mutableStateOf(
                Calendar.getInstance().get(Calendar.YEAR))
        }

        CalendarView(calenderViewDat,currentMonth = currentMonth,
            currentYear = currentYear,
            onDateSelected = onDateSelected,/*   {
                   date -> selectedDate = date
               },*/
            onMonthChanged = { newMonth, newYear ->
                currentMonth = newMonth
                currentYear = newYear
            })
    }
}

fun isCurrentDateBetweenTimestamps(dateString: String, startTimestamp: Long, endTimestamp: Long): Boolean {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val parsedDate: Date = dateFormat.parse(dateString) ?: return false

    // Step 2: Get the current date (ignore time component)
    val currentTimestamp = System.currentTimeMillis()


    val currentDate = Calendar.getInstance().time
    val currentDateFormatted = dateFormat.format(currentDate)

    // Check if parsed date matches today's date
    if (parsedDate.time in startTimestamp..endTimestamp) {
        if (dateFormat.format(parsedDate) == currentDateFormatted) {
            return false
        } else {
            return true
        }
    }
    else{
        return false
    }
}

fun setDateData(date: String,data:GetCalenderViewResponse.Data,status:Int) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val parsedDate: Date = dateFormat.parse(date)
    if (data.dates.map { it.date }.contains(parsedDate.time)){
        data.dates.find { it.date==parsedDate.time }?.status=status
    }
}
fun checkStatus(date: String,data:GetCalenderViewResponse.Data):Int {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val parsedDate: Date = dateFormat.parse(date)
    if (data.dates.map { it.date }.contains(parsedDate.time)){
        return data.dates.find { it.date==parsedDate.time }?.status?:0
    }
    else{
        return 0
    }
}
