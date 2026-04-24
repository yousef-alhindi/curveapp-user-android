package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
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
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.GetDeliveryDarePackageRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import java.time.LocalDate
import java.util.Calendar
import java.util.Locale

@Composable
fun PackageCartScreen(context: Activity,
                      navHostController: NavHostController,
                      viewModel: FoodPackageViewModel,
                      orderViewmodel: M1ViewModel,
                      bottom: String) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        context.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    context.window.statusBarColor = ContextCompat.getColor(context, R.color.hhhh)
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    val packageId = if (context is OrderFoodActivity) (context as OrderFoodActivity).restaurantPackageId
    else if (context is BottomNavigationActivity) (context as BottomNavigationActivity).restaurantPackageId
        else (context as RastaurantBannerOfferScreen).restaurantPackageId

    var selectedFromTime by remember { mutableStateOf("HH:MM:SS") }
    var selectedDatePicker by remember { mutableStateOf("DD/MM/YYYY") }
    var showDialogFromTime by remember { mutableStateOf(false) }
    var showDialogDatePicker by remember { mutableStateOf(false) }
    val calendar = Calendar.getInstance()
    var suggestion by remember { mutableStateOf("") }
    var isActive by remember { mutableStateOf(true) }
    var isWorkingDays by remember { mutableStateOf(true) }

    val getRastaurantCartResponse by viewModel.getRestaurantCartResponse.observeAsState()
    val deliveryFarePackageResponse by viewModel.getDeliveryFarePackageResponse.observeAsState()

    if(getRastaurantCartResponse?.data!=null){
        SharedPreference.get(context).restaurantAddressCoordinates = getRastaurantCartResponse?.data?.restId?.location?.coordinates ?: emptyList()
        SharedPreference.get(context).packageDuration = getRastaurantCartResponse?.data?.packageId?.durations?.get(0)?.duration?:1
    }


    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        viewModel.getRestaurantCart(packageId, SharedPreference.get(context).accessToken)

        if(SharedPreference.get(context).homeAddressCoordinates.size>0) {
            val model = GetDeliveryDarePackageRequest(
                SharedPreference.get(context).homeAddressCoordinates,
                SharedPreference.get(context).packageDuration,
                SharedPreference.get(context).restaurantAddressCoordinates)
            viewModel.getDeliveryFarePackage(SharedPreference.get(context).accessToken, model)
        }
    }

    if(deliveryFarePackageResponse!=null){
        SharedPreference.get(context).deliveryAmountPackage = deliveryFarePackageResponse?.data?.deliveryAmount?:0
    }

    if (showDialogFromTime) {
        showTimePickerDialog(context = context, onTimeSelected = { time ->
            viewModel.selectTimePicker.value = CommonUtils.convertTimestampToDateNew(time)
            selectedFromTime = CommonUtils.convertTimestampToDateNew(time)
            showDialogFromTime = false
            viewModel.selectedTimeLong.value =time.toString()
        })
    }
    if (showDialogDatePicker) {
        showDatePickerDialog(
            context = context,
            initialYear = calendar.get(Calendar.YEAR),
            initialMonth = calendar.get(Calendar.MONTH),
            initialDay = calendar.get(Calendar.DAY_OF_MONTH),
            onDateSelected = { selectedDate ->
                // Handle the selected date her
                viewModel.selectDatePicker.value = selectedDate
                selectedDatePicker = selectedDate
                showDialogDatePicker = false
                viewModel.selectedDateLong.value = CommonUtils.convertDateToLong(selectedDate).toString()
                println("Selected Date: ${CommonUtils.convertDateToLong(selectedDate)}")
            },
            themeResId = R.style.CustomDatePicker)
    }

    var dpValue: Dp? = null
    if (bottom.isNotEmpty()) {
        dpValue = 44.dp
    } else {
        dpValue = 40.dp
    }
    Surface(modifier = Modifier.fillMaxSize().background(color = Color(0xFFF7F7F7))
        .padding(top = dpValue)) {
        BackHandler {
            navHostController.popBackStack()
        }

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White))
        {
            Column(modifier = Modifier
                .padding(top = 0.dp)
                .fillMaxWidth()
                .background(
                    color = Color(0xFFF7F7F7),
                    shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))) {
                val backHandlingData=IsHomeScreenInBackStack2(navHostController)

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
                                /*navHostController.navigate("package_details") {
                                    popUpTo("package_details") {
                                        inclusive = true
                                    }
                                }*/

                                if (backHandlingData) {
                                    val intent = Intent(
                                        context, BottomNavigationActivity::class.java).apply {
                                        putExtra("typeNavPackage", "package")
                                        putExtra("bottomshow", "yes")
                                    }
                                    context.startActivity(intent)
                                    (context as Activity).finishAffinity()
                                } else {
                                    backDispatcher?.onBackPressed()
                                }
                            })

                    Row(modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {

                        Text(text = stringResource(R.string.cart),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .clickable {
                        orderViewmodel.aaddressClick.value = "package"
                        getRastaurantCartResponse?.data?.let {
                            orderViewmodel.rastuarantAddressPackage(
                                it)
                        }
                        navHostController.navigate("saved_address")
                    },
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Image(painter = painterResource(id = R.drawable.location_w_circle),
                        contentDescription = null,
                        modifier = Modifier.size(17.dp))


                    var select =""
                    if(SharedPreference.get(context).addresslabel.equals("")){
                            select="Select Address"}else{
                                select=SharedPreference.get(context).addresslabel
                    }

                    Text(text = select,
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
                            orderViewmodel.aaddressClick.value = "package"
                            getRastaurantCartResponse?.data?.let {
                                orderViewmodel.rastuarantAddressPackage(
                                    it)
                            }
                            navHostController.navigate("saved_address")
                        })

            }

            isActive= getRastaurantCartResponse?.data?.restId?.active?:true

            if(getRastaurantCartResponse?.data?.restId?.documents?.workingDays!=null) {
                isWorkingDays = CheckWorkingDaysPackageCart(getRastaurantCartResponse?.data?.restId?.documents?.workingDays?: emptyList())
            }
            Text(text = "${getRastaurantCartResponse?.data?.restId?.resName ?: ""}",
                color = Color(0xFF333333),
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                modifier = Modifier.padding(start = 20.dp, top = 8.dp))
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 2000.dp)) {
                items(1) { index ->
                    Row(
                        modifier = Modifier
                            .padding(start = 20.dp, end = 20.dp, top = 8.dp)
                            .fillMaxWidth()
                            .height(100.dp)
                            .background(
                                color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))
                            .border(
                                width = 0.5.dp,
                                color = Color(0xFFEBEBEB),
                                shape = RoundedCornerShape(12.dp)),
                        verticalAlignment = Alignment.CenterVertically) {

                        AsyncImage(model = if (!getRastaurantCartResponse?.data?.restId?.addressDetails?.resLogo.isNullOrEmpty()) {
                                getRastaurantCartResponse?.data?.restId?.addressDetails?.resLogo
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
                                text = "${getRastaurantCartResponse?.data?.packageId?.name ?: ""}",
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0xFF333333))

                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                modifier = Modifier.clickable {},
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = R.drawable.loyalty_rewards),
                                    contentDescription = null,
                                    modifier = Modifier.size(12.dp))
                                Text(
                                    text = "${getRastaurantCartResponse?.data?.restId?.addressDetails?.address ?: ""}",
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    color = Color(0xFF616161),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f))
                                Text(
                                    text = "KD ${
                                        getRastaurantCartResponse?.data?.packageId?.durations?.get(
                                            index)?.packagePrice ?: ""
                                    }",
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(end = 16.dp),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    color = Color(0xFF333333))
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            var durationName = ""
                            if (getRastaurantCartResponse?.data?.packageId?.durations?.get(index)?.duration?.equals(
                                    1) == true) {
                                durationName = "weekly"
                            } else {
                                durationName = "monthly"
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Row(
                                    modifier = Modifier
                                        .background(
                                            color = Color.White, shape = RoundedCornerShape(16.dp))
                                        .padding(10.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.calender_restaurant_package),
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))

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
                                            navHostController.navigate("package_details") {
                                                popUpTo("package_cart_screen") {
                                                    inclusive = true
                                                }
                                            }
                                        })
                            }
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
                        text = stringResource(R.string.select_time) ,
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
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null) {
                        showDialogFromTime = false
                        showDialogDatePicker = true
                    }
                    .weight(1f)
                    .height(50.dp)
                    .background(
                        color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))
                    .border(0.5.dp, Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))
                    .padding(start = 8.dp, top = 8.dp, end = 16.dp, bottom = 8.dp)) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)) {
                        Text(text = viewModel.selectDatePicker.value,
                            color = Color(0xFF6C7278),
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)))

                        Image(painter = painterResource(id = R.drawable.calender_grey_big),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp))
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Box(modifier = Modifier
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null) {
                        showDialogDatePicker = false
                        showDialogFromTime = true
                    }
                    .weight(1f)
                    .height(50.dp)
                    .background(
                        color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))
                    .border(
                        0.5.dp, Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp))
                    .padding(
                        start = 16.dp, top = 8.dp, end = 8.dp, bottom = 8.dp),
                    contentAlignment = Alignment.CenterStart) {

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)) {
                        Text(
                            text = viewModel.selectTimePicker.value,
                            color = Color(0xFF6C7278),
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)))

                        Image(
                            painter = painterResource(id = R.drawable.time_grey_big),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp))
                    }
                }

            }

            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp)
                .background(
                    Color(0xFFF6F6F6), shape = RoundedCornerShape(8.dp))) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically) {

                    TextField(
                        value = suggestion, onValueChange = {
                            suggestion = it
                        }, modifier = Modifier
                            .weight(1f)
                            .height(100.dp), textStyle = TextStyle(
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            color = Color.Black), shape = RoundedCornerShape(8.dp), placeholder = {
                            Text(
                                text = stringResource(R.string.write_something_that_you_loved_most),
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                color = Color(0xFFAEAEAE))
                        }, keyboardOptions = KeyboardOptions.Default.copy(
                            imeAction = ImeAction.Done), colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            cursorColor = Color.Black))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Spacer(modifier = Modifier.weight(1f))

            Divider(
                color = Color(0xFFF6F6F6),
                thickness = 3.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 6.dp, shape = RectangleShape, clip = false))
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
                    .align(Alignment.CenterHorizontally)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {

                    Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                        Text(
                            text = stringResource(R.string.total_amount),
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
                                text = "KD ${getRastaurantCartResponse?.data?.amount ?: "0"}",
                                color = Color(0xFF051117),
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                            /*Image(
                                painter = painterResource(id = R.drawable.i),
                                contentDescription = "eye_icon",
                                modifier = Modifier.size(14.dp))*/
                        }

                    }
                    Spacer(modifier = Modifier.weight(1f))
                    androidx.compose.material3.Button(
                        onClick = {
                            if(isActive==true && isWorkingDays) {
                                if (SharedPreference.get(context).addressDetails != null && !SharedPreference.get(
                                        context).addressDetails.equals("")) {
                                    if (!viewModel.selectDatePicker.value.equals("") && !viewModel.selectDatePicker.value.contains(
                                            "DD/MM/YYYY") && !viewModel.selectTimePicker.value.equals(
                                            "") && !viewModel.selectTimePicker.value.contains("HH:MM:SS")) {

                                        viewModel.totalAmountPackage.value =
                                            getRastaurantCartResponse?.data?.amount.toString()
                                                ?: "0"
                                        viewModel.packageCartID.value =
                                            getRastaurantCartResponse?.data?._id.toString()
                                        viewModel.weekMonthDuration.value =
                                            getRastaurantCartResponse?.data?.duration ?: 1
                                        viewModel.packagePaymentScreen.value = "restaurant"
                                        viewModel.restSuggestion.value = suggestion
                                        navHostController.navigate("package_payment_screen")
                                    } else {
                                        showToastC(context, context.getString(R.string.please_select_date_time))
                                    }
                                } else {
                                    showToastC(context, context.getString(R.string.please_select_address))

                                }
                            }else{
                                showAvailablityC(context)
                            }
                        },
                        modifier = Modifier
                            .width(160.dp)
                            .height(50.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = Color(0XFF33BD8C))) {
                        Text(
                            text = stringResource(R.string.checkout),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            fontSize = 14.sp,
                            color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun CheckWorkingDaysPackageCart(workingDays: List<String?>): Boolean {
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
fun showAvailablityC(context: Context) {
    val dialog = android.app.AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.availability_popup, null)
    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
    }.show()
}


@Composable
fun IsHomeScreenInBackStack2(navController: NavController): Boolean {
    return navController.backQueue.any { it.destination.route == "package" }
}
