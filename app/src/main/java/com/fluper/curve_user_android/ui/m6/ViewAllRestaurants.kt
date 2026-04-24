package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.draw.clip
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
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.dottedLine
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState

@Composable
fun AdminViewAllRestaurants(foodViewModel: FoodPackageViewModel, navController: NavHostController) {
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

    val adminAllRestaurantsData  by foodViewModel.adminAllRestaurantsResponse.observeAsState()

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        foodViewModel.getAdminAllRestaurants(SharedPreference.get(context).accessToken, foodViewModel.adminAllRestaurantsId.value)
    }

    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
        }
    }

    BackHandler {
        navController.popBackStack()
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {
        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color.White)) {
            Row(modifier = Modifier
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
                            navController.popBackStack()
                        })

                Text(text = stringResource(R.string.admin_package),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))

                Text("",
                    fontSize = 10.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
            }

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
                    items(adminAllRestaurantsData?.data?.restaurants?.size?:0) { index ->
                        var adminRestaurantData = adminAllRestaurantsData?.data?.restaurants?.get(index)
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp)) {

                            val migrate = adminRestaurantData?.isMigrate
                            var migrateName =""
                            if(migrate==true){
                                migrateName="Migrate"
                            }else{
                                migrateName=""
                            }

                            Row(modifier = Modifier
                                .padding(top = 6.dp, bottom = 0.dp)
                                .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp))
                            {
                                Row {
                                    Text(
                                        text = adminRestaurantData?.restData?.resName ?: "",
                                        color = Color(0xFF051117),
                                        style = TextStyle(
                                            color = Color(0xFF051117),
                                            fontSize = 16.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                    if(adminRestaurantData?.isMigrate==true) {
                                        Text(
                                            text = "($migrateName)",
                                            fontSize = 14.sp,
                                            color = Color(0xFF33BD8C),
                                            modifier = Modifier.padding(),
                                            style = TextStyle(
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                    }
                                }

                                Spacer(modifier = Modifier.weight(1f))

                                Column(modifier = Modifier
                                    .width(79.dp)
                                    .height(46.dp)
                                    .background(
                                        color = Color(0xFFEEEEEE),
                                        shape = RoundedCornerShape(8.dp)
                                    ),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.SpaceAround) {
                                    Text(text = "${adminRestaurantData?.daysLeft?:"0"}", color = Color(0xFFEA4335), style = TextStyle(fontSize = 12.sp, fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                    Text(text = stringResource(R.string.days_left), color = Color(0xFF333333), style = TextStyle(fontSize = 8.sp, fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                                }
                            }

                            if(adminRestaurantData?.suspended==true){
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(text =stringResource(R.string.this_package_is_currently_suspended_by_the_restaurant),
                                    color = Color(0xFFEA4335),
                                    modifier = Modifier,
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
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                                Column {
                                    Text(
                                        text = stringResource(R.string.start_date),
                                        color = Color(0xFF051117),
                                        modifier = Modifier.padding(bottom = 10.dp),
                                        fontSize = 10.sp,
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                    Text(
                                        text  = CommonUtils.convertTimestampToDate(adminRestaurantData?.startDate?:1733164200000),
                                        color = Color(0xFF051117),
                                        modifier = Modifier.padding(bottom = 10.dp),
                                        fontSize = 12.sp,
                                        style = TextStyle(
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                                }
                                Spacer(modifier = Modifier.weight(1f))
                                androidx.compose.material3.Button(
                                    onClick = {
                                        foodViewModel.restId.value = adminRestaurantData?._id.toString()
                                        navController.navigate("package_view_orders_details")
                                    },
                                    modifier = Modifier,
                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFEEEEEE))) {
                                    Text(
                                        text = stringResource(R.string.view_details),
                                        textAlign = TextAlign.Center,
                                        style = TextStyle(
                                            platformStyle = PlatformTextStyle(
                                                includeFontPadding = false)),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 12.sp,
                                        color = Color(0xFF333333))
                                }
                            }

                            Divider(thickness = 1.dp, color = Color(0xFFF6F6F6))
                            Spacer(modifier = Modifier.height(10.dp))
                        }

                    }
                }
            }
        }
    }
}