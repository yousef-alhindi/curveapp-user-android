package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.AnimatedShimmerOrder
import com.fluper.curve_user_android.ui.AnimatedShimmerOrderss
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.dottedLine
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import kotlinx.coroutines.delay


@Composable
fun ActiveScreen(navHostController: NavHostController, viewModel: FoodPackageViewModel,context:Activity) {
    val activeResponse  by viewModel.getActiveOrderResponse.observeAsState()

   /* var isLoading by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(1000L)
        isLoading = false
    }

    if(isLoading) {
        repeat(4) {
            AnimatedShimmerOrderss()
        }
    }*/

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        viewModel.getActiveOrder(SharedPreference.get(context).accessToken,SharedPreference.get(context).userID) }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {

        var isRefreshing by remember { mutableStateOf(false) }
        var refreshStatus by remember { mutableStateOf(false) }

        if (refreshStatus) {
            LaunchedEffect(Unit) {
                kotlinx.coroutines.delay(2000)
                isRefreshing = false
                viewModel.getActiveOrder(SharedPreference.get(context).accessToken,SharedPreference.get(context).userID)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(bottom = 90.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)) {

                if (activeResponse?.data.isNullOrEmpty()) {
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
                    }) {
                        LazyColumn(modifier = Modifier
                            .fillMaxSize()
                            .background(color = Color.White),
                            contentPadding = PaddingValues(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)) {

                            items(activeResponse?.data?.size?:0) { index ->
                                val activeData = activeResponse?.data?.get(index)

                                var resName =""
                                var planName =""
                                if(activeData?.category.equals("restaurantPackage")){
                                    resName =activeData?.restaurentCartId?.restId?.resName?:""
                                    planName =activeData?.restaurentCartId?.packageId?.name?:""
                                }else{
                                    resName = "${activeData?.restaurants?.size.toString()} Restaurants"
                                    planName=activeData?.cartId?.packageId?.name?:""
                                }
                                Column(modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 16.dp, end = 16.dp)) {

                                    Row(
                                        modifier = Modifier
                                            .padding(top = 6.dp, bottom = 10.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                                        val migrate = activeData?.isMigrate
                                        var migrateName =""
                                        if(migrate==true){
                                            migrateName="Migrate"
                                        }else{
                                            migrateName=""
                                        }
                                            Column {
                                                Row {
                                                    Text(text = "${resName}",
                                                        fontSize = 14.sp,
                                                        modifier = Modifier.padding(top = 8.dp),
                                                        style = TextStyle(
                                                            fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                                    if(activeData?.isMigrate==true) {
                                                        Text(
                                                            text = "($migrateName)",
                                                            fontSize = 14.sp,
                                                            color = Color(0xFF33BD8C),
                                                            modifier = Modifier.padding(top = 8.dp),
                                                            style = TextStyle(
                                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                                    }
                                                }

                                                Spacer(modifier = Modifier.height(4.dp))
                                                Text(text = planName,
                                                    color = Color(0xFF051117),
                                                    style = TextStyle(color = Color(0xFF051117),
                                                        fontSize = 16.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                        }

                                        Spacer(modifier = Modifier.weight(1f))
                                        if(activeData?.category.equals("restaurantPackage")){
                                            Column(modifier = Modifier
                                                .width(79.dp)
                                                .height(46.dp)
                                                .background(
                                                    color = Color(0xFFEEEEEE),
                                                    shape = RoundedCornerShape(8.dp)
                                                ),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.SpaceAround)
                                            {
                                                Text(text = activeData?.daysLeft.toString()?:"",
                                                    color = Color(0xFFEA4335),
                                                    style = TextStyle(
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                                Text(
                                                    text = "Days Left",
                                                    color = Color(0xFF333333),
                                                    style = TextStyle(
                                                        fontSize = 8.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                                            }
                                        }
                                    }


                                    var durationName =""
                                    if(activeData?.restaurentCartId?.duration?.equals(CommonUtils.DURATION.WEEKLY.type) == true){
                                        durationName = "Weekly"
                                    }else{
                                        durationName ="Monthly"
                                    }
                                    Row(
                                        modifier = Modifier
                                            .padding(top = 6.dp, bottom = 4.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp))
                                    {
                                        Text(
                                            text = "KD ${activeData?.totalAmount?:"0"}",
                                            color = Color(0xFF051117),
                                            style = TextStyle(
                                                color = Color(0xFF051117),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                        Spacer(modifier = Modifier.weight(1f))
                                        Image(
                                            painter = painterResource(id = R.drawable.calendar_ic),
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp))
                                        Text(
                                            text = durationName,
                                            modifier = Modifier,
                                            style = TextStyle(
                                                color = Color(0xFF333333), fontSize = 10.sp),
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                    }


                                    Spacer(modifier = Modifier.height(2.dp))

                                    Row(
                                        modifier = Modifier
                                            .padding(top = 0.dp, bottom = 0.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            text = stringResource(R.string.order_id),
                                            color = Color(0xFF051117),
                                            modifier = Modifier.padding(bottom = 4.dp),
                                            fontSize = 14.sp,
                                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                        Text(
                                            text ="#${activeData?.orderId?:""}",
                                            color = Color(0xFF051117),
                                            modifier = Modifier.padding(bottom = 4.dp),
                                            fontSize = 12.sp,
                                            style = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                    }

                                    if(activeData?.suspended==true){
                                    Spacer(modifier = Modifier.height(3.dp))
                                        Text(text = stringResource(R.string.this_package_is_currently_suspended_by_the_restaurant),
                                            color = Color(0xFFEA4335),
                                            modifier = Modifier,
                                            fontSize = 12.sp,
                                            style = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                   }
                                    Spacer(modifier = Modifier.height(8.dp))

                                    dottedLine()
                                    Spacer(modifier = Modifier.height(8.dp))

                                    Row(modifier = Modifier
                                        .padding(bottom = 10.dp)
                                        .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                                        var startDate =""
                                        if(activeData?.category.equals("restaurantPackage")){
                                            startDate =CommonUtils.convertTimestampToDate(activeData?.startDate?:1733164200000)
                                        }else{
                                            startDate = CommonUtils.convertTimestampToDate(activeData?.restaurants?.get(0)?.startDate?:1733164200000)
                                        }

                                            Column {
                                            Text(text = stringResource(R.string.select_start_date),
                                                color = Color(0xFF051117),
                                                modifier = Modifier.padding(bottom = 3.dp),
                                                fontSize = 10.sp,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                            Text(text = startDate,
                                                color = Color(0xFF051117),
                                                modifier = Modifier.padding(bottom = 10.dp),
                                                fontSize = 12.sp,
                                                style = TextStyle(fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                                        }

                                        var adminPackage =""
                                        if(activeData?.category.equals("restaurantPackage")){
                                            adminPackage = "View Details"
                                        }else{
                                            adminPackage = "View Restaurants"
                                        }
                                        Spacer(modifier = Modifier.weight(1f))
                                        androidx.compose.material3.Button(
                                            onClick = {
                                                viewModel.isMigrate.value= activeData?.isMigrate?:false
                                                if(activeData?.category.equals("restaurantPackage")) {
                                                    viewModel.packageOrderID.value = activeData?._id.toString()
                                                    viewModel.restId.value = activeData?.restaurentCartId?.restId?._id.toString()
                                                    navHostController.navigate("package_view_orders_details")
                                                }else{
                                                    viewModel.packageOrderID.value = activeData?._id.toString()
                                                    viewModel.adminAllRestaurantsId.value = activeData?._id.toString()
                                                    navHostController.navigate("admin_viewall_restaurant")
                                                }
                                            },
                                            modifier = Modifier,
                                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                containerColor = Color(0xFFEEEEEE))) {
                                            Text(
                                                text = adminPackage,
                                                textAlign = TextAlign.Center,
                                                style = TextStyle(
                                                    platformStyle = PlatformTextStyle(
                                                        includeFontPadding = false)),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                fontSize = 12.sp,
                                                color = Color(0xFF333333))
                                        }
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






