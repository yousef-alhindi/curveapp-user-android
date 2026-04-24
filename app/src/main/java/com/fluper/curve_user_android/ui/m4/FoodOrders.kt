package com.fluper.curve_user_android.ui.m4

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.CancelOrderRequest
import com.fluper.curve_user_android.ui.AnimatedShimmerOrderss
import com.fluper.curve_user_android.ui.dialog.CommonUtils.convertTimestampToDate
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.dottedLine
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.rememberCameraPositionState
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.ui.unit.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodOrders(
    navHostController: NavHostController,
    viewModel: M1ViewModel,
    context: Activity,
    selectedTypeOrder: String
) {

    val orderAllDataList by viewModel.getAllOrdersResponse.observeAsState()
    val cancelOrderResponse by viewModel.cancelOrderResponse.observeAsState()
    val cancelOrder by viewModel.cancelOrderResponse.observeAsState()


    var isActive by remember { mutableStateOf(true) }


    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context)
        viewModel.getAllOrdersAppi(
            SharedPreference.get(context).userID,
            selectedTypeOrder,
            SharedPreference.get(context).accessToken
        )
    }

    if (cancelOrderResponse != null) {
        CustomLoader.showLoader(context)
        viewModel.getAllOrdersAppi(
            SharedPreference.get(context).userID,
            "all",
            SharedPreference.get(context).accessToken
        )
    }

    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    val orderTypes = listOf(
        "Change of Mind",
        "Delayed Delivery",
        "Order Mistake",
        "Delivery Issues",
        "Budget Constraints",
        "Wrong Restaurant",
        "Other"
    )
    val selectedOrderType = remember { mutableStateOf("Change of Mind") }
    var label by remember { mutableStateOf("") }

    /* var refreshing by remember { mutableStateOf(false) }
     LaunchedEffect(refreshing) {
         if (refreshing) {
             delay(2000)
             refreshing = false
             viewModel.getAllOrdersAppi(
                 SharedPreference.get(context).userID,
                 "all",
                 SharedPreference.get(context).accessToken)
         }
     }*/

    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
            viewModel.getAllOrdersAppi(
                SharedPreference.get(context).userID,
                "all",
                SharedPreference.get(context).accessToken
            )
        }
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                showBottomSheet = false
            },
            dragHandle = {},
            sheetState = sheetState,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(500.dp)
                    .background(
                        Color.White, shape = RoundedCornerShape(
                            topStart = 19.dp, topEnd = 19.dp
                        )
                    )
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .background(
                                color = Color(0xFFF7F7F7)
                            )
                    ) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(start = 16.dp, top = 16.dp)
                                .size(18.dp)
                        ) {
                            Image(
                                painter = painterResource(
                                    id = R.drawable.back
                                ),
                                contentDescription = "Back Button",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clickable {
                                        showBottomSheet = false
                                    },
                            )
                        }

                        Text(
                            text = stringResource(R.string.cancel_reason),
                            fontSize = 14.sp,
                            color = Color(0xFF333333),
                            textAlign = TextAlign.Center,
                            fontFamily = FontFamily(
                                Font(R.font.montserrat_semibold)
                            ),
                            modifier = Modifier
                                .align(
                                    Alignment.Center
                                )
                                .fillMaxWidth()
                                .padding(bottom = 8.dp)
                        )
                    }

                    Column(
                        modifier = Modifier.padding(
                            16.dp
                        )
                    ) {

                        orderTypes.forEach { orderType ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedOrderType.value = orderType
                                    }
                                    .padding(vertical = 4.dp)) {
                                Image(
                                    painter = painterResource(
                                        id = if (selectedOrderType.value == orderType) R.drawable.radio_btn_active
                                        else R.drawable.radio_btn_inactive
                                    ),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )

                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = orderType,
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    color = Color(0xFF333333)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }


                    if (selectedOrderType.value == "Other") {
                        TextField(
                            value = label,
                            onValueChange = { label = it },
                            modifier = Modifier
                                .padding(start = 20.dp, end = 20.dp)
                                .fillMaxWidth()
                                .wrapContentHeight(),
                            placeholder = {
                                Text(
                                    "Enter Reason",
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    fontSize = 12.sp,
                                    color = colorResource(id = R.color.gray_9D9D9D),
                                )
                            },

                            textStyle = TextStyle(
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                fontSize = 12.sp,
                                color = colorResource(id = R.color.text_black)
                            ),

                            shape = RoundedCornerShape(10.dp),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color(0xFFF6F6F6),
                                unfocusedContainerColor = Color(0xFFF6F6F6),
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                imeAction = ImeAction.Done
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            showCancelOrder(context, viewModel, selectedOrderType.value)/* val model = CancelOrderRequest(selectedOrderType.value)
                        CustomLoader.showLoader(context)
                        viewModel.cancelOrderResponse("66f251c232cd29d067303bb2",SharedPreference.get(context).accessToken,model)*/
                            showBottomSheet = false
                        },
                        modifier = Modifier
                            .padding(
                                bottom =  WindowInsets.navigationBars
                                    .asPaddingValues()
                                    .calculateBottomPadding()
                                    .takeIf { it > 0.dp } ?: 16.dp, start = 20.dp, end = 20.dp
                            )
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0XFF33BD8C)
                        ),

                        contentPadding = PaddingValues(10.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.submit),
                            color = Color.White,
                            modifier = Modifier.padding(vertical = 5.dp),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_medium))
                        )
                    }
                }
            }
        }
    }
    val isLoading = orderAllDataList?.data == null || orderAllDataList?.data.isNullOrEmpty()

    if (isLoading) {
        Column {
            repeat(5) {
                AnimatedShimmerOrderss()
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(bottom = 90.dp)
        )
        {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            )
            {

                if (orderAllDataList?.data.isNullOrEmpty()) {
                    Text(
                        text = stringResource(R.string.no_orders_found),
                        fontSize = 14.sp,
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        modifier = Modifier.align(Alignment.Center)
                    )
                } else {

                    SwipeRefresh(
                        state = rememberSwipeRefreshState(isRefreshing),
                        onRefresh = {
                            isRefreshing = true
                            refreshStatus = true
                        },
                        indicator = { state, trigger ->
                            SwipeRefreshIndicator(
                                state = state,
                                refreshTriggerDistance = trigger,
                                contentColor = colorResource(id = R.color.green)
                            )
                        }) {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(color = Color.White)
                                .padding(top = 10.dp)
                                .heightIn(max = 3000.dp)
                        )
                        {
                            items(orderAllDataList?.data?.size ?: 0) { item ->
                                val orderList = orderAllDataList?.data?.get(item)
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(
                                            start = 16.dp, end = 16.dp, top = 10.dp, bottom = 10.dp
                                        )
                                )
                                {
                                    if (orderList?.status == 1 || orderList?.status == 2 || orderList?.status == 3) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(117.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(Color.Gray)
                                        ) {
                                            val cameraPositionState = rememberCameraPositionState {
                                                position =
                                                    com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(
                                                        LatLng(
                                                            BottomNavigationActivity.lat,
                                                            BottomNavigationActivity.lng
                                                        ), 15f
                                                    )
                                            }
                                            GoogleMap(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(117.dp),
                                                cameraPositionState = cameraPositionState,
                                                properties = MapProperties(isMyLocationEnabled = false)
                                            )

                                            Button(
                                                onClick = {
                                                    viewModel.orderByID.value =
                                                        orderList?._id.toString()
                                                    viewModel.homeAddress.value =
                                                        orderList?.addressId?.location?.coordinates
                                                            ?: listOf(0.0)
                                                    viewModel.deliveryAddress.value =
                                                        orderList?.restaurant?.location?.coordinates
                                                            ?: listOf(0.0)
                                                    navHostController.navigate("track_order_map")
                                                },
                                                modifier = Modifier.align(Alignment.BottomEnd),
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = Color(0xFF33BD8C)
                                                ),
                                                shape = RoundedCornerShape(20.dp)
                                            ) {
                                                Image(
                                                    painter = painterResource(id = R.drawable.navigation),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp),
                                                    colorFilter = ColorFilter.tint(color = Color.White)
                                                )

                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text(
                                                    text = stringResource(R.string.track),
                                                    color = Color.White,
                                                    style = TextStyle(
                                                        fontSize = 14.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                    )
                                                )
                                            }
                                        }
                                        Column {
                                            Text(
                                                text = orderList?.restaurant?.resName ?: "",
                                                fontSize = 14.sp,
                                                modifier = Modifier.padding(top = 8.dp),
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                            )

                                            Row(
                                                modifier = Modifier
                                                    .padding(top = 6.dp, bottom = 10.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Text(
                                                    text = stringResource(R.string.order_scheduled),
                                                    color = Color(0xFF051117),
                                                    style = TextStyle(
                                                        color = Color(0xFF051117),
                                                        fontSize = 16.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )

                                                Spacer(modifier = Modifier.weight(1f))
                                                Text(
                                                    text = "KD ${orderList?.totalAmount.toString()}",
                                                    color = Color(0xFF051117),
                                                    style = TextStyle(
                                                        fontSize = 16.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )
                                            }

                                            var dateTime = ""
                                            if (orderList?.createdAt != null) {
                                                dateTime =
                                                    convertTimestampToDate(orderList.createdAt)
                                            }

                                            Text(
                                                text = dateTime,
                                                color = Color(0xFF9D9D9D),
                                                modifier = Modifier.padding(bottom = 10.dp),
                                                fontSize = 12.sp,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                            )

                                            Row(
                                                modifier = Modifier
                                                    .padding(top = 0.dp, bottom = 10.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Text(
                                                    text = stringResource(R.string.order_id),
                                                    color = Color(0xFF051117),
                                                    modifier = Modifier.padding(bottom = 10.dp),
                                                    fontSize = 14.sp,
                                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                                )

                                                Text(
                                                    text = "#${orderList?.orderId ?: ""}",
                                                    color = Color(0xFF051117),
                                                    modifier = Modifier.padding(bottom = 10.dp),
                                                    fontSize = 12.sp,
                                                    style = TextStyle(
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )

                                            }

                                            var isActive by remember { mutableStateOf(true) }

                                            isActive = orderList?.active ?: true

                                            if (isActive == false) {
                                                Text(
                                                    text = stringResource(R.string.restaurant_is_not_accepting_order_today),
                                                    color = Color(0xFF33BD8C),
                                                    modifier = Modifier.padding(
                                                        bottom = 10.dp,
                                                        top = 8.dp
                                                    ),
                                                    fontSize = 12.sp,
                                                    style = TextStyle(
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )
                                            }
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.Absolute.Center
                                            ) {
                                                Box(modifier = Modifier.fillMaxWidth()) {
                                                    Image(
                                                        painter = painterResource(id = if (orderList?.status == 1) R.drawable.stage_one_q else if (orderList?.status == 2) R.drawable.stage_two_w else if (orderList?.status == 3) R.drawable.stage_three_e else R.drawable.stage_four_r),
                                                        contentDescription = null
                                                    )
                                                }
                                            }
                                            Spacer(modifier = Modifier.height(10.dp))
                                            dottedLine()
                                            Spacer(modifier = Modifier.height(10.dp))

                                            Row(
                                                modifier = Modifier
                                                    .padding(bottom = 10.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Spacer(modifier = Modifier.weight(1f))
                                                androidx.compose.material3.Button(
                                                    onClick = {
                                                        viewModel.orderByID.value =
                                                            orderList?._id.toString()
                                                        showBottomSheet = true
                                                    },
                                                    modifier = Modifier,
                                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                        containerColor = Color(0xFFEEEEEE)
                                                    )
                                                ) {
                                                    Text(
                                                        text = stringResource(R.string.cancel_order),
                                                        textAlign = TextAlign.Center,
                                                        style = TextStyle(
                                                            platformStyle = PlatformTextStyle(
                                                                includeFontPadding = false
                                                            )
                                                        ),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                        fontSize = 12.sp,
                                                        color = Color(0xFF33BD8C)
                                                    )
                                                }

                                                androidx.compose.material3.Button(
                                                    onClick = {
                                                        viewModel.orderByID.value =
                                                            orderList._id.toString()
                                                        navHostController.navigate("order_details")
                                                    },
                                                    modifier = Modifier
                                                        .width(120.dp)
                                                        .height(40.dp),
                                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                        containerColor = Color(0xFFEEEEEE)
                                                    )
                                                ) {
                                                    Text(
                                                        text = stringResource(R.string.view_order),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                        fontSize = 12.sp,
                                                        color = Color.Black
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    if (orderList?.status == 5) {
                                        Column() {
                                            Divider(
                                                thickness = 1.dp, color = Color(0xFFF6F6F6)
                                            )
                                            Spacer(modifier = Modifier.height(10.dp))

                                            Text(
                                                text = stringResource(R.string.cancelled),
                                                color = Color(0xFFEA4335),
                                                style = TextStyle(
                                                    color = Color(0xFFEA4335),
                                                    fontSize = 16.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                )
                                            )

                                            Row(
                                                modifier = Modifier
                                                    .padding(top = 6.dp, bottom = 4.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Text(
                                                    text = orderList.restaurant.resName ?: "",
                                                    color = Color(0xFF051117),
                                                    style = TextStyle(
                                                        color = Color(0xFF051117),
                                                        fontSize = 14.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )

                                                Spacer(modifier = Modifier.weight(1f))

                                                val totalItemCount =
                                                    orderList.restaurentCartId.items.size ?: 0
                                                Text(
                                                    text = stringResource(
                                                        R.string.total_items,
                                                        totalItemCount
                                                    ),
                                                    color = Color(0xFF9D9D9D),
                                                    style = TextStyle(
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                    )
                                                )
                                            }

                                            Row(
                                                modifier = Modifier
                                                    .padding(top = 6.dp, bottom = 10.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                var dateTime = ""
                                                if (orderList?.createdAt != null) {
                                                    dateTime =
                                                        convertTimestampToDate(orderList.createdAt)
                                                }
                                                Text(
                                                    text = dateTime,
                                                    color = Color(0xFF9D9D9D),
                                                    style = TextStyle(
                                                        color = Color(0xFF9D9D9D),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                    )
                                                )

                                                Spacer(modifier = Modifier.weight(1f))
                                                Text(
                                                    text = "KD ${orderList?.totalAmount.toString()}",
                                                    color = Color(0xFF051117),
                                                    style = TextStyle(
                                                        fontSize = 16.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )
                                            }

                                            Row(
                                                modifier = Modifier
                                                    .padding(top = 0.dp, bottom = 10.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Text(
                                                    text = stringResource(R.string.order_id),
                                                    color = Color(0xFF051117),
                                                    modifier = Modifier.padding(bottom = 10.dp),
                                                    fontSize = 14.sp,
                                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                                )

                                                Text(
                                                    text = "#${orderList?.orderId ?: ""}",
                                                    color = Color(0xFF051117),
                                                    modifier = Modifier.padding(bottom = 10.dp),
                                                    fontSize = 12.sp,
                                                    style = TextStyle(
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )

                                            }


                                            Divider(
                                                thickness = 1.dp, color = Color(0xFFF6F6F6)
                                            )

                                            Spacer(modifier = Modifier.height(10.dp))

                                            Row(
                                                modifier = Modifier
                                                    .padding(bottom = 10.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Spacer(modifier = Modifier.weight(1f))/* androidx.compose.material3.Button(
                                    onClick = {
                                        // Handle rate order action
                                        navHostController.navigate("rate_order")
                                    },
                                    modifier = Modifier
                                        .width(120.dp)
                                        .height(40.dp),
                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFEEEEEE))) {
                                    Text(
                                        text = "Rate Order",
                                        textAlign = TextAlign.Center,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 12.sp,
                                        color = Color(0xFF33BD8C))
                                }*/

                                                androidx.compose.material3.Button(
                                                    onClick = {
                                                        viewModel.orderByID.value =
                                                            orderList?._id.toString()
                                                        navHostController.navigate("order_details")
                                                    },
                                                    modifier = Modifier
                                                        .width(120.dp)
                                                        .height(40.dp),
                                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                        containerColor = Color(0xFFEEEEEE)
                                                    )
                                                ) {
                                                    Text(
                                                        text = stringResource(R.string.view_order),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                        fontSize = 12.sp,
                                                        color = Color.Black
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    if (orderList?.status == 4) {
                                        Column() {
                                            Divider(
                                                thickness = 1.dp, color = Color(0xFFF6F6F6)
                                            )
                                            Spacer(modifier = Modifier.height(10.dp))

                                            Text(
                                                text = stringResource(R.string.completed),
                                                color = Color(0xFF333333),
                                                style = TextStyle(
                                                    color = Color(0xFFEA4335),
                                                    fontSize = 16.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                )
                                            )

                                            Row(
                                                modifier = Modifier
                                                    .padding(top = 6.dp, bottom = 4.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Text(
                                                    text = orderList.restaurant.resName ?: "",
                                                    color = Color(0xFF051117),
                                                    style = TextStyle(
                                                        color = Color(0xFF051117),
                                                        fontSize = 14.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )

                                                Spacer(modifier = Modifier.weight(1f))

                                                val totalItemCount =
                                                    orderList.restaurentCartId.items.size ?: 0
                                                Text(
                                                    text = stringResource(
                                                        R.string.total_items,
                                                        totalItemCount
                                                    ),
                                                    color = Color(0xFF9D9D9D),
                                                    style = TextStyle(
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                    )
                                                )
                                            }

                                            Row(
                                                modifier = Modifier
                                                    .padding(top = 6.dp, bottom = 10.dp)
                                                    .fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                var dateTime = ""
                                                if (orderList?.createdAt != null) {
                                                    dateTime =
                                                        convertTimestampToDate(orderList.createdAt)
                                                }
                                                Text(
                                                    text = dateTime,
                                                    color = Color(0xFF9D9D9D),
                                                    style = TextStyle(
                                                        color = Color(0xFF9D9D9D),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                    )
                                                )

                                                Spacer(modifier = Modifier.weight(1f))
                                                Text(
                                                    text = "KD ${orderList?.totalAmount.toString()}",
                                                    color = Color(0xFF051117),
                                                    style = TextStyle(
                                                        fontSize = 16.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                                    )
                                                )
                                            }


                                            Divider(
                                                thickness = 1.dp, color = Color(0xFFF6F6F6)
                                            )

                                            Spacer(modifier = Modifier.height(10.dp))

                                            Row(
                                                modifier = Modifier
                                                    .padding(bottom = 10.dp)
                                                    .fillMaxWidth(),
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            )
                                            {

                                                var rating2 by remember {
                                                    mutableStateOf(
                                                        orderList.rating?.star ?: 0
                                                    )
                                                }

                                                if (rating2 > 0) {
                                                    Row(
                                                        horizontalArrangement = Arrangement.Start,
                                                        modifier = Modifier
                                                    ) {
                                                        for (i in 1..5) {
                                                            Image(
                                                                painter = painterResource(id = if (i <= rating2) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                                                contentDescription = "rating star",
                                                                modifier = Modifier.size(15.dp)
                                                            )
                                                            Spacer(modifier = Modifier.width(6.dp))
                                                        }
                                                    }
                                                }
                                                Spacer(modifier = Modifier.weight(1f))

                                                if (orderList.rating?.star == null) {
                                                    androidx.compose.material3.Button(
                                                        onClick = {
                                                            viewModel.orderByID.value =
                                                                orderList._id.toString()
                                                            viewModel.restID.value =
                                                                orderList.restaurentCartId?.restId.toString()
                                                            navHostController.navigate("rate_order")
                                                        },
                                                        modifier = Modifier
                                                            .width(120.dp)
                                                            .height(40.dp),
                                                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                            containerColor = Color(0xFFEEEEEE)
                                                        )
                                                    ) {
                                                        Text(
                                                            text = stringResource(R.string.rate_order),
                                                            textAlign = TextAlign.Center,
                                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                            fontSize = 12.sp,
                                                            color = Color(0xFF33BD8C)
                                                        )
                                                    }
                                                }

                                                androidx.compose.material3.Button(
                                                    onClick = {
                                                        viewModel.orderByID.value =
                                                            orderList._id.toString()
                                                        navHostController.navigate("order_details")
                                                    },
                                                    modifier = Modifier
                                                        .width(120.dp)
                                                        .height(40.dp),
                                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                        containerColor = Color(0xFFEEEEEE)
                                                    )
                                                ) {
                                                    Text(
                                                        text = "View Order",
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                        fontSize = 12.sp,
                                                        color = Color.Black
                                                    )
                                                }
                                            }
                                        }
                                    }

                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(50.dp))
            }
        }
    }
}

@SuppressLint("MissingInflatedId")
fun showCancelOrder(context: Context, viewModel: M1ViewModel, selectedTypeOrder: String) {
    val dialog = android.app.AlertDialog.Builder(context).create() // Use the passed context
    val v = LayoutInflater.from(context).inflate(R.layout.logout_popup, null)

    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
        setCancelable(false)

        val btnCancel = v.findViewById<AppCompatButton>(R.id.cancel)
        val btnAccept = v.findViewById<AppCompatButton>(R.id.accept)
        val heading = v.findViewById<TextView>(R.id.timeoutHeading)
        val image = v.findViewById<ImageView>(R.id.textView3)
        image.setImageDrawable(context.getDrawable(R.drawable.order_cance))
        heading.setText(context.getString(R.string.are_you_sure_you_want_to_cancel_the_order))

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnAccept.setOnClickListener {
            val activityContext = context as? Activity
            activityContext?.let {
                val model = CancelOrderRequest(selectedTypeOrder)
                CustomLoader.showLoader(context)
                viewModel.cancelOrderResponse(
                    viewModel.orderByID.value, SharedPreference.get(context).accessToken, model
                )
                dialog.dismiss()
            }
        }
    }.show()
}


