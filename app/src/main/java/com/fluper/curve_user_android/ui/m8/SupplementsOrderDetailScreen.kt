package com.fluper.curve_user_android.ui.m8

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.SupplementAddToCartRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils.convertTimestampToDate
import com.fluper.curve_user_android.ui.dialog.CommonUtils.convertTimestampToDateTime
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m4.CheckChatActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.github.fengdai.compose.pulltorefresh.PullToRefresh
import com.github.fengdai.compose.pulltorefresh.rememberPullToRefreshState
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun SupplementsOrderDetailScreen(navHostController: NavHostController, viewModel: M1ViewModel) {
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

    val dataOrderById by viewModel.supplementsOrderByIdResponse.observeAsState()
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }
    var isActive by remember { mutableStateOf(true) }

    Log.d("TAG", "OrderDetailScreen: OrderDetail $dataOrderById")
    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context)
        viewModel.supplementsOrdersById(
            SharedPreference.get(context).accessToken, viewModel.orderByID.value)
    }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
            viewModel.supplementsOrdersById(
                SharedPreference.get(context).accessToken, viewModel.orderByID.value)
        }
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {
        var instruction by remember { mutableStateOf("") }
        val scroll = rememberScrollState()

        BackHandler {
            navHostController.popBackStack()
        }

        Column(modifier = Modifier
            .padding(bottom = 80.dp)
            .fillMaxSize()
            .background(Color.White)) {
            Column(modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 40.dp, bottom = 10.dp)) {
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 15.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {

                    Image(painter = painterResource(id = R.drawable.back),
                        contentDescription = "Back Button",
                        modifier = Modifier
                            .size(18.dp)
                            .clickable {
                                navHostController.popBackStack()
                            })

                    Row(modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text(text = stringResource(R.string.order_detail),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }
            SwipeRefresh(indicatorAlignment = Alignment.TopCenter,
                indicatorPadding = PaddingValues(80.dp),
                state = rememberSwipeRefreshState(isRefreshing),
                onRefresh = {
                    isRefreshing = true
                    refreshStatus = true
                },
                indicator = { state, trigger ->
                    SwipeRefreshIndicator(state = state,
                        refreshTriggerDistance = trigger,
                        contentColor = colorResource(id = R.color.green))
                }) {
                Column(modifier = Modifier
                    .verticalScroll(scroll)
                    .heightIn(max = 2000.dp)) {
                    if (dataOrderById?.data?.status == 4) {
                        Text(text = stringResource(id = R.string.completed),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            modifier = Modifier.padding(top = 15.dp, start = 20.dp, end = 20.dp),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                        Divider(modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 8.dp),
                            thickness = 1.dp,
                            color = Color(0xFFF6F6F6))
                    } else {
                        Box(modifier = Modifier
                            .padding(start = 20.dp, end = 20.dp)
                            .fillMaxWidth()
                            .height(117.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.Gray)) {
                            val cameraPositionState = rememberCameraPositionState {
                                position =
                                    com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(
                                        LatLng(
                                            BottomNavigationActivity.lat,
                                            BottomNavigationActivity.lng), 15f)
                            }
                            GoogleMap(modifier = Modifier
                                .fillMaxWidth()
                                .height(117.dp),
                                cameraPositionState = cameraPositionState,
                                properties = MapProperties(isMyLocationEnabled = false))

                            Button(onClick = {
                                    viewModel.homeAddress.value =
                                        dataOrderById?.data?.addressId?.location?.coordinates
                                            ?: listOf(
                                                0.0)
                                    viewModel.deliveryAddress.value =
                                        dataOrderById?.data?.supplementCartId?.supplementSeller?.location?.coordinates
                                            ?: listOf(0.0)
                                    navHostController.navigate("track_order_map")

                                },
                                modifier = Modifier.align(Alignment.BottomEnd),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF33BD8C)),
                                shape = RoundedCornerShape(20.dp)) {

                                Image(
                                    painter = painterResource(id = R.drawable.navigation),
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    colorFilter = ColorFilter.tint(color = Color.White))

                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = stringResource(R.string.track), color = Color.White, style = TextStyle(
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                            }
                        }
                    }

                    //   isActive = dataOrderById?.data?.restaurentCartId?.restId?.active?:true
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp, start = 20.dp, end = 20.dp)) {
                        Text(
                            text = dataOrderById?.data?.supplementCartId?.supplementSeller?.name
                                ?: "",
                            fontSize = 14.sp,
                            modifier = Modifier.padding(),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                        if (dataOrderById?.data?.status == 5) {
                            Text(
                                text = stringResource(R.string.cancelled),
                                color = Color(0xFFEA4335),
                                fontSize = 14.sp,
                                modifier = Modifier.padding(),
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                        }
                    }

                    Row(modifier = Modifier
                        .padding(
                            top = 6.dp, bottom = 10.dp, start = 20.dp, end = 20.dp
                        )
                        .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                        Text(text = stringResource(R.string.order_scheduled), color = Color(0xFF051117), style = TextStyle(
                                color = Color(0xFF051117),
                                fontSize = 16.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))


                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "KD ${dataOrderById?.data?.totalAmount.toString()}",
                            color = Color(0xFF051117),
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                    }


                    Row(modifier = Modifier
                        .padding(top = 0.dp, bottom = 0.dp)
                        .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(text = stringResource(id = R.string.order_id),
                            color = Color(0xFF051117),
                            modifier = Modifier.padding(start = 20.dp, bottom = 10.dp),
                            fontSize = 14.sp,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                        Text(text ="#${dataOrderById?.data?.orderId?:""}",
                            color = Color(0xFF051117),
                            modifier = Modifier.padding(bottom = 10.dp),
                            fontSize = 12.sp,
                            style = TextStyle(fontSize = 12.sp, fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                    }

                    var dateTime = ""
                    var time=""
                    if (dataOrderById?.data?.createdAt != null) {
                        dateTime =
                            convertTimestampToDate(dataOrderById?.data?.createdAt ?: 1727780317886)
                        time = convertTimestampToDateTime(dataOrderById?.data?.createdAt ?: 1727780317886)
                    }

                    Text(text = "${dateTime} | ${time}",
                        color = Color(0xFF9D9D9D),
                        modifier = Modifier.padding(bottom = 10.dp, start = 20.dp, end = 20.dp),
                        fontSize = 12.sp,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                    Divider(
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                        thickness = 1.dp,
                        color = Color(0xFFF6F6F6))

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, end = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Absolute.Center) {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            if (dataOrderById?.data?.status == 5) {
                                Image(painter = painterResource(id = R.drawable.cancel_stage),
                                    contentDescription = null)
                            } else if (dataOrderById?.data?.status == 4) {
                                Image(painter = painterResource(id = R.drawable.stage_four_r),
                                    contentDescription = null)
                            }else if(dataOrderById?.data?.status==2){
                                Image(painter = painterResource(id = R.drawable.stage_two_w),
                                    contentDescription = null)
                            }else if(dataOrderById?.data?.status==3){
                                Image(painter = painterResource(id = R.drawable.stage_three_e),
                                    contentDescription = null)
                            }
                            else {
                                Image(
                                    painter = painterResource(id = R.drawable.stage_one_q),
                                    contentDescription = null)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, top = 20.dp, end = 20.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.dots_and_line),
                            contentDescription = null,
                            modifier = Modifier
                                .width(11.dp)
                                .height(80.dp)
                                .padding(bottom = 16.dp))

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(
                            verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
//                            verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)) {

                                Text(
                                    text = dataOrderById?.data?.supplementCartId?.supplementSeller?.name
                                        ?: "", style = TextStyle(
                                        fontSize = 12.sp,
                                        color = Color(0xFF051117),
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                VerticalDivider(
                                    thickness = 1.dp,
                                    color = Color(0xFF9D9D9D),
                                    modifier = Modifier.height(12.dp))
                                Text(
                                    text = dataOrderById?.data?.supplementCartId?.supplementSeller?.addressDetails?.address
                                        ?: "", style = TextStyle(
                                        fontSize = 11.sp,
                                        color = Color(0xFF9D9D9D),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                            }

                            Spacer(modifier = Modifier.height(2.dp))

                            Row(
//                            verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)) {

                                var addressLab = "Home"
                                if (dataOrderById?.data?.addressId?.addressLabel == 3) {
                                    addressLab = dataOrderById?.data?.addressId?.remark ?: ""
                                } else if (dataOrderById?.data?.addressId?.addressLabel == 2) {
                                    addressLab = "Work"
                                } else {
                                    addressLab = "Home"
                                }
                                Text(
                                    text = addressLab, style = TextStyle(
                                        fontSize = 12.sp,
                                        color = Color(0xFF051117),
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                VerticalDivider(
                                    thickness = 1.dp,
                                    color = Color(0xFF9D9D9D),
                                    modifier = Modifier.height(12.dp))
                                Text(
                                    text = dataOrderById?.data?.addressId?.address ?: "",
                                    style = TextStyle(
                                        fontSize = 11.sp,
                                        color = Color(0xFF9D9D9D),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                            }
                        }
                    }

                    Divider(
                        thickness = 1.dp,
                        color = Color(0xFFF6F6F6),
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp))

                    Row(
                        modifier = Modifier
                            .padding(
                                top = 6.dp, bottom = 4.dp, start = 20.dp, end = 20.dp
                            )
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "Delivered on", color = Color(0xFF9D9D9D), style = TextStyle(
                                color = Color(0xFF051117),
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                        Spacer(modifier = Modifier.weight(1f))
                        var dateTime = ""
                        var time=""
                        if (dataOrderById?.data?.createdAt != null) {
                            dateTime = convertTimestampToDate(dataOrderById?.data?.createdAt ?: 1727780317886)
                            time = convertTimestampToDateTime(dataOrderById?.data?.createdAt ?: 1727780317886)

                        }
                        Text(
                            text = "${dateTime} | ${time}", color = Color.Black, style = TextStyle(
                                fontSize = 11.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }

                    androidx.compose.material.Divider(
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .fillMaxWidth()
                            .height(4.dp)
                            .background(color = Color(0xFFF6F6F6)))

                    if (dataOrderById?.data?.status == 4) {
                        Log.d("TAG", "OrderDetailScreen: 4")
                        if (dataOrderById?.data?.orderRating!=null && dataOrderById?.data?.deliveryData != null) {
                            if (dataOrderById?.data?.deliveryData?.deliveryBoyId != null) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 10.dp, bottom = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween) {
                                    Column(
                                        verticalArrangement = Arrangement.Center) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(start = 20.dp, end = 20.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween) {
                                            Text(text = stringResource(R.string.order_delivering_by), style = TextStyle(
                                                    fontSize = 14.sp,
                                                    color = Color(0xFF051117),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                            Text(text = stringResource(R.string.arriving_in_5_min), style = TextStyle(
                                                    fontSize = 11.sp,
                                                    color = Color(0xFF051117),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                        }

                                        Spacer(modifier = Modifier.height(8.dp))
                                        Row(modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(start = 20.dp, top = 20.dp, end = 20.dp)) {

                                            AsyncImage(model = if (dataOrderById?.data?.deliveryData?.deliveryBoyId?.profileImage.isNullOrEmpty()) R.drawable.place_holder else dataOrderById?.data?.deliveryData?.deliveryBoyId?.profileImage,
                                                placeholder = painterResource(id = R.drawable.place_holder),
                                                contentDescription = "Image",
                                                contentScale = ContentScale.FillBounds,
                                                modifier = Modifier
                                                    .size(37.dp)
                                                    .clip(
                                                        RoundedCornerShape(8.dp)
                                                    )
                                                    .background(
                                                        color = Color.White,
                                                        shape = RoundedCornerShape(12.dp)
                                                    ))

                                            Spacer(modifier = Modifier.width(8.dp))

                                            Column(
                                                modifier = Modifier.align(Alignment.CenterVertically),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                Text(
                                                    text = dataOrderById?.data?.deliveryData?.deliveryBoyId?.name
                                                        ?: "", style = TextStyle(
                                                        fontSize = 12.sp,
                                                        color = Color(0xFF051117),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                                    Image(
                                                        painter = painterResource(id = R.drawable.rating_star),
                                                        contentDescription = null,
                                                        modifier = Modifier.size(17.dp))
                                                    Text(
                                                        text = dataOrderById?.data?.deliveryData?.deliveryBoyId?.rating?.toString()
                                                            ?: "0", style = TextStyle(
                                                            fontSize = 14.sp,
                                                            color = Color(0xFF1D815D),
                                                            fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                                                }
                                            }

                                            Spacer(modifier = Modifier.weight(1f))
                                            Box(modifier = Modifier
                                                .align(Alignment.CenterVertically)
                                                .width(IntrinsicSize.Min)) {
                                                Row(verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                                                    var rating2 by remember {
                                                        mutableStateOf(
                                                            dataOrderById?.data?.deliveryData?.deliveryBoyRating
                                                                ?: 0)
                                                    }

                                                    if ((dataOrderById?.data?.deliveryData?.deliveryBoyId?.rating?.toDouble()
                                                            ?: 0.0) > 0) {
                                                        Row(
                                                            horizontalArrangement = Arrangement.Start,
                                                            modifier = Modifier) {
                                                            for (i in 1..5) {
                                                                Image(
                                                                    painter = painterResource(
                                                                        id = if (i <= (dataOrderById?.data?.deliveryData?.deliveryBoyRating?.toDouble()
                                                                                ?: 0.0)) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                                                    contentDescription = "rating star",
                                                                    modifier = Modifier.size(15.dp))
                                                                Spacer(modifier = Modifier.width(6.dp))
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                        }

                                    }
                                }

                                androidx.compose.material.Divider(
                                    modifier = Modifier
                                        .padding(top = 10.dp)
                                        .fillMaxWidth()
                                        .height(4.dp)
                                        .background(color = Color(0xFFF6F6F6)))
                            }
                        }

                    } else if (dataOrderById?.data?.status == 5) {
                        Log.d("TAG", "OrderDetailScreen: 5")

                    } else {
                        if (dataOrderById?.data?.deliveryData != null) {
                            if (dataOrderById?.data?.deliveryData?.deliveryBoyId != null) {
                                Row(modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 10.dp, bottom = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween) {
                                    Column(
                                        verticalArrangement = Arrangement.Center) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(start = 20.dp, end = 20.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween) {
                                            Text(
                                                text = stringResource(R.string.order_delivering_by), style = TextStyle(
                                                    fontSize = 14.sp,
                                                    color = Color(0xFF051117),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                            Text(
                                                text = stringResource(R.string.arriving_in_5_min), style = TextStyle(
                                                    fontSize = 11.sp,
                                                    color = Color(0xFF051117),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                        }

                                        Spacer(modifier = Modifier.height(8.dp))
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(
                                                    start = 20.dp, top = 20.dp, end = 20.dp
                                                )) {

                                            AsyncImage(
                                                model = if (dataOrderById?.data?.deliveryData?.deliveryBoyId?.profileImage.isNullOrEmpty()) R.drawable.place_holder else dataOrderById?.data?.deliveryData?.deliveryBoyId?.profileImage,
                                                placeholder = painterResource(id = R.drawable.place_holder),
                                                contentDescription = "Image",
                                                contentScale = ContentScale.FillBounds,
                                                modifier = Modifier
                                                    .size(37.dp)
                                                    .clip(shape = RoundedCornerShape(8.dp))
                                                    .background(
                                                        color = Color.White,
                                                        shape = RoundedCornerShape(12.dp)
                                                    ))

                                            Spacer(modifier = Modifier.width(8.dp))

                                            Column(
                                                modifier = Modifier.align(Alignment.CenterVertically),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                Text(
                                                    text = dataOrderById?.data?.deliveryData?.deliveryBoyId?.name
                                                        ?: "", style = TextStyle(
                                                        fontSize = 12.sp,
                                                        color = Color(0xFF051117),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                                    Image(
                                                        painter = painterResource(id = R.drawable.rating_star),
                                                        contentDescription = null,
                                                        modifier = Modifier.size(17.dp))
                                                    Text(
                                                        text = dataOrderById?.data?.deliveryData?.deliveryBoyRating?.toString()
                                                            ?: "0", style = TextStyle(
                                                            fontSize = 14.sp,
                                                            color = Color(0xFF1D815D),
                                                            fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                                                }
                                            }

                                            Spacer(modifier = Modifier.weight(1f))

                                            Box(
                                                modifier = Modifier
                                                    .align(Alignment.CenterVertically)
                                                    .width(IntrinsicSize.Min)) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                                    Image(
                                                        painter = painterResource(id = R.drawable.chat),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .size(32.dp)
                                                            .clickable {
                                                                /* viewModel.orderByID.value =
                                                                 dataOrderById?.data?._id.toString()
                                                             viewModel.driverID.value =
                                                                 dataOrderById?.data?.deliveryData?.deliveryBoyId?._id.toString()
                                                             navHostController.navigate("chat_screen")*/

                                                                val intent = Intent(
                                                                    context,
                                                                    CheckChatActivity::class.java
                                                                )
                                                                intent.putExtra(
                                                                    "orderID",
                                                                    dataOrderById?.data?._id.toString()
                                                                )
                                                                intent.putExtra(
                                                                    "driverID",
                                                                    dataOrderById?.data?.deliveryData?.deliveryBoyId?._id.toString()
                                                                )

                                                                if (!dataOrderById?.data?.deliveryData?.deliveryBoyId?.profileImage.isNullOrEmpty()) {
                                                                    intent.putExtra(
                                                                        "receiverImage",
                                                                        dataOrderById?.data?.deliveryData?.deliveryBoyId?.profileImage.toString()
                                                                    )
                                                                }
                                                                context?.startActivity(intent)
                                                            }, )

                                                    Image(
                                                        painter = painterResource(id = R.drawable.call_new),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .size(32.dp)
                                                            .clickable {
                                                                val mobie =
                                                                    dataOrderById?.data?.deliveryData?.deliveryBoyId?.mobileNumber
                                                                        ?: ""
                                                                val intent =
                                                                    Intent(Intent.ACTION_DIAL).apply {
                                                                        data =
                                                                            Uri.parse("tel:$mobie")
                                                                    }
                                                                context.startActivity(intent)
                                                            },
                                                    )
                                                }
                                            }
                                        }

                                    }
                                }

                                androidx.compose.material.Divider(
                                    modifier = Modifier
                                        .padding(top = 10.dp)
                                        .fillMaxWidth()
                                        .height(4.dp)
                                        .background(color = Color(0xFFF6F6F6)))
                            }
                        }
                    }

                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = stringResource(R.string.order_items), style = TextStyle(
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        Spacer(modifier = Modifier.height(10.dp))

                        if (dataOrderById?.data?.supplementCartId?.items?.size ?: 0 > 0) {
                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.background(
                                    color = Color(0xFFF8F8F8), shape = RoundedCornerShape(8.dp))) {
                                items(
                                    dataOrderById?.data?.supplementCartId?.items?.size
                                        ?: 0) { order ->
                                    val itemList =
                                        dataOrderById?.data?.supplementCartId?.items?.get(order)
                                    Row(
                                        modifier = Modifier
                                            .padding(top = 12.dp)
                                            .fillMaxWidth()
                                            .height(100.dp)
                                            .background(
                                                color = Color(0xFFF6F6F6),
                                                shape = RoundedCornerShape(8.dp)
                                            ),
                                        verticalAlignment = Alignment.CenterVertically) {

                                        if (itemList?.itemId?.images?.size ?: 0 > 0) {
                                            AsyncImage(
                                                model = if (itemList?.itemId?.images?.get(0)
                                                        .isNullOrEmpty()) R.drawable.supplement else itemList?.itemId?.images?.get(
                                                    0),
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .padding(start = 8.dp)
                                                    .height(72.dp)
                                                    .width(72.dp)
                                                    .clip(RoundedCornerShape(12.dp)),
                                                contentScale = ContentScale.Crop)
                                        } else {
                                            AsyncImage(
                                                model = R.drawable.supplement,
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .padding(start = 8.dp)
                                                    .height(72.dp)
                                                    .width(72.dp)
                                                    .clip(RoundedCornerShape(12.dp)),
                                                contentScale = ContentScale.Crop)
                                        }

                                        Column(modifier = Modifier
                                            .clickable {}
                                            .padding(start = 12.dp)
                                            .weight(1f)) {
                                                Text(
                                                    text = itemList?.itemId?.name ?: "",
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                    color = Color(0xFF333333))

                                                Row {
                                                    Text(
                                                        text = "${itemList?.itemId?.stock?.size ?: 0} Kg",
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                        color = Color(0xFF616161))

                                                    Text(
                                                        text = "|",
                                                        fontSize = 12.sp,
                                                        modifier = Modifier.padding(start = 4.dp),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                        color = Color(0xFF616161))

                                                    Text(
                                                        text = "Qty: ${itemList?.itemId?.stock?.quantity}",
                                                        fontSize = 12.sp,
                                                        modifier = Modifier.padding(start = 4.dp),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                        color = Color(0xFF616161))
                                                }

                                                Row {
                                                    Text(text = "KD ${itemList?.itemId?.stock?.sellingPrice}",
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                        color = Color(0xFF9D9D9D))
                                                    Spacer(modifier = Modifier.width(6.dp))
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Text(text = "KD ${itemList?.itemId?.stock?.mrp}",
                                                            style = TextStyle(
                                                                color = Color(0xFF999999),
                                                                fontSize = 10.sp,
                                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                            modifier = Modifier.padding(top = 0.dp))
                                                        Canvas(modifier = Modifier.matchParentSize()) {
                                                            val textWidth = size.width
                                                            val textHeight = size.height
                                                            drawLine(
                                                                color = Color(0xFF999999),
                                                                start = Offset(0f, textHeight / 2),
                                                                end = Offset(
                                                                    textWidth, textHeight / 2),
                                                                strokeWidth = 1.dp.toPx())
                                                        }
                                                    }
                                                }

                                            }

                                    }
                                }
                            }
                        }

                        if (dataOrderById?.data?.supplementCartId?.bundles?.size ?: 0 > 0) {
                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.background(
                                    color = Color(0xFFF8F8F8), shape = RoundedCornerShape(8.dp))) {
                                items(
                                    dataOrderById?.data?.supplementCartId?.bundles?.size
                                        ?: 0) { order ->
                                    val itemList =
                                        dataOrderById?.data?.supplementCartId?.bundles?.get(order)?.bundleId
                                    Row(
                                        modifier = Modifier
                                            .padding(top = 12.dp)
                                            .fillMaxWidth()
                                            .height(100.dp)
                                            .background(
                                                color = Color(0xFFF6F6F6),
                                                shape = RoundedCornerShape(8.dp)
                                            ),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        if (itemList?.image != null) {
                                            AsyncImage(
                                                model = if (itemList?.image.isNullOrEmpty()) R.drawable.supplement else itemList?.image,
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .padding(start = 8.dp)
                                                    .height(72.dp)
                                                    .width(72.dp)
                                                    .clip(RoundedCornerShape(12.dp)),
                                                contentScale = ContentScale.Crop)
                                        } else {
                                            AsyncImage(
                                                model = R.drawable.supplement,
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .padding(start = 8.dp)
                                                    .height(72.dp)
                                                    .width(72.dp)
                                                    .clip(RoundedCornerShape(12.dp)),
                                                contentScale = ContentScale.Crop)
                                        }

                                        Column(modifier = Modifier
                                            .clickable {}
                                            .padding(start = 12.dp)
                                            .weight(1f)) {
                                            Text(
                                                text = itemList?.name ?: "",
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0xFF333333))

                                            Row(verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                modifier = Modifier.padding(bottom = 12.dp)) {

                                                Image(painter = painterResource(id = R.drawable.products),
                                                    contentDescription = null,
                                                    modifier = Modifier
                                                        .size(18.dp)
                                                        .padding(top = 2.dp))

                                                Text(modifier = Modifier.clickable {},
                                                    text = stringResource(R.string.product),
                                                    style = TextStyle(
                                                        color = Color(0xFF8F8F8F),
                                                        fontSize = 10.sp,
                                                        fontFamily = FontFamily(
                                                            Font(R.font.montserrat_regular))))

                                                Text(modifier = Modifier.clickable {},
                                                    text = itemList?.products?.size.toString()
                                                        ?: "0",
                                                    style = TextStyle(
                                                        color = Color(0xFF333333),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(
                                                            Font(R.font.montserrat_semibold))))

                                            }
                                            Text(text = "KD ${itemList?.price?.toString()}",
                                                style = TextStyle(
                                                    color = Color(0xFF999999),
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                modifier = Modifier)

                                        }
                                    }
                                }

                            }
                        }
                        androidx.compose.material.Divider(
                            modifier = Modifier
                                .padding(top = 10.dp, bottom = 10.dp)
                                .fillMaxWidth()
                                .height(4.dp)
                                .background(color = Color(0xFFF6F6F6)))
                        Text(
                            modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                            text = stringResource(R.string.bill_details),
                            style = TextStyle(
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        Spacer(modifier = Modifier.height(10.dp))

                        Column(modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp, start = 20.dp, end = 20.dp, bottom = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            horizontalAlignment = Alignment.Start) {
                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(text = stringResource(id = R.string.total_amount),
                                    color = Color(0xFF9D9D9D),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    text = "KD ${dataOrderById?.data?.supplementCartId?.amount ?: "0"}",
                                    color = Color(0xFF051117),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = stringResource(R.string.discount), color = Color(0xFF9D9D9D), style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    text = "- KD ${dataOrderById?.data?.discountedAmount ?: "0"}",
                                    color = Color(0xFFEA4335),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(text = stringResource(id = R.string.delivery_fee),
                                    color = Color(0xFF9D9D9D),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                Spacer(modifier = Modifier.weight(1f))
                                Text(text = "KD ${dataOrderById?.data?.deliveryAmount ?: "0"}",
                                    color = Color(0xFF051117),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = stringResource(R.string.loyalty_fee_point),
                                    color = Color(0xFF9D9D9D),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    text = "KD 0", color = Color(0xFF051117), style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                            }

                            androidx.compose.material.Divider(
                                modifier = Modifier
                                    .padding(top = 10.dp, bottom = 10.dp)
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(color = Color(0xFFF6F6F6)))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)) {

                                Text(
                                    text = stringResource(R.string.paid_amount),
                                    color = Color(0xFF9D9D9D),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    text = "KD ${dataOrderById?.data?.totalAmount ?: 0}",
                                    color = Color(0xFF051117),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                            }

                             if (dataOrderById?.data?.orderRating != null) {
                                 Divider(
                                     modifier = Modifier.padding(top = 10.dp, bottom = 10.dp),
                                     thickness = 4.dp,
                                     color = Color(0xFFF6F6F6))

                                 Text(text = stringResource(R.string.your_ratings), color = Color(0xFF333333), style = TextStyle(
                                         fontSize = 14.sp,
                                         fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                 Text(
                                     text = stringResource(R.string.supplement_rating),
                                     color = Color(0xFF333333),
                                     style = TextStyle(
                                         fontSize = 12.sp,
                                         fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                 LazyColumn(
                                     contentPadding = PaddingValues(),
                                     verticalArrangement = Arrangement.spacedBy(8.dp))
                                 {
                                     items(dataOrderById?.data?.orderRating?.itemRatings?.size ?: 0) { index ->
                                         val ratingData = dataOrderById?.data?.orderRating?.itemRatings?.get(index)
                                         Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                             Text(
                                                 text = ratingData?.itemId?.name ?: "",
                                                 fontSize = 12.sp,
                                                 color = Color(0xFF9D9D9D),
                                                 style = TextStyle(
                                                     fontFamily = FontFamily(
                                                         Font(R.font.montserrat_regular))))

                                             Spacer(modifier = Modifier.width(12.dp))
                                             var rating2 by remember {
                                                 mutableStateOf(
                                                     ratingData?.rating ?: 0) }

                                             if (rating2 > 0) {
                                                 Row(
                                                     horizontalArrangement = Arrangement.Start,
                                                     modifier = Modifier) {
                                                     for (i in 1..5) {
                                                         Image(
                                                             painter = painterResource(id = if (i <= rating2) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                                             contentDescription = "rating star",
                                                             modifier = Modifier.size(15.dp))
                                                         Spacer(modifier = Modifier.width(6.dp))
                                                     }
                                                 }
                                             }
                                         }
                                     }
                                 }

                                 Divider(modifier = Modifier.padding(),
                                     thickness = 1.dp,
                                     color = Color(0xFFF6F6F6))

                                 Text(text = stringResource(R.string.seller_rating),
                                     fontSize = 12.sp,
                                     color = Color(0xFF333333),
                                     style = TextStyle(
                                         fontFamily = FontFamily(
                                             Font(R.font.montserrat_semibold))))

                                 var rating2 by remember {
                                     mutableStateOf(
                                         dataOrderById?.data?.orderRating?.sellerRating ?: 0)
                                 }

                                 if (rating2 > 0) {
                                     Row(
                                         horizontalArrangement = Arrangement.Start,
                                         modifier = Modifier) {
                                         for (i in 1..5) {
                                             Image(
                                                 painter = painterResource(id = if (i <= rating2) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                                 contentDescription = "rating star",
                                                 modifier = Modifier.size(15.dp))
                                             Spacer(modifier = Modifier.width(6.dp))
                                         }
                                     }
                                 }
                             }

                             if (dataOrderById?.data?.status == 4) {
                                 if (dataOrderById?.data?.orderRating?.sellerRating == null) {
                                     Spacer(modifier = Modifier.height(8.dp))
                                     Button(
                                         onClick = {
                                             viewModel.orderByID.value = dataOrderById?.data?._id.toString()
                                             viewModel.restID.value = dataOrderById?.data?.supplementCartId?.supplementSeller?._id.toString()
                                             navHostController.navigate("supplement_rate_orders")
                                         },
                                         modifier = Modifier
                                             .padding(bottom = 16.dp)
                                             .fillMaxWidth(),
                                         shape = RoundedCornerShape(50),
                                         colors = ButtonDefaults.buttonColors(
                                             containerColor = Color(0XFF33BD8C)),

                                         contentPadding = PaddingValues(10.dp)) {

                                         Text(text = stringResource(id = R.string.rate_order),
                                             color = Color.White,
                                             modifier = Modifier.padding(vertical = 5.dp),
                                             fontSize = 14.sp,
                                             fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                     }
                                 }
                             } else {

                             }
                        }
                    }
                }
            }
        }
    }
}
