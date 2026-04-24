package com.fluper.curve_user_android.ui.m6

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.SelectedSubstituteRequest
import com.fluper.curve_user_android.response.GetCalenderViewResponse
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.kizitonwose.calendar.compose.WeekCalendar
import com.kizitonwose.calendar.compose.weekcalendar.WeekCalendarState
import com.kizitonwose.calendar.compose.weekcalendar.rememberWeekCalendarState
import com.kizitonwose.calendar.core.Week
import com.kizitonwose.calendar.core.WeekDay
import com.kizitonwose.calendar.core.WeekDayPosition
import com.kizitonwose.calendar.core.atStartOfMonth
import com.kizitonwose.calendar.core.yearMonth
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PackageDetailsViewOrder(navController: NavHostController, foodViewModel: FoodPackageViewModel,
                            viewModel: M1ViewModel) {

    val context = LocalContext.current
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        (context as Activity).window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    (context as Activity).window.statusBarColor = ContextCompat.getColor(context as Activity, R.color.hhhh)
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    Log.d("TAG", "PackageDetailsViewOrder: cal")
    val getPackageOrderResponse by foodViewModel.getPackageOrderDetailsResponse.observeAsState()
    val getMenuResponse by foodViewModel.packageMenuResponse.observeAsState()
    val selectSubstitute by foodViewModel.selectSubstituteResponse.observeAsState()
    val shuffleMenuResponse by foodViewModel.shuffleMenu.observeAsState()
    var selectedIndex by remember { mutableStateOf(0) }
    val scope = rememberCoroutineScope()

    var isActive by remember { mutableStateOf(true) }

    var showCustomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true)

    if (shuffleMenuResponse?.status == true) {
        shuffleMenuResponse?.status = false
        //   CustomLoader.showLoader(context)
        foodViewModel.packageMenu(SharedPreference.get(context).accessToken, foodViewModel.packageOrderID.value,
            foodViewModel.restId.value)
    }

    if (selectSubstitute?.status == true) {
        selectSubstitute?.status = false
        CustomLoader.showLoader(context)
        foodViewModel.packageMenu(SharedPreference.get(context).accessToken, foodViewModel.packageOrderID.value, foodViewModel.restId.value)

        scope.launch {
            if (sheetState.isVisible) {
                sheetState.hide()
                showCustomSheet = false
            } else {
                showCustomSheet = true
                sheetState.show()
            }
        }
    }

    BackHandler {
        (context as BottomNavigationActivity).showBottom()
         navController.popBackStack()
    }

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        foodViewModel.getPackageOrderDetails(SharedPreference.get(context).accessToken, foodViewModel.packageOrderID.value, foodViewModel.restId.value)
        foodViewModel.packageMenu(SharedPreference.get(context).accessToken, foodViewModel.packageOrderID.value, foodViewModel.restId.value)
    }

    if (showCustomSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                showCustomSheet = false
                scope.launch { sheetState.hide() }
            },
            dragHandle = {},
            sheetState = sheetState,
        ) {
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
                .background(
                    Color.White, shape = RoundedCornerShape(
                        topStart = 19.dp, topEnd = 19.dp
                    )
                )) {

                var selectedIndexinside by remember { mutableStateOf(-1) }
                Column(modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color.White)) {
                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color(0XFFF7F7F7),
                            shape = RoundedCornerShape(topEnd = 19.dp, topStart = 19.dp)
                        )) {
                        Box(modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                            .background(color = Color(0XFFF7F7F7))) {
                            Image(painter = painterResource(id = R.drawable.back),
                                contentDescription = "",
                                modifier = Modifier
                                    .align(Alignment.CenterStart)
                                    .clickable {
                                        scope.launch {
                                            if (sheetState.isVisible) {
                                                sheetState.hide()
                                                showCustomSheet = false
                                            } else {
                                                showCustomSheet = true
                                                sheetState.show()
                                            }
                                        }
                                    })
                            Text(text = stringResource(R.string.substitute),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0XFF333333),
                                modifier = Modifier.align(Alignment.Center))
                        }
                    }


                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(getMenuResponse?.data?.packageDetails?.categories?.get(0)?.substituteItems?.size ?: 0) { index ->
                            val menuData = getMenuResponse?.data?.packageDetails?.categories?.get(0)?.substituteItems?.get(index)
                            Row(modifier = Modifier
                                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 16.dp)
                                .fillMaxWidth()
                                .height(50.dp)
                                .background(
                                    color = Color(0xFFF6F6F6), shape = RoundedCornerShape(8.dp)
                                ),
                                verticalAlignment = Alignment.CenterVertically) {

                                AsyncImage(model = if (getPackageOrderResponse?.data?.restAddress?.resLogo.isNullOrEmpty()) R.drawable.image_restaurant else getPackageOrderResponse?.data?.restAddress?.resLogo,
                                    placeholder = painterResource(id = R.drawable.image_restaurant),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(34.dp)
                                        .padding(start = 8.dp, top = 8.dp, bottom = 8.dp),
                                    contentScale = ContentScale.Crop)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = menuData?.itemName ?: "",
                                    modifier = Modifier.padding(top = 4.dp),
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                                Spacer(modifier = Modifier.weight(1f))
                                Image(painter = painterResource(
                                    id = if (selectedIndexinside == index) R.drawable.radio_btn_active
                                    else R.drawable.radio_btn_inactive),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .padding(end = 8.dp)
                                        .clickable {
                                            foodViewModel.substituteId.value =
                                                menuData?._id.toString()
                                            selectedIndexinside = index
                                        })
                            }
                        }
                    }

                    // Fixed Button at the Bottom
                    Button(
                        onClick = {
                            val model = SelectedSubstituteRequest(
                                foodViewModel.categoryId.value,
                                foodViewModel.mainItemId.value,
                                foodViewModel.packageOrderID.value,
                                foodViewModel.restId.value,
                                foodViewModel?.substituteId?.value ?: "")
                            foodViewModel.selectSubstitute(
                                SharedPreference.get(context).accessToken,
                                model)
                        },
                        shape = CircleShape,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0XFF33BD8C))) {
                        Text(text = stringResource(R.string.save),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 14.sp,
                            color = Color.White,
                            modifier = Modifier.padding(start = 5.dp, top = 10.dp, bottom = 10.dp))
                    }
                }

            }
        }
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
                    .padding(start = 16.dp, end = 16.dp, top = 30.dp, bottom = 5.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {

                Image(painter = painterResource(id = R.drawable.back),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 16.dp)
                        .size(16.dp)
                        .clickable {
                            (context as BottomNavigationActivity).showBottom()
                            navController.popBackStack()
                        })
                Text(
                    text = stringResource(R.string.detail),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {

                            if (foodViewModel?.isMigrate?.value == true) {

                            } else {
                                if (foodViewModel.pastActive.value.equals("past")) {

                                } else if (isActive == true) {
                                } else {
                                    navController.navigate("migrate_package")
                                }
                            }
                        }
                        .clip(shape = RoundedCornerShape(20.dp))
                        .background(color = Color(0XFFE8F8F2))
                        .padding(horizontal = 11.dp, vertical = 5.dp),
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.migrate),
                        modifier = Modifier.size(10.dp),
                        contentDescription = "Back",
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        stringResource(R.string.migrate),
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 20.dp)
                    .background(Color.White)) {

                item {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)) {

                            isActive = getPackageOrderResponse?.data?.suspended?:false
                            Image(
                                painter = painterResource(R.drawable.image_restaurant),
                                contentDescription = "Restaurant Image",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(300.dp),
                                contentScale = ContentScale.Crop)

                            AsyncImage(
                                model = if (getPackageOrderResponse?.data?.restAddress?.resLogo.isNullOrEmpty()) R.drawable.image_restaurant else getPackageOrderResponse?.data?.restAddress?.resLogo,
                                placeholder = painterResource(id = R.drawable.image_restaurant),
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(300.dp),
                                contentScale = ContentScale.Crop)

                            Image(painter = painterResource(id = R.drawable.calendar_ic),
                                contentDescription = "",
                                modifier = Modifier
                                    .clickable {
                                        if (foodViewModel?.isMigrate?.value == true) {

                                        } else {
                                            if (foodViewModel.pastActive.value.equals("past")) {
                                            } else if (isActive == true) {
                                            } else {
                                                navController.navigate("package_edit_calendar")
                                            }
                                        }
                                    }
                                    .size(60.dp)
                                    .align(Alignment.TopEnd)
                                    .padding(top = 20.dp, end = 20.dp)
                                    .clip(shape = RoundedCornerShape(30.dp))
//                                    .background(color = Color.LightGray)
                                    .padding(6.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 20.dp)) {
                                // Column for restaurant name and address
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = getPackageOrderResponse?.data?.restName ?: "",
                                        fontSize = 14.sp,
                                        color = Color.White,
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)))

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Image(
                                            painter = painterResource(id = R.drawable.location_search_pin),
                                            contentDescription = "Location Pin",
                                            modifier = Modifier.size(14.dp))

                                        Spacer(modifier = Modifier.width(4.dp))

                                        Text(
                                            text = "${getPackageOrderResponse?.data?.restAddress?.address ?: ""} | 2kms",
                                            color = Color.White,
                                            fontSize = 10.sp,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                                    }
                                }

                                // Spacer to add some padding between text and rating
                                Spacer(modifier = Modifier.width(8.dp))

                                // Rating section
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        modifier = Modifier.size(12.dp),
                                        painter = painterResource(id = R.drawable.rating_star_grey),
                                        colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(
                                            Color.White),
                                        contentDescription = "Rating Star")

                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text(
                                        text = "4.0",
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))

                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text(
                                        text = "|  10k+ Ratings",
                                        color = Color.White,
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                }
                            }

                        }


                        MyWeekCalendar(foodViewModel, context)
                        Spacer(modifier = Modifier.height(16.dp))

                        Column(
                            modifier = Modifier.padding(
                                start = 20.dp, end = 10.dp, top = 15.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "${getPackageOrderResponse?.data?.totalCalories.toString()}",
                                    fontSize = 20.sp,
                                    modifier = Modifier.weight(1f),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)))

                                Canvas(modifier = Modifier
                                    .weight(6f)
                                    .fillMaxWidth()
                                    .height(8.dp)) {
                                    val width = size.width
                                    val height = size.height

                                    // Define progress segments in percentages
                                    val redWidth = 0.4f * width
                                    val blueWidth = 0.3f * width
                                    val greenWidth = 0.3f * width

                                    val progressWidth = 0.99f * width
                                    if (progressWidth > 0) {
                                        drawRect(
                                            color = Color(0xFFDF8368),
                                            size = androidx.compose.ui.geometry.Size(
                                                width = minOf(progressWidth, redWidth),
                                                height = height))
                                    }
                                    if (progressWidth > redWidth) {
                                        drawRect(
                                            color = Color(0xFFE8A626),
                                            topLeft = androidx.compose.ui.geometry.Offset(
                                                x = redWidth, y = 0f),
                                            size = androidx.compose.ui.geometry.Size(
                                                width = minOf(progressWidth - redWidth, blueWidth),
                                                height = height))
                                    }
                                    if (progressWidth > redWidth + blueWidth) {
                                        drawRect(
                                            color = Color(0xFF7FA188),
                                            topLeft = androidx.compose.ui.geometry.Offset(
                                                x = redWidth + blueWidth, y = 0f),
                                            size = androidx.compose.ui.geometry.Size(
                                                width = minOf(
                                                    progressWidth - redWidth - blueWidth,
                                                    greenWidth), height = height))
                                    }
                                }
                            }
                            Text(
                                " Kcal",
                                fontSize = 12.sp,
                                color = Color(0XFF9D9D9D),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)))

                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }

                items(3) { index ->
                    var color: Color? = null
                    var name = ""
                    var heading = ""
                    var percentage = ""
                    if (index == 0) {
                        color = Color(0xFFDF8368)
                        name = getPackageOrderResponse?.data?.totalProtein.toString() ?: ""
                        percentage =
                            getPackageOrderResponse?.data?.proteinPercentage.toString() ?: ""
                        heading = "Protein"
                    } else if (index == 1) {
                        name = getPackageOrderResponse?.data?.totalcarbs.toString() ?: ""
                        percentage = getPackageOrderResponse?.data?.carbsPercentage.toString() ?: ""
                        color = Color(0xFFE8A626)
                        heading = "Carbs"
                    } else {
                        name = getPackageOrderResponse?.data?.totalfat.toString() ?: ""
                        percentage = getPackageOrderResponse?.data?.fatPercentage.toString() ?: ""
                        heading = "Fats"
                        color = Color(0xFF7FA188)
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp)
                            .background(
                                color = Color(0xFFFAFAFA), shape = RoundedCornerShape(8.dp)
                            )) {

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp, horizontal = 15.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier
                                    .clip(shape = RoundedCornerShape(50.dp))
                                    .size(10.dp)
                                    .background(color = color))
                            Text(
                                heading,
                                fontSize = 10.sp,
                                color = Color(0XFF333333),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                modifier = Modifier.padding(start = 5.dp))
                            Text(
                                "(${name}g)",
                                fontSize = 10.sp,
                                color = Color(0XFF9D9D9D),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                modifier = Modifier.padding(start = 5.dp))
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                "-",
                                fontSize = 10.sp,
                                color = Color(0XFF9D9D9D),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                modifier = Modifier.padding(start = 5.dp))
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                "${percentage}%",
                                fontSize = 10.sp,
                                color = Color(0XFF333333),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            )
                        }
                    }
                }

                item {
                    Text(
                        stringResource(R.string.full_menu),
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 14.sp,
                        color = Color(0XFF333333),
                        modifier = Modifier.padding(start = 16.dp, top = 16.dp),
                    )
                }

                val categories = listOf(getMenuResponse?.data?.packageDetails?.categories?.size)
                val itemsPerCategory = mapOf(
                    "Breakfast Items" to listOf("Pancakes", "Omelette", "Toast"),
                    "Lunch Items" to listOf("Burger", "Pizza", "Pasta"))


                getMenuResponse?.data?.packageDetails?.categories?.forEachIndexed { categoryIndex, category ->
                    if(category.totalItems!=null){
                        val itemsList = category.totalItems
                        item {
                            Text(
                                text = category.category ?: "",
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                fontSize = 16.sp,
                                color = Color(0XFF333333),
                                modifier = Modifier
                                    .padding(top = 25.dp)
                                    .fillMaxWidth()
                                    .background(Color(0xFFF8F8F8))
                                    .padding(horizontal = 16.dp, vertical = 10.dp))
                        }

                        itemsIndexed(itemsList)
                        { itemIndex, it ->
                            Card(
                                shape = RoundedCornerShape(8.dp),
                                elevation = CardDefaults.cardElevation(4.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 8.dp)) {
                                Column(
                                    modifier = Modifier
                                        .background(Color.White)
                                        .padding(horizontal = 16.dp, vertical = 16.dp)) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween) {
                                        Column(
                                            verticalArrangement = Arrangement.spacedBy(8.dp),
                                            modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = it.itemName ?: "",
                                                color = Color(0xFF000000),
                                                fontSize = 12.sp,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                modifier = Modifier.padding(start = 0.dp))

                                            val moreStartIndex = it.description.indexOf("More")
                                            val moreLength = "More".length

                                            Text(
                                                text = it.description ?: "",/* {
                                                append("Lorem ipsum dolor sit amet, consectetur adip.. More")
                                                if (moreStartIndex != -1)
                                                {
                                                    addStyle(
                                                        style = SpanStyle(color = Color(0xFF333333)),
                                                        start = moreStartIndex,
                                                        end = moreStartIndex + moreLength
                                                    )
                                                }
                                                addStyle(
                                                    style = SpanStyle(color = Color(0xFF9D9D9D)),
                                                    start = 0,
                                                    end = moreStartIndex.takeIf { it != -1 } ?:"Lorem ipsum dolor sit amet, consectetur adip.. More".length
                                                )
                                            },*/
                                                fontSize = 10.sp,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                                modifier = Modifier,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis)
                                        }

                                        AsyncImage(
                                            model = if (it.image.isNullOrEmpty()) R.drawable.image_restaurant else it.image,
                                            contentDescription = null,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .width(60.dp)
                                                .height(62.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(color = Color(0xFFD5D0D0)))
                                    }

                                    Spacer(modifier = Modifier.height(6.dp))
                                    androidx.compose.material.Divider(
                                        thickness = 1.dp,
                                        modifier = Modifier.fillMaxWidth(),
                                        color = Color(0xFFF6F6F6))
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Row(
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()) {
                                        Column() {
                                            Text(
                                                text = stringResource(R.string.calories),
                                                fontSize = 10.sp,
                                                color = Color(0xFF9D9D9D))
                                            Text(
                                                text = "${it.calories} Kcal",
                                                fontSize = 10.sp,
                                                color = Color(0xFF333333),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                                        }
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = stringResource(R.string.protein),
                                                fontSize = 10.sp,
                                                color = Color(0xFF9D9D9D))
                                            Text(
                                                text = "${it.protein}g",
                                                fontSize = 10.sp,
                                                color = Color(0xFF333333),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                                        }
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = stringResource(R.string.carbs),
                                                fontSize = 10.sp,
                                                color = Color(0xFF9D9D9D))
                                            Text(
                                                text = "${it.carbs}g",
                                                fontSize = 10.sp,
                                                color = Color(0xFF333333),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                                        }
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = stringResource(R.string.fat),
                                                fontSize = 10.sp,
                                                color = Color(0xFF9D9D9D))
                                            Text(
                                                text = "${it.fat}g",
                                                fontSize = 10.sp,
                                                color = Color(0xFF333333),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(16.dp))

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp)) {

                                        Button(
                                            onClick = {
                                                if(foodViewModel?.isMigrate?.value==true) {

                                                }else {

                                                    if (foodViewModel.pastActive.value.equals("past")) {

                                                    }
                                                    else if(isActive==true){}
                                                    else {
                                                        selectedIndex = itemIndex
                                                        foodViewModel.categoryId.value =
                                                            category._id.toString()
                                                        foodViewModel.mainItemId.value =
                                                            it._id.toString()
                                                        showCustomSheet = true
                                                    }
                                                }
                                            },
                                            modifier = Modifier.weight(1f),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = Color.White,
                                                contentColor = Color(0xFF33BD8C)),
                                            border = BorderStroke(
                                                width = 1.dp, color = Color(0xFF33BD8C)),
                                            shape = RoundedCornerShape(8.dp)) {
                                            Box(modifier = Modifier.fillMaxSize()) {
                                                Text(
                                                    stringResource(R.string.substitute),
                                                    fontSize = 12.sp,
                                                    color = Color(0xFF33BD8C),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                    modifier = Modifier.align(Alignment.Center))
                                            }
                                        }

                                        Button(
                                            onClick = {
                                                if(foodViewModel?.isMigrate?.value==true) {

                                                }else {

                                                    if (foodViewModel.pastActive.value.equals("past")) {

                                                    }  else if(isActive==true){}
                                                    else {
                                                        CustomLoader.showLoader(context)
                                                        foodViewModel.shuffleMenu(
                                                            SharedPreference.get(context).accessToken,
                                                            foodViewModel.packageOrderID.value,
                                                            foodViewModel.restId.value,
                                                            category._id.toString())
                                                    }
                                                }
                                            },
                                            modifier = Modifier.weight(1f),
                                            shape = RoundedCornerShape(8.dp),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = Color(0xFFE8F8F2),
                                                contentColor = Color(0xFF33BD8C))) {
                                            Box(modifier = Modifier.fillMaxSize()) {
                                                Text(
                                                    stringResource(R.string.shuffle),
                                                    fontSize = 12.sp,
                                                    color = Color(0xFF33BD8C),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                    modifier = Modifier.align(Alignment.Center))
                                            }
                                        }

                                    }
                                }
                            }
                        }

                    }
                }
            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("RememberReturnType")
