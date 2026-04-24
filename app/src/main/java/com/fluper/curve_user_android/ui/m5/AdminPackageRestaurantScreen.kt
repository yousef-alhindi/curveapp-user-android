package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.fluper.curve_user_android.request.AddToCartRequest
import com.fluper.curve_user_android.request.AdminPackageAddToCartRequest
import com.fluper.curve_user_android.ui.AnimatedShimmerDetailPackage
import com.fluper.curve_user_android.ui.m3.CheckWorkingDaysWithCustomFormat
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState

@SuppressLint("SuspiciousIndentation")
@Composable
fun AdminPackageRestaurantScreen(context: Activity,
                                 navHostController: NavHostController,
                                 viewModel: FoodPackageViewModel){

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        context.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION")
        context.window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    var model :AdminPackageAddToCartRequest?=null
    context.window.statusBarColor = ContextCompat.getColor(context, R.color.white)
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    val adminPackageRestListResponse by viewModel.adminPackageRestListResponse.observeAsState()
    val selectedAdmiCart  by viewModel.adminPackagSelectedGetCartResponse.observeAsState()
    var isActive by remember { mutableStateOf(true) }
    var isWorkingDays by remember { mutableStateOf(true) }

    if(selectedAdmiCart?.success==true){
        selectedAdmiCart?.success=false
        selectedAdmiCart?.data?.restaurants?.forEach { pos->
            Log.d("TAG", "AdminPackageRestaurantScreen:ID${selectedAdmiCart?.data?._id},${selectedAdmiCart?.data?.restaurants?.get(0)?._id?._id}")
            if (adminPackageRestListResponse?.data?.map { it._id }?.contains(pos._id._id.toString()) == true){
                adminPackageRestListResponse?.data?.find { it._id==pos._id._id }?.selected=true
            }
        }

        Log.d("TAG", "AdminPackageRestaurantScreen:Amount ${selectedAdmiCart?.data?.totalAmount?.toString()}")
    }

    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
        }
    }

    Log.d("TAG", "AdminPackageRestaurantScreen:PackageId ${viewModel.adminPackageId.value} ")
    LaunchedEffect(Unit) {
        if (NetworkUtil.isConnectionAvailable(context)) {
            CustomLoader.showLoader(context)
            viewModel.adminPackagesRestListApi(BottomNavigationActivity.lng.toString(), BottomNavigationActivity.lat.toString(),viewModel.adminPackageId.value.toString(),
                viewModel.adminPackageOfferId.value.toString(),SharedPreference.get(context).accessToken)
            viewModel.adminPackageSelectedCart(SharedPreference.get(context).accessToken, viewModel.adminPackageId.value.toString())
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
            SwipeRefreshIndicator(
                state = state,
                refreshTriggerDistance = trigger,
                contentColor = colorResource(id = R.color.green))
        }) {

        val isLoading = adminPackageRestListResponse?.data == null
        if (isLoading) {
            Column {
                repeat(5) {
                    AnimatedShimmerDetailPackage()
                }
            }
        } else {
            Column(modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xFFFFFFFF))
                .padding(top = 40.dp)) {
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color(0xFFFFFFFF))) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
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

                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center) {
                            Text(
                                text = stringResource(R.string.restaurant),
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        }
                    }
                }

                Divider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp)
                        .background(color = Color.White))

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Select upto ${viewModel.adminPackageUpto.value} items ",
                    modifier = Modifier.padding(start = 16.dp),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    color = Color.Black)

                Spacer(modifier = Modifier.height(8.dp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 800.dp)
                        .padding(bottom = 100.dp)) {
                    items(adminPackageRestListResponse?.data?.size ?: 0) { item ->
                        val restList = adminPackageRestListResponse?.data?.get(item)

                        if (restList?.documents?.workingDays != null) {
                            isWorkingDays = CheckWorkingDaysWithCustomFormat(
                                restList?.documents?.workingDays ?: emptyList())
                        }



                        Column(modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .background(Color.White, RoundedCornerShape(12.dp))
                            .border(
                                width = 0.5.dp,
                                color = if (restList?.selected == true) Color(0xFF33BD8C) else Color.Transparent,
                                shape = if (restList?.selected == true) RoundedCornerShape(12.dp) else RoundedCornerShape(
                                    0.dp
                                )
                            )
                            .clickable {
                                if (SharedPreference.get(context).isLogin) {
                                    if (restList?.active == true && isWorkingDays) {
                                        if (restList?.selected == true) {
                                            restList.selected = false
                                            model = AdminPackageAddToCartRequest(
                                                false,
                                                viewModel.adminPackageId.value.toString(),
                                                restList?._id.toString()
                                            )
                                            CustomLoader.showLoader(context)
                                            viewModel.adminPackageAddToCart(
                                                SharedPreference.get(context).accessToken,
                                                model!!
                                            )
                                            viewModel.adminPackageSelectedCart(
                                                SharedPreference.get(context).accessToken,
                                                viewModel.adminPackageId.value.toString()
                                            )
                                        } else {
                                            val selectedCount =
                                                adminPackageRestListResponse?.data?.count { it.selected == true }
                                                    ?: 0
                                            val limit = viewModel.adminPackageUpto.value ?: 0

                                            if (selectedCount.toString() < limit.toString()) {
                                                restList?.selected = true
                                                model = AdminPackageAddToCartRequest(
                                                    true,
                                                    packageId = viewModel.adminPackageId.value.toString(),
                                                    restList?._id.toString()
                                                )
                                                CustomLoader.showLoader(context)
                                                viewModel.adminPackageAddToCart(
                                                    SharedPreference.get(context).accessToken,
                                                    model!!
                                                )
                                                viewModel.adminPackageSelectedCart(
                                                    SharedPreference.get(context).accessToken,
                                                    viewModel.adminPackageId.value.toString()
                                                )
                                            } else {
                                                showToastC(
                                                    context,
                                                    context.getString(R.string.reached_limit)
                                                )
                                            }
                                        }
                                    } else {
                                        showAvailablityRes(context)
                                    }
                                } else {
                                    NumberLoginActivity.moveToRes = true
                                    val intent = Intent(
                                        context, NumberLoginActivity::class.java
                                    )
                                    context.startActivity(intent)
                                }
                            }) {

                            Box(modifier = Modifier.height(145.dp)) {
                                AsyncImage(
                                    model = if (!restList?.addressDetails?.resLogo.isNullOrEmpty()) restList?.addressDetails?.resLogo else R.drawable.image_restaurant,
                                    contentDescription = "",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .clip(
                                            RoundedCornerShape(
                                                topStart = 12.dp, topEnd = 12.dp
                                            )
                                        )
                                        .background(color = Color(0xFFD5D0D0))
                                        .height(149.dp))

                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .background(
                                            Color.Red.copy(alpha = 0.3f),
                                            shape = RoundedCornerShape(25.dp)
                                        )
                                        .padding(
                                            top = 7.dp, start = 10.dp, end = 10.dp, bottom = 7.dp
                                        )
                                        .align(Alignment.TopStart)) {
                                    Text(
                                        text = stringResource(R.string.exclusive),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color.White)
                                }

                                var icon by remember { mutableStateOf(restList?.isWishlist) }
                                if (restList?.isWishlist == true) {
                                    icon = true
                                } else {
                                    icon = false
                                }

                                Image(painter = painterResource(if (icon == true) R.drawable.faavourite_active else R.drawable.faavourite_inactive),
                                    contentDescription = "",
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(10.dp)
                                        .background(
                                            shape = CircleShape,
                                            color = Color.White.copy(alpha = 0.2f)
                                        )
                                        .padding(5.dp)
                                        .clickable {
                                            CustomLoader.showLoader(context as Activity)
                                            viewModel.addRemoveWishListApi(
                                                restList?._id.toString(),
                                                SharedPreference.get(context).accessToken
                                            )
                                            if (icon == true) {
                                                icon = false
                                            } else {
                                                icon = true
                                            }
                                            restList?.isWishlist = icon as Boolean
                                        })
                            }

                            Spacer(modifier = Modifier.height(5.dp))

                            Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = restList?.resName ?: "",
                                        color = Color(0xFF000000),
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                        fontSize = 14.sp)

                                    Text(
                                        text = stringResource(R.string.view_menu),
                                        fontSize = 12.sp,
                                        modifier = Modifier.clickable {
                                            viewModel.adminRestaurantPackageId.value =
                                                restList?._id.toString()
                                            viewModel.adminImage.value =
                                                restList?.addressDetails?.resLogo.toString() ?: ""
                                            viewModel.adminName.value =
                                                restList?.resName.toString() ?: ""
                                            viewModel.adminDistance.value = "${
                                                String.format(
                                                    "%.2f", restList?.distanceInKm?.toDouble())
                                            } "
                                            viewModel.adminLocation.value =
                                                restList?.addressDetails?.address.toString() ?: ""
                                            viewModel.adminWishlist.value =
                                                restList?.isWishlist ?: false
                                            navHostController.navigate("admin_package_detail_screen")
                                        },
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                        color = Color(0xFF33BD8C))
                                }
                                Spacer(modifier = Modifier.height(5.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(top = 5.dp, bottom = 8.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.rating_star),
                                        contentDescription = "",
                                        modifier = Modifier.size(12.dp))

                                    Text(
                                        text = "4.3",
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(start = 5.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0xFF1D815D))

                                    VerticalDivider(
                                        thickness = 0.5.dp,
                                        color = Color(0xFF707070),
                                        modifier = Modifier
                                            .height(12.dp)
                                            .padding(horizontal = 8.dp))

                                    Text(
                                        text = "${
                                            String.format(
                                                "%.2f", restList?.distanceInKm?.toDouble())
                                        }  kms",
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        fontSize = 12.sp)
                                }
                            }
                        }

                        Divider(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(color = Color(0xFFF6F6F6))
                                .padding(start = 16.dp, end = 16.dp))

                    }
                }
            }
            if (selectedAdmiCart?.data?.totalAmount != null) {
                Column {
                    Spacer(modifier = Modifier.weight(1f))
                    Divider(
                        color = Color(0xFFF6F6F6),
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
                            .padding(16.dp)
                            .align(Alignment.CenterHorizontally)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(
                                modifier = Modifier.padding(
                                    horizontal = 10.dp, vertical = 10.dp)) {
                                Text(
                                    text = stringResource(R.string.amount),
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
                                        text = "KD ${selectedAdmiCart?.data?.totalAmount ?: ""}",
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
                                    navHostController.navigate("admin_package_cart_screen")
                                },
                                modifier = Modifier
                                    .width(160.dp)
                                    .height(50.dp),
                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                    containerColor = Color(0XFF33BD8C))) {
                                Text(
                                    text = "Continue",
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    fontSize = 14.sp,
                                    color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}

@SuppressLint("MissingInflatedId")
fun showAvailablityRes(context: Context) {
    val dialog = android.app.AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.availability_popup, null)
    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
    }.show()
}
