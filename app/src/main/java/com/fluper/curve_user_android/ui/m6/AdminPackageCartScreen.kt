package com.fluper.curve_user_android.ui.m6

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.os.Build
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import android.widget.Space
import android.widget.TextView
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.AdminPackageOrderRequest
import com.fluper.curve_user_android.request.GetAdminDeliveryFareRequest
import com.fluper.curve_user_android.request.GetDeliveryDarePackageRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.dialog.CommonUtils.convertTimeToLong
import com.fluper.curve_user_android.ui.m3.CheckWorkingDaysWithCustomFormat
import com.fluper.curve_user_android.ui.m3.showAvailablityCart
import com.fluper.curve_user_android.ui.m5.showAvailablityC
import com.fluper.curve_user_android.ui.m5.showDatePickerDialog
import com.fluper.curve_user_android.ui.m5.showTimePickerDialog
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import java.time.LocalDate
import java.util.Calendar
import java.util.Locale
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.systemBars

@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun AdminPackageCartScreen(context: Activity,
                           navHostController: NavHostController,
                           foodpackageViewmodel: FoodPackageViewModel,
                           viewModel: M1ViewModel,bottom: String) {

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        context.window.insetsController?.setSystemBarsAppearance(WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    context.window.statusBarColor = ContextCompat.getColor(context, R.color.hhhh)
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    var selectedFromTime by remember { mutableStateOf("HH:MM:SS") }
    var selectedDatePicker by remember { mutableStateOf("DD/MM/YYYY") }
    var showDialogFromTime by remember { mutableStateOf(false) }
    var showDialogDatePicker by remember { mutableStateOf(false) }
    val calendar = Calendar.getInstance()

    var suggestion by remember { mutableStateOf("") }

    val getAdminCartResponse  by foodpackageViewmodel.getAdminPackageCartResponse.observeAsState()
    val deliveryAdminFarePackageResponse by foodpackageViewmodel.getAdminDeliveruFareResponse.observeAsState()

    var selectedIndex by remember { mutableStateOf(0) }

    var isActive by remember { mutableStateOf(true) }
    var isWorkingDays by remember { mutableStateOf(true) }
    val isWorkingDaysList = mutableListOf<Boolean>()

    if(deliveryAdminFarePackageResponse!=null){
        SharedPreference.get(context).deliveryAdminAmountPackage = deliveryAdminFarePackageResponse?.data?.deliveryAmount ?: 0
        SharedPreference.get(context).packageDuration = getAdminCartResponse?.data?.packageId?.duration?:1
    }

    Log.d("TAG", "AdminPackageCartScreen: ${foodpackageViewmodel.adminPackageId.value}")

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        foodpackageViewmodel.getAdminPackageCart(foodpackageViewmodel.adminPackageId.value, SharedPreference.get(context).accessToken)

        if(getAdminCartResponse?.data!=null) {
            if (SharedPreference.get(context).homeAddressCoordinates.size > 0) {
                val model = foodpackageViewmodel.restaurantIds?.let { GetAdminDeliveryFareRequest(
                    SharedPreference.get(context).homeAddressCoordinates,
                    SharedPreference.get(context).packageDuration,
                    it)
                }
                if (model != null) {
                    foodpackageViewmodel.getAdminDeliveryFare(SharedPreference.get(context).accessToken, model)
                }
            }
        }
    }


    if (showDialogFromTime) {
        showTimePickerDialog(context = context, onTimeSelected = { time ->
            selectedFromTime = CommonUtils.convertTimestampToDateNew(time)
            showDialogFromTime = false
            getAdminCartResponse?.data?.restaurants?.get(selectedIndex)?._id?.selectedTimeStr =selectedFromTime
            getAdminCartResponse?.data?.restaurants?.get(selectedIndex)?._id?.selectedTime =time
        })
    }
    if(showDialogDatePicker){
        showDatePickerDialog(
            context = context,
            initialYear = calendar.get(Calendar.YEAR),
            initialMonth = calendar.get(Calendar.MONTH),
            initialDay = calendar.get(Calendar.DAY_OF_MONTH),
            onDateSelected = { selectedDate ->
                // Handle the selected date here
                selectedDatePicker = selectedDate
                showDialogDatePicker=false
                println("Selected Date: $selectedDate")

                getAdminCartResponse?.data?.restaurants?.get(selectedIndex)?._id?.selectedDate =selectedDatePicker
            },
            themeResId = R.style.CustomDatePicker)
    }

    var dpValue: Dp? = null
    if (bottom.isNotEmpty()) {
        dpValue = 44.dp
    } else {
        dpValue = 40.dp
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))
        .padding(top = dpValue))
    {
        BackHandler { navHostController.popBackStack() }
        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White))
        {
            Column(modifier = Modifier
                .padding(top = 0.dp)
                .fillMaxWidth()
                .background(
                    color = Color(0xFFF7F7F7),
                    shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                )) {
                Row(
                    modifier = Modifier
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
                                backDispatcher?.onBackPressed()
                            })

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {

                        Text(
                            text = stringResource(R.string.cart),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                        .clickable {
                            viewModel.aaddressClick.value = "admin_package"
                            getAdminCartResponse?.data?.let {
                                viewModel.rastuarantAddressAdminPackage(
                                    it
                                )
                            }
                            navHostController.navigate("saved_address")
                        },
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.location_navigation),
                        contentDescription = null,
                        modifier = Modifier.size(17.dp))

                    var select =""
                    if(SharedPreference.get(context).addresslabel.equals("")){
                        select="Select Address"}else{
                        select= SharedPreference.get(context).addresslabel
                    }

                    Text(
                        text = select,
                        color = Color(0xFF051117),
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)))

                    VerticalDivider(
                        thickness = 1.dp,
                        color = Color(0XFFE8E8E8),
                        modifier = Modifier
                            .height(12.dp)
                            .padding(horizontal = 4.dp))

                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {

                        Text(
                            text = SharedPreference.get(context).addressDetails?:"",
                            color = Color(0xFF051117),
                            fontSize = 12.sp,
                            overflow = TextOverflow.Ellipsis,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            modifier = Modifier.weight(1f))

                        Image(
                            painter = painterResource(id = R.drawable.dropdown),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp))

                    }
                }

                var addressChange=""
                if(!SharedPreference.get(context).addressDetails.equals("")){
                    addressChange="Change Address"
                }else{
                    addressChange=""
                }
                Text(text = addressChange,
                    color = Color(0xFF33BD8C),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    modifier = Modifier
                        .padding(start = 38.dp, bottom = 10.dp)
                        .clickable {
                            viewModel.aaddressClick.value = "admin_package"
                            getAdminCartResponse?.data?.let {
                                viewModel.rastuarantAddressAdminPackage(
                                    it
                                )
                            }
                            navHostController.navigate("saved_address")
                        })
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 0.dp)
                .weight(1f))
            {

                item {
                    Row(modifier = Modifier
                        .padding(start = 20.dp, end = 20.dp, top = 8.dp)
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))
                        .border(
                            width = 0.5.dp,
                            color = Color(0xFFEBEBEB),
                            shape = RoundedCornerShape(12.dp)
                        ),
                        verticalAlignment = Alignment.CenterVertically)
                    {

                        AsyncImage(
                            model = R.drawable.image_restaurant,
                            contentDescription = null,
                            modifier = Modifier
                                .padding(start = 16.dp)
                                .height(72.dp)
                                .width(72.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop)

                        Column(modifier = Modifier
                            .clickable {}
                            .padding(start = 12.dp)
                            .weight(1f)) {
                            Text(
                                text = getAdminCartResponse?.data?.packageId?.name?:"",
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0xFF333333))

                            Spacer(modifier = Modifier.height(4.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Row(
                                    modifier = Modifier
                                        .background(
                                            color = Color.White, shape = RoundedCornerShape(16.dp)
                                        )
                                        .padding(10.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.calender_restaurant_package),
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))

                                    var durationName =""
                                    if(getAdminCartResponse?.data?.packageId?.duration?.equals(CommonUtils.DURATION.WEEKLY.type) == true){
                                        durationName = "Weekly"
                                    }else{
                                        durationName ="Monthly"
                                    }
                                    Text(
                                        text = durationName,
                                        color = Color(0xFF333333),
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                }

                                Spacer(modifier = Modifier.width(6.dp))
                                Image(painter = painterResource(id = R.drawable.edit_restaurant),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clickable {
                                            //  (context as OrderFoodActivity).restaurantPackageId = restaurant?._id.toString()
                                            navHostController.navigate("admin_package_restuarnt_screen") {
                                                popUpTo("admin_package_restuarnt_screen") {
                                                    inclusive = true
                                                }
                                            }
                                        })
                            }
                        }

                    }
                    Spacer(modifier = Modifier.height(20.dp))

                }

                item {
                    Text(text = stringResource(R.string.package_restaurant),
                        color = Color(0xFF333333),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        modifier = Modifier.padding(start = 20.dp, top = 8.dp))

                }

                val restaurantIds = mutableListOf<String>()
                getAdminCartResponse?.data?.restaurants?.forEach { restaurant ->
                    val resId = restaurant?._id?._id
                    if (resId != null) {
                        restaurantIds.add(resId)
                    }
                    val workingDays = restaurant?._id?.documents?.workingDays ?: emptyList()
                    val isWorkingDays = CheckWorkingDaysAdmin(workingDays)
                    isWorkingDaysList.add(isWorkingDays)
                }

                items(getAdminCartResponse?.data?.restaurants?.size?:0) { index ->
                    val restautantsList = getAdminCartResponse?.data?.restaurants?.get(index)
                     var restaurantId = restautantsList?._id?._id ?: return@items
                    val restaurantIds = mutableListOf<String>()
                    getAdminCartResponse?.data?.restaurants?.forEach { restaurant ->
                        val resId = restaurant._id._id
                        if (resId != null) {
                            restaurantIds.add(resId)
                        }
                    }
                    foodpackageViewmodel.restaurantIds = restaurantIds

                    if(restautantsList?._id?.documents?.workingDays!=null) {
                        isWorkingDays = CheckWorkingDaysAdmin(restautantsList?._id?.documents?.workingDays ?: emptyList())
                    }

                    Row(modifier = Modifier
                        .padding(start = 20.dp, end = 20.dp, top = 8.dp)
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(
                            color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp)
                        )
                        .border(
                            width = 0.5.dp,
                            color = Color(0xFFEBEBEB),
                            shape = RoundedCornerShape(12.dp)
                        ),
                        verticalAlignment = Alignment.CenterVertically)
                    {

                        AsyncImage(
                            model = if (!getAdminCartResponse?.data?.restaurants?.get(index)?._id?.addressDetails?.resLogo.isNullOrEmpty()) {
                                getAdminCartResponse?.data?.restaurants?.get(index)?._id?.addressDetails?.resLogo
                            } else {
                                R.drawable.image_restaurant
                            },
                            contentDescription = null,
                            modifier = Modifier
                                .padding(start = 16.dp)
                                .height(72.dp)
                                .width(72.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop)

                        Column(modifier = Modifier
                            .clickable {}
                            .padding(start = 12.dp)
                            .weight(1f)) {
                            Text(
                                text = restautantsList?._id?.resName?:"",
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0xFF333333))

                            Spacer(modifier = Modifier.height(4.dp))
                            Row(modifier = Modifier.clickable {},
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = R.drawable.loyalty_rewards),
                                    contentDescription = null,
                                    modifier = Modifier.size(12.dp))
                                Text(
                                    text = "${restautantsList?._id?.addressDetails?.address ?: ""}",
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    color = Color(0xFF616161),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f))
                                Text(
                                    text = "KD ${restautantsList?.amount ?: ""}",
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(end = 16.dp),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    color = Color(0xFF333333))
                            }
                            Spacer(modifier = Modifier.height(4.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Row(
                                    modifier = Modifier
                                        .padding(10.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.rating_star),
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text(
                                        text = "4.0",
                                        color = Color(0xFF333333),
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                }
                            }
                        }

                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, end = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Box(
                            modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.select_start_date),
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Box(
                            modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.select_time),
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, end = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween)
                    {
                        Box(modifier = Modifier
                            .clickable(
                                interactionSource = MutableInteractionSource(),
                                indication = null,
                                enabled = true
                            ) {
                                selectedIndex = index
                                showDialogFromTime = false
                                showDialogDatePicker = true
                            }
                            .weight(1f)
                            .height(50.dp)
                            .background(
                                color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp)
                            )
                            .border(
                                0.5.dp, Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp)
                            )
                            .padding(
                                start = 8.dp, top = 8.dp, end = 16.dp, bottom = 8.dp
                            )) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)) {
                                Text(
                                    text = restautantsList?._id?.selectedDate?:"DD/MM/YYYY",
                                    color = Color(0xFF6C7278),
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)))

                                Image(
                                    painter = painterResource(id = R.drawable.calender_grey_big),
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp))
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Box(modifier = Modifier
                            .clickable(
                                interactionSource = MutableInteractionSource(),
                                indication = null,
                                enabled = true
                            ) {
                                selectedIndex = index
                                showDialogDatePicker = false
                                showDialogFromTime = true
                            }
                            .weight(1f)
                            .height(50.dp)
                            .background(
                                color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp)
                            )
                            .border(0.5.dp, Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))
                            .padding(start = 16.dp, top = 8.dp, end = 8.dp, bottom = 8.dp),
                            contentAlignment = Alignment.CenterStart) {

                            Row(horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)) {
                                Text(
                                    text = restautantsList?._id?.selectedTimeStr?:"HH:MM:SS",
                                    color = Color(0xFF6C7278),
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)))

                                Image(painter = painterResource(id = R.drawable.time_grey_big),
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp)
                        .background(
                            Color(0xFFF6F6F6),
                            shape = RoundedCornerShape(8.dp)
                        )) {

                        val suggestions = remember {
                            mutableStateListOf<String>().apply {
                                getAdminCartResponse?.data?.restaurants?.forEach {
                                    add(it?._id?.anySuggestion ?: "")
                                }
                            }
                        }

                        Row(modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically) {
                            TextField(
                                value = suggestions.getOrElse(index) { "" },
                                onValueChange = {
                                    suggestions[index] = it
                                    getAdminCartResponse?.data?.restaurants?.get(index)?._id?.anySuggestion = it
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(80.dp),
                                textStyle = TextStyle(
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    color = Color.Black
                                ),
                                shape = RoundedCornerShape(8.dp),
                                placeholder = {
                                    Text(
                                        text = stringResource(R.string.write_something_that_you_loved_most),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color(0xFFAEAEAE)
                                    )
                                },
                                keyboardOptions = KeyboardOptions.Default.copy(
                                    imeAction = ImeAction.Done
                                ),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                    cursorColor = Color.Black
                                )
                            )
                        }
                    }

                    if(isWorkingDays==false){
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(text =stringResource(R.string.restaurant_is_not_accepting_order_today),
                            color = Color(0xFFEA4335),
                            modifier = Modifier.padding(start = 16.dp),
                            fontSize = 12.sp,
                            style = TextStyle(fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                   }

                    Spacer(modifier = Modifier.height(10.dp))

                    Divider(thickness = 1.dp, modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color(0xFFF6F6F6)))

                    Spacer(modifier = Modifier.height(10.dp))

                }
            }

            //checkout not showing please check
            Spacer(modifier = Modifier.height(16.dp))

            Divider(color = Color(0xFFF6F6F6),
                thickness = 3.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 6.dp, shape = RectangleShape, clip = false
                    ))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFFFFF))
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 16.dp,
                        bottom = WindowInsets.systemBars.asPaddingValues().calculateBottomPadding()
                    )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {

                    Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                        Text(text = stringResource(R.string.total_amount),
                            color = Color(0xFF9D9D9D),
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            verticalAlignment = Alignment.CenterVertically) {

                            Text(
                                text = "KD ${getAdminCartResponse?.data?.totalAmount.toString()}",
                                color = Color(0xFF051117),
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                            /*Image(painter = painterResource(id = R.drawable.i),
                                contentDescription = "eye_icon",
                                modifier = Modifier.size(14.dp))*/
                        }
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    androidx.compose.material3.Button(
                        onClick = {
                            if(isWorkingDaysList.contains(false)){
                                showAvailablityAdminCart(context)
                            }else {
                                var selectedRastaurantsList =
                                    ArrayList<AdminPackageOrderRequest.RestaurantDetails>()
                                getAdminCartResponse?.data?.restaurants?.forEach { index ->
                                    if (index._id.selectedTime != null && index._id.selectedDate != null) {
                                        selectedRastaurantsList.add(AdminPackageOrderRequest.RestaurantDetails(
                                                index._id.selectedTime ?: 0L,
                                                CommonUtils.convertDateToLong(index._id.selectedDate.toString()),
                                                index._id._id ?: "",
                                                index._id.anySuggestion ?: ""))
                                    }
                                }

                                val output = getAdminCartResponse?.data?.restaurants?.size

                                if (SharedPreference.get(context).addressDetails != null && !SharedPreference.get(
                                        context).addressDetails.equals("")) {

                                    if (selectedRastaurantsList.size == output) {
                                        foodpackageViewmodel.restaurantsAdmin =
                                            selectedRastaurantsList
                                        foodpackageViewmodel.totalAmountPackage.value =
                                            getAdminCartResponse?.data?.totalAmount.toString()
                                                ?: "0"
                                        foodpackageViewmodel.packageCartID.value =
                                            getAdminCartResponse?.data?._id.toString()
                                        foodpackageViewmodel.weekMonthDuration.value =
                                            getAdminCartResponse?.data?.packageId?.duration ?: 1
                                        foodpackageViewmodel.packagePaymentScreen.value = "admin"
                                        navHostController.navigate("package_payment_screen")
                                    } else {
                                        showToastC(context, context.getString(R.string.please_select_date_time))
                                    }
                                } else {
                                    showToastC(context, context.getString(R.string.please_select_address))
                                }
                            }
                        },
                        modifier = Modifier
                            .width(160.dp)
                            .height(50.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = Color(0XFF33BD8C))) {
                        Text(text = stringResource(R.string.checkout),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            fontSize = 14.sp,
                            color = Color.White)
                    }
                }
            }

        }
    }
}

fun CheckWorkingDaysAdmin(workingDays: List<String>): Boolean {
    val customFontFamily = FontFamily(Font(R.font.montserrat_semibold))
    val customTextStyle = TextStyle(fontFamily = customFontFamily,
        fontSize = 16.sp,
        color = Color.Green)
    val currentDay = LocalDate.now()
        .dayOfWeek
        .toString()
        .lowercase(Locale.getDefault())
        .replaceFirstChar { it.uppercaseChar() }

    return workingDays.contains(currentDay)
}

@SuppressLint("MissingInflatedId")
fun showAvailablityAdminCart(context: Context) {
    val dialog = android.app.AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.availability_popup, null)
    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
    }.show()

    val clsed =v.findViewById<TextView>(R.id.textView3)
    clsed.visibility = View.VISIBLE
}