@Composable
fun MyWeekCalendar(foodViewModel: FoodPackageViewModel, context: Activity) {
    val days = listOf("Sat", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri")
    val coroutineScope = rememberCoroutineScope()
    val currentDate = remember { LocalDate.now() }
    val currentMonth = remember(currentDate) { currentDate.yearMonth }
    val startMonth = remember(currentDate) { currentMonth.minusMonths(100L) }
    val endMonth = remember(currentDate) { currentMonth.plusMonths(100L) }
    var selectionsForward by remember { mutableStateOf(false) }
    var count by remember { mutableStateOf(0) }
    var monthName by remember { mutableStateOf(LocalDate.now().month.getDisplayName(
            java.time.format.TextStyle.FULL, Locale.getDefault()))
    }

    val weekState = rememberWeekCalendarState(
        startDate = startMonth.atStartOfMonth(),
        endDate = endMonth.atEndOfMonth(),
        firstVisibleWeekDate = currentDate,
        firstDayOfWeek = DayOfWeek.SATURDAY)

    val visibleWeek = rememberFirstVisibleWeekAfterScroll(weekState)

    val calenderViewData by foodViewModel.calenderViewResponse.observeAsState()

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        foodViewModel.getCalenderView(foodViewModel.packageOrderID.value,foodViewModel.restId.value, SharedPreference.get(context).accessToken)
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(color = Color(0xFFFFFFFF))
            .padding(top = 10.dp, start = 16.dp, end = 16.dp, bottom = 5.dp)) {
        Row(horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically) {

            Image(painter = painterResource(id = R.drawable.back),
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .clickable {
                        selectionsForward = false

                        val targetDay = weekState.firstVisibleWeek.days.first().date
                            .minusMonths(1)
                            .withDayOfMonth(1)
                        --count

                        coroutineScope.launch {
                            monthName = getMonthName(
                                LocalDate
                                    .now()
                                    .plusMonths(count.toLong())
                            )
                            weekState.animateScrollToWeek(
                                LocalDate
                                    .now()
                                    .plusMonths(count.toLong())
                                    .withDayOfMonth(1)
                            )

                        }
                    }
                    .padding(all = 10.dp),
                contentDescription = null)

            Text(
                text = monthName,
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                color = Color(0xFF333333),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .padding(5.dp))

            Image(painter = painterResource(id = R.drawable.calender_right_arrow),
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .clickable {
                        selectionsForward = true
                        val targetDay = weekState.firstVisibleWeek.days.last().date
                            .plusMonths(1)
                            .withDayOfMonth(1)
                        ++count
                        coroutineScope.launch {
                            monthName = getMonthName(
                                LocalDate
                                    .now()
                                    .plusMonths(count.toLong())
                            )
                            weekState.animateScrollToWeek(
                                LocalDate
                                    .now()
                                    .plusMonths(count.toLong())
                                    .withDayOfMonth(1)
                            )

                        }
                    }
                    .padding(all = 10.dp),
                contentDescription = null)

        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 6.dp, end = 6.dp, bottom = 6.dp, top = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween) {
            days.forEach { date ->
                Text(
                    text = date,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    modifier = Modifier.padding(8.dp),
                    color = Color(0xFF333333),
                    textAlign = TextAlign.Center)
            }
        }

        WeekCalendar(state = weekState, dayContent = { Day(calenderViewData, it) {} })
    }

}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Day(calenderViewResponse: GetCalenderViewResponse?, day: WeekDay, onClick: (WeekDay) -> Unit) {
    val dayStatus = calenderViewResponse?.data?.dates?.find {
        Instant.ofEpochMilli(it.date).atZone(ZoneId.systemDefault()).toLocalDate() == day.date
    }?.status

    val bgColor = when {
        day.date == LocalDate.now() -> Color(0xFF33BD8C)
        dayStatus == 1 -> Color(0xFFE8F8F2)
        dayStatus == 0 -> Color(0xFFF1E0DF)
        else -> Color(0xFFF6F6F6)
    }

    val textColor = when {
        day.date == LocalDate.now() -> Color.White
        else -> Color(0xFF33BD8C)
    }

    Box(modifier = Modifier
        .padding(all = 6.dp)
        .aspectRatio(1f)
        .clip(CircleShape)
        .background(bgColor)
        .clickable(enabled = day.position == WeekDayPosition.RangeDate,
            onClick = { onClick(day) }),
        contentAlignment = Alignment.Center) {
        Text(text = day.date.dayOfMonth.toString(),
            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
            color = if (day.position == WeekDayPosition.RangeDate) textColor else Color.Gray)
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun getMonthName(date: LocalDate): String {
    val formatter = DateTimeFormatter.ofPattern("MMMM")
    return date.format(formatter)
}

@Composable
fun rememberFirstVisibleWeekAfterScroll(state: WeekCalendarState): Week {
    val visibleWeek = remember(state) { mutableStateOf(state.firstVisibleWeek) }
    LaunchedEffect(state) {
        snapshotFlow { state.isScrollInProgress }.filter { scrolling -> !scrolling }
            .collect { visibleWeek.value = state.firstVisibleWeek }
    }
    return visibleWeek.value
}


//chck