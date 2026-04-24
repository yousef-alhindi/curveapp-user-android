package com.fluper.curve_user_android.ui.m6

import android.content.Intent
import android.net.Uri
import android.widget.Space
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
import androidx.compose.ui.platform.LocalContext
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
import androidx.navigation.NavController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.AnimatedShimmerOrderss
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.dialog.CommonUtils.convertTimestampToDate
import com.fluper.curve_user_android.ui.dialog.CommonUtils.convertTimestampToDateTime
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.dottedLine
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState

@Composable
fun GymPackageScreen(navController: NavController,foodPackageViewModel: FoodPackageViewModel,gymViewModel: GymViewModel) {
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val gymPlacedResponse  by gymViewModel.gymPlacedPackagedResponse.observeAsState()
    val gymUpgradeResponse by gymViewModel.upgaredResponse.observeAsState()

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
            gymViewModel.gymPlacedPackage(SharedPreference.get(context).accessToken)

        }
    }

    if(gymUpgradeResponse?.success==true){
        gymUpgradeResponse?.success=false
        foodPackageViewModel.packageId.value = gymUpgradeResponse?.data?._id.toString()
        navController.navigate("gym_cart_screen")
    }

    LaunchedEffect(key1 = Unit) {
        gymViewModel.gymPlacedPackage(SharedPreference.get(context).accessToken)
    }

    val isLoading = gymPlacedResponse?.data == null || gymPlacedResponse?.data.isNullOrEmpty()

    if (isLoading) {
        Column {
            repeat(5) {
                AnimatedShimmerOrderss()
            }
        }
    }else{
        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(bottom = 90.dp))
        {
            Box(modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp))
            {

                if (gymPlacedResponse?.data.isNullOrEmpty()) {
                    Text(text = stringResource(R.string.no_gym_package_found),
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
                            contentColor = colorResource(id = R.color.green)
                        )
                    }) {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(color = Color.White),
                            contentPadding = PaddingValues(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(gymPlacedResponse?.data?.size ?: 0) { index ->
                                val gymData = gymPlacedResponse?.data?.get(index)
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 16.dp, end = 16.dp)
                                ) {

                                    val endDate = gymData?.endDate
                                    val currentTimestamp = System.currentTimeMillis()
                                    if (endDate != null) {
                                        if(endDate < currentTimestamp){
                                            Text(text = "Expired", color = Color(0xFFEA4335),fontSize = 16.sp, fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(2.dp))

                                    Row(modifier = Modifier
                                        .padding(top = 0.dp, bottom = 4.dp)
                                        .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp))
                                    {
                                        Text(text = gymData?.gymId?.name ?: "",
                                            color = Color(0xFF051117),
                                            style = TextStyle(
                                                color = Color(0xFF051117),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                        )

                                        Image(
                                            painter = painterResource(id = R.drawable.location_checkout),
                                            contentDescription = null,
                                            modifier = Modifier
                                                .size(14.dp)
                                                .clickable {
                                                    val origin = "${
                                                        SharedPreference.get(context).homeAddressCoordinates.get(
                                                            1
                                                        )
                                                    },${
                                                        SharedPreference.get(context).homeAddressCoordinates.get(
                                                            0
                                                        )
                                                    }"
                                                    val destination = "${
                                                        gymData?.gymId?.location?.coordinates?.get(1)
                                                    },${gymData?.gymId?.location?.coordinates?.get(0)}"

                                                    val uri =
                                                        "https://www.google.com/maps/dir/?api=1&origin=$origin&destination=$destination&travelmode=driving"

                                                    val intent = Intent(
                                                        Intent.ACTION_VIEW,
                                                        Uri.parse(uri)
                                                    ).apply {
                                                        setPackage("com.google.android.apps.maps")
                                                    }
                                                    if (intent.resolveActivity(context.packageManager) != null) {
                                                        context.startActivity(intent)
                                                    }

                                                }
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(2.dp))

                                    Row(
                                        modifier = Modifier
                                            .padding(top = 6.dp, bottom = 4.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    )
                                    {
                                        Text(
                                            text = gymData?.gymCartId?.packageId?.name ?: "",
                                            color = Color(0xFF051117),
                                            style = TextStyle(
                                                color = Color(0xFF051117),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                            )
                                        )

                                        Spacer(modifier = Modifier.weight(1f))

                                        Text(
                                            text = "KD ${gymData?.amountPaid}",
                                            color = Color(0xFF051117),
                                            style = TextStyle(
                                                color = Color(0xFF051117),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                            )
                                        )

                                    }
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(
                                        modifier = Modifier
                                            .padding(top = 0.dp, bottom = 4.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    )
                                    {

                                        var dateTime = ""
                                        var time = ""
                                        if (gymData?.createdAt != null) {
                                            dateTime = convertTimestampToDate(gymData.createdAt)
                                            time = convertTimestampToDateTime(gymData.createdAt)
                                        }

                                        Text(text = "${dateTime} | ${time}",
                                            color = Color(0xFF051117),
                                            style = TextStyle(
                                                color = Color(0xFF9D9D9D),
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                            )
                                        )

                                        Spacer(modifier = Modifier.weight(1f))
                                        Image(
                                            painter = painterResource(id = R.drawable.calendar_ic),
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "${gymData?.gymCartId?.duration} Month",
                                            modifier = Modifier,
                                            style = TextStyle(
                                                color = Color(0xFF333333), fontSize = 10.sp
                                            ),
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "${gymData?.gymCartId?.packageId?.description ?: ""}",
                                        modifier = Modifier.fillMaxWidth(),
                                        style = TextStyle(
                                            color = Color(0xFF9D9D9D), fontSize = 12.sp
                                        ),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(
                                        modifier = Modifier
                                            .padding(top = 2.dp, bottom = 0.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = stringResource(R.string.subscription_id),
                                            color = Color(0xFF051117),
                                            modifier = Modifier.padding(bottom = 4.dp),
                                            fontSize = 14.sp,
                                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                        )

                                        Text(
                                            text = "#${gymData?.subscriptionId ?: ""}",
                                            color = Color(0xFF051117),
                                            modifier = Modifier.padding(bottom = 4.dp),
                                            fontSize = 12.sp,
                                            style = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                            )
                                        )

                                    }
                                    Spacer(modifier = Modifier.height(2.dp))
                                    dottedLine()
                                    Spacer(modifier = Modifier.height(2.dp))

                                    Row(
                                        modifier = Modifier
                                            .padding(bottom = 4.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {

                                        var startDate = ""
                                        var endDate = ""
                                        startDate = CommonUtils.convertTimestampToDate(
                                            gymData?.startDate ?: 1733164200000
                                        )
                                        endDate = CommonUtils.convertTimestampToDate(
                                            gymData?.endDate ?: 1733164200000
                                        )

                                        Column {
                                            Text(
                                                text = stringResource(R.string.start_date),
                                                color = Color(0xFF051117),
                                                modifier = Modifier.padding(bottom = 3.dp),
                                                fontSize = 10.sp,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                            )

                                            Text(
                                                text = startDate,
                                                color = Color(0xFF051117),
                                                modifier = Modifier.padding(bottom = 10.dp),
                                                fontSize = 12.sp,
                                                style = TextStyle(
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                )
                                            )
                                        }


                                        Spacer(modifier = Modifier.weight(1f))

                                        Column {
                                            Text(
                                                text = stringResource(R.string.end_date),
                                                color = Color(0xFF051117),
                                                modifier = Modifier.padding(bottom = 3.dp),
                                                fontSize = 10.sp,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                            )

                                            Text(
                                                text = endDate,
                                                color = Color(0xFF051117),
                                                modifier = Modifier.padding(bottom = 10.dp),
                                                fontSize = 12.sp,
                                                style = TextStyle(
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                )
                                            )
                                        }
                                    }

                                    Divider(
                                        thickness = 1.dp, color = Color(0xFFF6F6F6)
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(R.string.tc),
                                        color = Color(0xFF051117),
                                        modifier = Modifier.padding(bottom = 3.dp),
                                        fontSize = 10.sp,
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                    )

                                    Text(
                                        text = gymData?.gymCartId?.packageId?.termAndCond ?: "",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(start = 2.dp),
                                        style = TextStyle(
                                            color = Color(0xFF9D9D9D), fontSize = 12.sp
                                        ),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))
                                    Divider(thickness = 1.dp, color = Color(0xFFF6F6F6))
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Row(
                                        modifier = Modifier
                                            .padding(bottom = 10.dp)
                                            .fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    )
                                    {

                                        if(gymData?.gymId?.reviews?.size?:0>0) {
                                            var rating2 by remember {
                                                mutableStateOf(
                                                    gymData?.gymId?.reviews?.get(
                                                        0
                                                    )?.star ?: 0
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
                                        }
                                        Spacer(modifier = Modifier.weight(1f))

                                        val endDate = gymData?.endDate
                                        val currentTimestamp = System.currentTimeMillis()
                                        if (endDate != null) {
                                            if(endDate < currentTimestamp){
                                                Box(
                                            modifier = Modifier
                                                .width(85.dp)
                                                .height(30.dp)
                                                .background(
                                                    color = Color(0xFFEEEEEE),
                                                    shape = RoundedCornerShape(16.dp)
                                                )
                                                .clickable {
                                                    gymViewModel.upgradeGym(
                                                        SharedPreference.get(
                                                            context
                                                        ).accessToken, gymData?._id.toString()
                                                    )
                                                },
                                            contentAlignment = Alignment.Center) {
                                            Text(
                                                text = stringResource(R.string.upgrade),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                fontSize = 12.sp,
                                                color = Color(0xFFEA4335)
                                            )
                                        }
                                        }}

                                        if (endDate != null) {
                                            if(endDate < currentTimestamp) {
                                                if(gymData?.gymId?.reviews?.size==0) {
                                            Box(
                                                modifier = Modifier
                                                    .width(85.dp)
                                                    .height(30.dp)
                                                    .background(
                                                        color = Color(0xFFEEEEEE),
                                                        shape = RoundedCornerShape(16.dp)
                                                    )
                                                    .clickable {
                                                        if (SharedPreference.get(context).isLogin) {
                                                            gymViewModel.subscriptionId.value =
                                                                gymData?._id.toString()
                                                            navController.navigate("gym_rate_order")
                                                        } else {
                                                            NumberLoginActivity.moveToRes = true
                                                            val intent = Intent(
                                                                context,
                                                                NumberLoginActivity::class.java
                                                            )
                                                            context.startActivity(intent)
                                                        }
                                                        /* Add your click logic here */
                                                    },
                                                contentAlignment = Alignment.Center) {
                                                Text(
                                                    text = stringResource(R.string.rate_order),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                    fontSize = 12.sp,
                                                    color = Color.Black
                                                )
                                            }
                                        }

                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Divider(thickness = 1.dp, color = Color(0xFFF6F6F6))
                                    Spacer(modifier = Modifier.height(8.dp))
                                }
                            }
                        }
                    }

                }
        }
    }
}
}