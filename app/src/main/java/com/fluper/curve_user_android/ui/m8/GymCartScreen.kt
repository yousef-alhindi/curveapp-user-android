package com.fluper.curve_user_android.ui.m8

import android.app.Activity
import android.content.Intent
import android.os.Build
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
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
import com.fluper.curve_user_android.request.AdminPackageOrderRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.m5.showDatePickerDialog
import com.fluper.curve_user_android.ui.m6.showAvailablityAdminCart
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import java.util.Calendar
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.ui.unit.max


@Composable
fun GymCartScreen(context: Activity,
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

    var dpValue: Dp? = null
    if (bottom.isNotEmpty()) {
        dpValue = 44.dp
    } else {
        dpValue = 40.dp
    }
    val cartScreenData by viewModel.gymCartScreenResponse.observeAsState()


    var selectedDatePicker by remember { mutableStateOf("DD/MM/YYYY") }
    var showDialogDatePicker by remember { mutableStateOf(false) }
    val calendar = Calendar.getInstance()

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


    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context)
        viewModel.gymCartScreenData(SharedPreference.get(context).accessToken, viewModel.packageId.value,BottomNavigationActivity.lat.toString(),
            BottomNavigationActivity.lng.toString())
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))
        .padding(top = dpValue)) {

        BackHandler {
            navHostController.popBackStack()
        }

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)) {
            Column(modifier = Modifier
                .padding(top = 0.dp)
                .fillMaxWidth()
                .background(
                    color = Color(0xFFF7F7F7),
                    shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                ))
            {
                val backHandlingData = IsHomeScreenInBackStack2(navHostController)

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
                                backDispatcher?.onBackPressed()

                                /* if (backHandlingData) {
                                val intent = Intent(context, BottomNavigationActivity::class.java).apply { putExtra("typeNavPackage", "gym")
                                    putExtra("bottomshow", "yes")
                                }
                                context.startActivity(intent)
                                (context as Activity).finishAffinity()
                            } else {
                                backDispatcher?.onBackPressed()
                            }*/
                            })

                    Row(modifier = Modifier.fillMaxWidth(),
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
            }
            Text(text = stringResource(R.string.gym_package),
                color = Color(0xFF333333),
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                modifier = Modifier.padding(start = 20.dp, top = 8.dp))
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 0.dp)
                .weight(1f))
            {
                item{
                    Row(modifier = Modifier
                        .padding(start = 0.dp, end = 20.dp, top = 8.dp)
                        .fillMaxWidth()
                        .height(100.dp),
                        /*.background(
                            color = Color(0xFFF6F6F6), shape = RoundedCornerShape(12.dp)
                        )
                        .border(
                            width = 0.5.dp,
                            color = Color(0xFFEBEBEB),
                            shape = RoundedCornerShape(12.dp)
                        ),*/
                        verticalAlignment = Alignment.CenterVertically)
                    {

                        AsyncImage(model =  if (cartScreenData?.data?.gymId?.addressDetails?.gymLogo.isNullOrEmpty())R.drawable.gym_memebership else
                                cartScreenData?.data?.gymId?.addressDetails?.gymLogo,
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
                                text =cartScreenData?.data?.gymId?.name?:"",
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0xFF333333))

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Row(modifier = Modifier) {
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

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.clickable {},
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.location_search_pin),
                                    contentDescription = ""
                                )

                                Text(
                                    text = buildString {
                                        append(cartScreenData?.data?.gymId?.addressDetails?.address ?: "")
                                        cartScreenData?.data?.distanceInKm?.toDoubleOrNull()?.let {
                                            append("| ${String.format("%.2f", it)} kms")
                                        }
                                    },
                                    fontSize = 12.sp,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(start = 5.dp),
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    color = Color(0xFF333333)
                                )
                            }

                        }
                    }
                }

                items(1) { index ->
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
                            .weight(1f))
                        {
                            Text(
                                text = cartScreenData?.data?.packageId?.name?:"",
                                fontSize = 12.sp,

                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0xFF333333))

                            Spacer(modifier = Modifier.height(4.dp))

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Row(
                                    modifier = Modifier.padding(top = 8.dp)) {
                                    Box(modifier = Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(Color.White)
                                        .padding(4.dp)) {
                                        Image(
                                            painter = painterResource(id = R.drawable.calender_restaurant_package),
                                            contentDescription = null,
                                            modifier = Modifier.size(12.dp))
                                    }
                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text(
                                        text = "${cartScreenData?.data?.duration} Month",
                                        color = Color(0xFF333333),
                                        fontSize = 10.sp,
                                        modifier = Modifier.padding(top = 4.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                }

                                Text(text = "KD ${cartScreenData?.data?.amount}",
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(end = 16.dp, bottom = 24.dp),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    color = Color(0xFF333333))
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(text = stringResource(R.string.select_start_date),
                        color = Color(0xFF333333),
                        fontSize = 14.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, bottom = 10.dp),
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)))

                    Spacer(modifier = Modifier.width(8.dp))
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween) {
                            Box(modifier = Modifier
                                .clickable(
                                    interactionSource = MutableInteractionSource(),
                                    indication = null,
                                    enabled = true
                                ) {
                                    showDialogDatePicker = true
                                }
                                .height(50.dp)
                                .background(
                                    color = Color(0xFFF6F6F6),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .border(
                                    0.5.dp,
                                    Color(0xFFF6F6F6),
                                    shape = RoundedCornerShape(12.dp)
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
                                        text = viewModel.selectDatePicker.value,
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
                        }
                }
            }
            Box(modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFFFFFF))
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom =     max(
                    WindowInsets.systemBars
                        .asPaddingValues()
                        .calculateBottomPadding(),
                    16.dp
                ))
            ){
                Row(modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically) {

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
                                text = "KD ${cartScreenData?.data?.amount}",
                                color = Color(0xFF051117),
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                        }
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    androidx.compose.material3.Button(
                        onClick = {
                            if (!viewModel.selectDatePicker.value.equals("") && !viewModel.selectDatePicker.value.contains("DD/MM/YYYY")) {
                                viewModel.totalAmountPackage.value =
                                    cartScreenData?.data?.amount.toString()
                                        ?: "0"
                                viewModel.packageCartID.value =
                                    cartScreenData?.data?._id.toString()
                                viewModel.weekMonthDuration.value =
                                    cartScreenData?.data?.duration ?: 1
                                viewModel.packagePaymentScreen.value = "gym"
                                SharedPreference.get(context).deliveryAdminAmountPackage=0
                                navHostController.navigate("package_payment_screen")

                            } else {
                                showToastC(context, context.getString(R.string.please_select_date_time))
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

@Composable
fun IsHomeScreenInBackStack2(navController: NavController): Boolean {
    return navController.backQueue.any { it.destination.route == "gym" }
}
