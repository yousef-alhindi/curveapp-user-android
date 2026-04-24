package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.RenewOrderRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.dottedLine
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState

@Composable
fun PastScreen(navHostController: NavHostController, viewModel: FoodPackageViewModel,orderViewModel: M1ViewModel,context:Activity) {
    val pastResponse by viewModel.getPastOrderResponse.observeAsState()
    val renewOrder by viewModel.renewOrderResponse.observeAsState()

    Log.d("TAG", "PastScreen:Pst $pastResponse ")

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        viewModel.getPastOrders(SharedPreference.get(context).accessToken,SharedPreference.get(context).userID)
    }

    if(renewOrder?.success==true){
        renewOrder?.success=false

        if(renewOrder?.data?.restaurants!=null){
            viewModel.adminPackageId.value = renewOrder?.data?.packageId?:""
            viewModel.totalAmountPackage.value = renewOrder?.data?.totalAmount.toString()?:""
            navHostController.navigate("admin_package_cart_screen")
        }else {
            viewModel.totalAmountPackage.value = renewOrder?.data?.amount.toString() ?: ""
            (context as BottomNavigationActivity).restaurantPackageId = renewOrder?.data?.restId ?: ""
            navHostController.navigate("package_cart_screen")
        }
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {

        var isRefreshing by remember { mutableStateOf(false) }
        var refreshStatus by remember { mutableStateOf(false) }

        if (refreshStatus) {
            LaunchedEffect(Unit) {
                kotlinx.coroutines.delay(2000)
                isRefreshing = false
                viewModel.getPastOrders(SharedPreference.get(context).accessToken,SharedPreference.get(context).userID)
            }
        }


        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(bottom = 90.dp)) {
            Box(modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)) {

                if (pastResponse?.data.isNullOrEmpty()) {
                    Text(
                        text = stringResource(R.string.no_package_found),
                        fontSize = 14.sp,
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        modifier = Modifier.align(Alignment.Center))
                } else {
                    SwipeRefresh(state = rememberSwipeRefreshState(isRefreshing), onRefresh = {
                        isRefreshing = true
                        refreshStatus = true
                    }, indicator = { state, trigger ->
                        SwipeRefreshIndicator(
                            state = state,
                            refreshTriggerDistance = trigger,
                            contentColor = colorResource(id = R.color.green))
                    })
                    {
                        LazyColumn(modifier = Modifier
                            .fillMaxSize()
                            .background(color = Color.White),
                            verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(pastResponse?.data?.size?:0) { index ->
                                val pastData = pastResponse?.data?.get(index)
                                Column(modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 16.dp, end = 16.dp))
                                {

                                    var resName =""
                                    var planName =""
                                    if(pastData?.category.equals("restaurantPackage")){
                                        resName =pastData?.restaurentCartId?.restId?.resName?:""
                                        planName =pastData?.restaurentCartId?.packageId?.name?:""
                                    }else{
                                        resName = "${pastData?.restaurants?.size.toString()} Restaurants"
                                        planName=pastData?.cartId?.packageId?.name?:""
                                    }

                                    val migrate = pastData?.isMigrate
                                    var migrateName =""
                                    if(migrate==true){
                                        migrateName="Migrate"
                                    }else{
                                        migrateName=""
                                    }
//                                  
                                    Row(modifier = Modifier
                                        .padding(top = 6.dp, bottom = 10.dp)
                                        .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                      
                                        Column {
                                            Row {
                                                Text(
                                                    text = resName,
                                                    fontSize = 14.sp,
                                                    modifier = Modifier.padding(top = 8.dp),
                                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                                Spacer(modifier = Modifier.width(4.dp))

                                                if (pastData?.isMigrate == true) {
                                                    Text(
                                                        text = "($migrateName)",
                                                        fontSize = 14.sp,
                                                        color = Color(0xFF33BD8C),
                                                        modifier = Modifier.padding(top = 8.dp),
                                                        style = TextStyle(
                                                            fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                                }
                                            }

                                            Text(
                                                text = planName?:"",
                                                color = Color(0xFF051117),
                                                style = TextStyle(
                                                    color = Color(0xFF051117),
                                                    fontSize = 16.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                        }

                                        Spacer(modifier = Modifier.weight(1f))

                                        Column(modifier = Modifier
                                            .width(79.dp)
                                            .height(46.dp)
                                            .background(
                                                color = Color(0xFFE7FFE5),
                                                shape = RoundedCornerShape(8.dp)
                                            ),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.SpaceAround) {

                                            var startDate =""
                                            if(pastData?.category.equals("restaurantPackage")){
                                                startDate = CommonUtils.convertTimestampToDate(pastData?.startDate?:1733164200000)
                                            }else{
                                                startDate = CommonUtils.convertTimestampToDate(pastData?.restaurants?.get(0)?.startDate?:1733164200000)
                                            }

                                            Text(
                                                text = stringResource(R.string.completed),
                                                color = Color(0xFF0C8D02),
                                                style = TextStyle(
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                            Text(
                                                text = startDate?:"",
                                                color = Color(0xFF333333),
                                                style = TextStyle(
                                                    fontSize = 8.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                                        }
                                    }

                                    Row(
                                        modifier = Modifier
                                            .padding(top = 6.dp, bottom = 10.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        Text(
                                            text = "KD ${pastData?.totalAmount?:"0"}", color = Color(0xFF051117), style = TextStyle(
                                                color = Color(0xFF051117),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                        Spacer(modifier = Modifier.weight(1f))
                                        Image(
                                            painter = painterResource(id = R.drawable.calender_black_small),
                                            contentDescription = null,
                                            modifier = Modifier.size(10.dp))

                                        var durationName =""
                                        if(pastData?.restaurentCartId?.duration?.equals(CommonUtils.DURATION.WEEKLY.type) == true){
                                            durationName = "Weekly"
                                        }else{
                                            durationName ="Monthly"
                                        }

                                        Text(text = durationName,
                                            modifier = Modifier,
                                            style = TextStyle(color = Color(0xFF333333), fontSize = 10.sp),
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                    }

                                    Spacer(modifier = Modifier.height(2.dp))

                                    Row(
                                        modifier = Modifier
                                            .padding(top = 0.dp, bottom = 10.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            text = stringResource(R.string.order_id),
                                            color = Color(0xFF051117),
                                            modifier = Modifier.padding(bottom = 10.dp),
                                            fontSize = 14.sp,
                                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                        Text(
                                            text ="#${pastData?.orderId?:""}",
                                            color = Color(0xFF051117),
                                            modifier = Modifier.padding(bottom = 10.dp),
                                            fontSize = 12.sp,
                                            style = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                    }


                                    Spacer(modifier = Modifier.height(10.dp))
                                    dottedLine()
                                    Spacer(modifier = Modifier.height(10.dp))

                                    Row(
                                        modifier = Modifier
                                            .padding(bottom = 10.dp)
                                            .fillMaxWidth(),

                                        horizontalArrangement = Arrangement.End)
                                    {

                                            Text(text = stringResource(R.string.renew),
                                                modifier = Modifier
                                                    .background(
                                                        color = Color(0xFFEEEEEE),
                                                        shape = RoundedCornerShape(16.dp)
                                                    )
                                                    .padding(8.dp)
                                                    .clickable {
                                                        if (pastData?.isMigrate == true) {

                                                        } else {
                                                            val model =
                                                                RenewOrderRequest(pastData?._id.toString())
                                                            CustomLoader.showLoader(context)
                                                            viewModel.renewOrder(
                                                                SharedPreference.get(
                                                                    context
                                                                ).accessToken, model
                                                            )
                                                        }
                                                    },
                                                textAlign = TextAlign.Center,
                                                style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                fontSize = 12.sp,
                                                color = Color(0xFFEA4335))

                                        Spacer(modifier = Modifier.width(8.dp))


                                            var rateName =""
                                            if(pastData?.rating!=null && pastData?.rating?.size?:0>0){
                                                rateName ="View Rate"
                                            }else{
                                                rateName = "Rate Order"
                                            }
                                            Text(
                                                text = rateName,
                                                modifier = Modifier
                                                    .background(
                                                        color = Color(0xFFEEEEEE),
                                                        shape = RoundedCornerShape(16.dp)
                                                    )
                                                    .padding(8.dp)
                                                    .clickable {
                                                        if (pastData?.isMigrate == true) {

                                                        } else {
                                                            viewModel.packageOrderID.value =
                                                                pastData?._id.toString()
                                                            viewModel.restId.value =
                                                                pastData?.restaurentCartId?.restId?._id.toString()

                                                            if (pastData?.category.equals("restaurantPackage")) {
                                                                if (pastData?.rating != null && pastData?.rating?.size ?: 0 > 0) {
                                                                    navHostController.navigate("view_rate_orders")
                                                                } else {
                                                                    viewModel.ratingObject =
                                                                        pastData
                                                                    navHostController.navigate("package_restaurants_rate_orders")
                                                                }
                                                            } else {
                                                                if (pastData?.rating != null && pastData?.rating?.size ?: 0 > 0) {
                                                                    navHostController.navigate("view_rate_orders")
                                                                } else {
                                                                    viewModel.ratingObject =
                                                                        pastData
                                                                    navHostController.navigate("package_rate_orders")
                                                                }
                                                            }
                                                        }
                                                    },
                                                textAlign = TextAlign.Center,
                                                style = TextStyle(
                                                    platformStyle = PlatformTextStyle(
                                                        includeFontPadding = false)),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                fontSize = 12.sp,
                                                color = Color(0xFF33BD8C))
                                        Spacer(modifier = Modifier.width(8.dp))

                                            var viewName =""
                                            if(pastData?.category.equals("restaurantPackage")){
                                                viewName = "View Details"
                                            }else{
                                                viewName = "View Restaurants"
                                            }

                                            Text(text = viewName,
                                                modifier = Modifier
                                                    .background(
                                                        color = Color(0xFFEEEEEE),
                                                        shape = RoundedCornerShape(16.dp)
                                                    )
                                                    .padding(8.dp)
                                                    .clickable {
                                                        viewModel.isMigrate.value =
                                                            pastData?.isMigrate ?: false
                                                        viewModel.pastActive.value = "past"
                                                        if (pastData?.category.equals("restaurantPackage")) {
                                                            viewModel.packageOrderID.value =
                                                                pastData?._id.toString()
                                                            viewModel.restId.value =
                                                                pastData?.restaurentCartId?.restId?._id.toString()
                                                            navHostController.navigate("package_view_orders_details")
                                                        } else {
                                                            viewModel.packageOrderID.value =
                                                                pastData?._id.toString()
                                                            viewModel.adminAllRestaurantsId.value =
                                                                pastData?._id.toString()
                                                            navHostController.navigate("admin_viewall_restaurant")
                                                        }
                                                    },
                                                textAlign = TextAlign.Center,
                                                style = TextStyle(platformStyle = PlatformTextStyle(
                                                    includeFontPadding = false)),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                fontSize = 12.sp,
                                                color = Color(0xFF333333))
                                        Spacer(modifier = Modifier.width(8.dp))
                                    }

                                    Divider(
                                        thickness = 1.dp, color = Color(0xFFF6F6F6))

                                    Spacer(modifier = Modifier.height(10.dp))
                                }

                            }
                        }
                    }
                }
            }
        }
    }
}