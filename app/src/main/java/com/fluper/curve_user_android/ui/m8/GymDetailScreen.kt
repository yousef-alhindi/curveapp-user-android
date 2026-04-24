package com.fluper.curve_user_android.ui.m8

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.widget.Space
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.FoodPackageRequest
import com.fluper.curve_user_android.request.GymAddToCartRequest
import com.fluper.curve_user_android.response.RestaurantDetailPackagesListResponse
import com.fluper.curve_user_android.ui.AnimatedShimmerDetailPackage
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.calories
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.goalKey
import com.fluper.curve_user_android.ui.m3.DotsIndicator
import com.fluper.curve_user_android.ui.m3.IndicatorDotShow
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.dottedLine
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.Locale
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.ui.unit.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GymDetailScreen(context: Activity, navHostController: NavHostController,
                    viewModel: FoodPackageViewModel,
                    gymViewModel: GymViewModel) {

    val scope = rememberCoroutineScope()
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val restaurantDetailData by viewModel.gymPackageDetailResponse.observeAsState()
    val foodPackageSingleSelectedCartResponse by viewModel.gymSelectedItemResponse.observeAsState()

    val highlightResponse by viewModel.getGymPromocodeListResponse.observeAsState()
    val foodPackageAddCartRes by viewModel.gymAddToCartResponse.observeAsState()
    val wishlistResponse by viewModel.addWishlistResponse.observeAsState()
    var showBottomSheetMoreDetails by remember { mutableStateOf(false) }
    var durationId by remember { mutableStateOf("") }

    val sheetStateMoreDetails = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedIndexBottom by remember { mutableIntStateOf(0) }
    var isActive by remember { mutableStateOf(true) }
    var isWorkingDays by remember { mutableStateOf(true) }

    val packageId =
        if (context is OrderFoodActivity) (context as OrderFoodActivity).restaurantPackageId
        else if (context is BottomNavigationActivity) (context as BottomNavigationActivity).restaurantPackageId
        else (context as RastaurantBannerOfferScreenGym).restaurantPackageId
    Log.d("TAG", "PackageDetailScreenfff: ${navHostController.previousBackStackEntry}")

    LaunchedEffect(Unit) {
        // CustomLoader.showLoader(context)
        restaurantDetailData?.data=null
        viewModel.gymPackageDetailApi(packageId, BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString())
        viewModel.gymPromocodeList(packageId,"",SharedPreference.get(context).accessToken)

        //   viewModel.httpGetResHighlight(SharedPreference.get(context).accessToken, packageId)
        viewModel.gymSelectedItem(SharedPreference.get(context).accessToken,packageId)
        //viewModel.restaurantDetailPackagesListApi(packageId, calories, goalKey, SharedPreference.get(context).accessToken)
    }

    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
            restaurantDetailData?.data=null
            viewModel.restaurantPackageDetailApi(packageId, BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString(), SharedPreference.get(context).accessToken)
            viewModel.restaurantDetailPackagesListApi(packageId, calories, goalKey,
                SharedPreference.get(context).accessToken)
            viewModel.gymSelectedItem(SharedPreference.get(context).accessToken,packageId)
            viewModel.gymPromocodeList(packageId,"",SharedPreference.get(context).accessToken)
           // viewModel.httpGetResHighlight(SharedPreference.get(context).accessToken, packageId)
        }
    }

    if(wishlistResponse?.success==true){
        wishlistResponse?.success=false
        showToastC(context,wishlistResponse?.message?:"")
    }

    if(foodPackageAddCartRes?.success==true){
        foodPackageAddCartRes?.success =false
        viewModel.gymSelectedItem(SharedPreference.get(context).accessToken,packageId)
    }

    if (foodPackageSingleSelectedCartResponse?.success == true) {
        foodPackageSingleSelectedCartResponse?.success = false
        if (foodPackageSingleSelectedCartResponse?.data?.amount !=0) {
            durationId=foodPackageSingleSelectedCartResponse?.data?.packageId?.durations!!.find { it.duration ==  foodPackageSingleSelectedCartResponse?.data?.duration }?._id?:""

            Log.d("TAG", "PackageDetailScreen:HHVHHH")
            viewModel.packageSelected.value = foodPackageSingleSelectedCartResponse?.data?.duration.toString()
            viewModel.packageAmount.value = foodPackageSingleSelectedCartResponse?.data?.amount.toString()
            viewModel.packageId.value = foodPackageSingleSelectedCartResponse?.data?._id.toString()
            viewModel.selectedGymPackagePrice.value =
                foodPackageSingleSelectedCartResponse?.data?.amount ?: 0
            if (foodPackageSingleSelectedCartResponse?.data?.amount != 0) {
                Log.d("TAG", "PackageDetailScreen:HHVHHH hh ")
                viewModel.viewCartStatus.value = true
            } else {
                viewModel.viewCartStatus.value = false
            }
        }else{
            viewModel.viewCartStatus.value=false
        }
    }

    if (foodPackageAddCartRes?.success == true) {
        foodPackageAddCartRes?.success = false
        viewModel.gymSelectedItem(SharedPreference.get(context).accessToken, packageId)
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

        val isLoading = restaurantDetailData?.data == null
        if (isLoading) {
            Column {
                repeat(5) {
                    AnimatedShimmerDetailPackage()
                }
            }
        } else {
            Column(modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White))
            {
                var isSelected by remember {
                    mutableStateOf(restaurantDetailData?.data?.isWishlist ?: false)
                }
                if (restaurantDetailData?.data?.isWishlist == true) {
                    isSelected = true
                } else {
                    isSelected = false
                }

                val icon = if (isSelected) {
                    painterResource(id = R.drawable.faavourite_active)
                } else {
                    painterResource(id = R.drawable.faavourite_inactive)
                }

                var selectedIndex by remember { mutableStateOf(-1) }

                Column(modifier = Modifier.fillMaxSize())
                {
                    LazyColumn(modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)) {
                        item {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier
                                        .padding(top = 20.dp)
                                        .fillMaxWidth()
                                        .zIndex(2f)
                                        .padding(horizontal = 20.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween)
                                {
                                    Box(modifier = Modifier
                                        .clickable(
                                            interactionSource = remember { MutableInteractionSource() },
                                            indication = null
                                        ) {
                                            backDispatcher?.onBackPressed()
                                        }
                                        .clip(CircleShape)
                                        .background(Color(0xFF333333).copy(alpha = 0.3f))
                                        .padding(8.dp) ) {

                                        Image(painter = painterResource(id = R.drawable.back),
                                            contentDescription = "Back Button",
                                            modifier = Modifier.size(18.dp))
                                    }

                                    Text(text = stringResource(id = R.string.detail),
                                        color = Color.White,
                                        fontSize = 14.sp,
                                        textAlign = TextAlign.Center,
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                    Text(text = "",
                                        color = Color(0xFF333333),
                                        fontSize = 14.sp,
                                        textAlign = TextAlign.Center,
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                }

                                val imageState = remember { mutableStateOf<Any?>(null) }

                                LaunchedEffect(restaurantDetailData?.data?.addressDetails?.gymLogo) {
                                    imageState.value = null
                                    imageState.value = restaurantDetailData?.data?.addressDetails?.gymLogo
                                }

                                AsyncImage(
                                    model = imageState.value,
                                    contentDescription = "",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(color = Color(0xFFD5D0D0))
                                        .height(250.dp),
                                    contentScale = ContentScale.FillBounds,

                                    )

                                Image(painter = icon,
                                    contentDescription = "",
                                    modifier = Modifier
                                        .padding(top = 60.dp)
                                        .align(Alignment.TopEnd)
                                        .padding(18.dp)
                                        .background(
                                            shape = CircleShape, color = Color(0xFFF5F5F5)
                                        )
                                        .padding(5.dp)
                                        .clickable {
                                            isSelected = !isSelected
                                            restaurantDetailData?.data?.isWishlist = isSelected
                                            CustomLoader.showLoader(context as Activity)
                                            gymViewModel.addWishlistGym(
                                                restaurantDetailData?.data?._id.toString(),
                                                SharedPreference.get(context).accessToken,
                                            )
                                        })
                            }
                            Spacer(modifier = Modifier.height(13.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)) {

                                isActive = restaurantDetailData?.data?.active?:true

                                /*if(restaurantDetailData?.data?.documents?.workingDays!=null) {
                                    isWorkingDays = CheckWorkingDaysPackage(restaurantDetailData?.data?.documents?.workingDays?: emptyList())
                                }*/

                                Text(
                                    text = restaurantDetailData?.data?.name ?: "",
                                    color = Color(0xFF000000),
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                Spacer(modifier = Modifier.weight(1f))
                                Icon(
                                    Icons.Default.Star,
                                    tint = Color(0xFF1D815D),
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp))

                                Text(
                                    text = "4.3",
                                    color = Color(0xFF1D815D),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))


                                Text(
                                    text = "|",
                                    color = Color(0xFFDAC6C6),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                                Text(
                                    text = stringResource(id = R.string.ratings,"10k+"),
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                            }

                            Text(text = restaurantDetailData?.data?.gymType?:"",
                                color = Color(0xFF9D9D9D),
                                fontSize = 12.sp,
                                modifier = Modifier.padding(start = 20.dp, top = 6.dp),
                                textAlign = TextAlign.Start,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                            Spacer(modifier = Modifier.width(8.dp))

                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 8.dp)
                                .clickable(
                                    interactionSource = MutableInteractionSource(),
                                    indication = null,
                                    enabled = true
                                ) {},
                                horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Image(
                                    painter = painterResource(id = R.drawable.location_search_pin),
                                    contentDescription = null,
                                    modifier = Modifier.size(10.dp))
                                Text(
                                    text = restaurantDetailData?.data?.addressDetails?.address ?: "",
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Start,
                                    modifier = Modifier.weight(1f),
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                Text(
                                    text = "  |  ",
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                Text(
                                    text = "${String.format("%.2f", (restaurantDetailData?.data?.distance?.toDouble() ?: 0.0) / 1000)} kms",
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            val pagerState = rememberPagerState(initialPage = 0, pageCount = {
                                highlightResponse?.data?.size ?: 0
                            })
                            val contentPadding = 16.dp
                            val itemSpacing = 8.dp

                            val scope = rememberCoroutineScope()

                            Column(modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 0.dp),
                                horizontalAlignment = Alignment.CenterHorizontally) {
                                androidx.compose.foundation.pager.HorizontalPager(
                                    state = pagerState,
                                    flingBehavior = PagerDefaults.flingBehavior(
                                        state = pagerState,
                                        pagerSnapDistance = PagerSnapDistance.atMost(0)),
                                    contentPadding = PaddingValues(horizontal = contentPadding),
                                    pageSpacing = itemSpacing,

                                    ) { page ->
                                    var valueDisplay: String = ""
                                    if (highlightResponse?.data?.get(page)?.percentDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${highlightResponse?.data?.get(page)?.percentDiscountValue}% OFF"
                                    } else if (highlightResponse?.data?.get(page)?.flatDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${highlightResponse?.data?.get(page)?.flatDiscountValue} FLAT OFF"
                                    } else {
                                        valueDisplay = "BUY 1 GET 1 OFF"
                                    }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(0.dp),
                                    ) {
                                        AsyncImage(model = null,
                                            contentDescription = "Image",
                                            contentScale = ContentScale.FillBounds,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(83.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(color = Color(0XFFEFFDF9))
                                                .clickable(
                                                    interactionSource = MutableInteractionSource(),
                                                    indication = null,
                                                    enabled = true
                                                ) {
                                                    scope.launch {
                                                        pagerState.animateScrollToPage(page)
                                                    }
                                                })

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically, // Center the content vertically
                                            modifier = Modifier
                                                .fillMaxWidth() // Make the Row take up the full width of its parent
                                                .padding(horizontal = 15.dp) // Adjust horizontal padding as needed
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .align(Alignment.Top)) {
                                                Spacer(modifier = Modifier.height(12.dp))
                                                Text(
                                                    text = valueDisplay,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                                    fontSize = 16.sp,
                                                    color = Color(0xFF333333))
                                                Spacer(modifier = Modifier.height(6.dp))
                                                var creteria = ""
                                                if (highlightResponse?.data?.get(page)?.eligibityCriteria == 1) {
                                                    creteria = "First Order"
                                                } else {
                                                    creteria = "Every Order"
                                                }
                                                Text(
                                                    text = "Eligible For ${creteria}",
                                                    fontSize = 11.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    color = Color(0xFF9D9D9D))
                                            }

                                            Image(painter = painterResource(id = R.drawable.offer_badge),
                                                contentDescription = "Image on the right",
                                                modifier = Modifier
                                                    .size(55.dp)
                                                    .padding(top = 16.dp))
                                        }
                                    }


                                }
                                DotsIndicator(
                                    totalDots = highlightResponse?.data?.size ?: 0,
                                    selectedIndex = pagerState.currentPage)

                            }
                        }

                        items(restaurantDetailData?.data?.packages?.size ?: 0) { index ->
                            val packageDetail = restaurantDetailData?.data?.packages?.get(index)
                            Column(modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, top = 6.dp, end = 16.dp, bottom = 16.dp)
                                .background(Color.White, RoundedCornerShape(12.dp))
                                .clickable {}) {
                                if (restaurantDetailData?.data?.packages?.get(index)?._id == foodPackageSingleSelectedCartResponse?.data?.packageId?._id && selectedIndex == -1) {
                                    restaurantDetailData?.data?.packages?.get(index)?.selected = foodPackageSingleSelectedCartResponse?.data?.duration
                                }
                                Box(modifier = Modifier.height(155.dp)) {
                                    AsyncImage(model = if(packageDetail?.image.isNullOrEmpty())R.drawable.gym_package else packageDetail?.image,
                                        contentDescription = "",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .clip(
                                                RoundedCornerShape(
                                                    topStart = 12.dp, topEnd = 12.dp
                                                )
                                            )
                                            .background(color = Color(0xFFD5D0D0))
                                            .height(135.dp))
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(
                                        text =packageDetail?.name ?: "",
                                        color = Color(0xFF000000),
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                        fontSize = 14.sp)
                                    if (viewModel.selectedGymPackagePrice.value == 0) {
                                        viewModel.selectedGymPackagePrice.value =
                                            packageDetail?.durations?.get(0)?.price ?: 0
                                    }

                                    Text(
                                        text = stringResource(id = R.string.kd_,viewModel.selectedGymPackagePrice.value),
                                        fontSize = 14.sp,
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                }
                                Spacer(modifier = Modifier.height(6.dp))

                                LazyRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(packageDetail?.durations ?: emptyList()) { duration ->
                                        Row(
                                            modifier = Modifier
                                                .background(
                                                    color = if (durationId == duration._id) {
                                                        Color(0XFF33BD8C)
                                                    } else Color(0xFFEEEEEE),
                                                    shape = RoundedCornerShape(16.dp)
                                                )
                                                .padding(6.dp)
                                                .clickable {
                                                    if (SharedPreference.get(context).isLogin) {
                                                        packageDetail?.selected = index
                                                        durationId = duration._id
                                                        CustomLoader.showLoader(context)
                                                        val model = GymAddToCartRequest(
                                                            duration.duration,
                                                            packageDetail?.gymId.toString(),
                                                            packageDetail?._id.toString()
                                                        )
                                                        viewModel.gymPackageAddToCartApi(
                                                            SharedPreference.get(context).accessToken,
                                                            model
                                                        )
                                                    } else {
                                                        NumberLoginActivity.moveToRes = true
                                                        val intent = Intent(
                                                            context, NumberLoginActivity::class.java
                                                        )
                                                        context.startActivity(intent)
                                                    }
                                                }
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(18.dp)
                                                    .clip(CircleShape)
                                                    .background(Color.White)
                                                    .padding(4.dp)
                                            ) {
                                                Image(
                                                    painter = painterResource(id = R.drawable.calender_restaurant_package),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(12.dp)
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = "${duration.duration} Months",
                                                modifier = Modifier.padding(top = 3.dp),
                                                color = if (durationId == duration._id) Color.White else Color.Black,
                                                fontSize = 10.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                            )
                                        }
                                    }
                                }

                                /*
                                                                Row(modifier = Modifier.fillMaxWidth(),
                                                                    horizontalArrangement = Arrangement.spacedBy(8.dp))
                                                                {
                                                                    packageDetail?.durations?.forEach { duration ->

                                                                        Row(modifier = Modifier
                                                                            .background(
                                                                                color = if (durationId == duration._id) {
                                                                                    Color(0XFF33BD8C)
                                                                                }
                                                                                else Color(0xFFEEEEEE),
                                                                                shape = RoundedCornerShape(16.dp)
                                                                            )
                                                                            .padding(6.dp)
                                                                            .clickable {
                                                                                packageDetail?.selected = index
                                                                                durationId =
                                                                                    duration._id
                                                                                CustomLoader.showLoader(context)
                                                                                val model = GymAddToCartRequest(
                                                                                    duration.duration,
                                                                                    packageDetail?.gymId.toString(),
                                                                                    packageDetail?._id.toString()
                                                                                )
                                                                                viewModel.gymPackageAddToCartApi(
                                                                                    SharedPreference.get(
                                                                                        context
                                                                                    ).accessToken, model
                                                                                )

                                                                            }
                                                                        ) {
                                                                            Box(
                                                                                modifier = Modifier
                                                                                    .size(18.dp)
                                                                                    .clip(CircleShape)
                                                                                    .background(Color.White)
                                                                                    .padding(4.dp)
                                                                            ) {
                                                                                Image(
                                                                                    painter = painterResource(id = R.drawable.calender_restaurant_package),
                                                                                    contentDescription = null,
                                                                                    modifier = Modifier.size(12.dp)
                                                                                )
                                                                            }
                                                                            Spacer(modifier = Modifier.width(4.dp))

                                                                            Text(
                                                                                text = "${duration.duration} Months",
                                                                                modifier = Modifier.padding(top = 3.dp),
                                                                                color =  if (durationId == duration._id) Color.White else Color.Black,

                                                                              *//*  if (index == selectedIndex || selectedIndex == -1) {
                                                    if (packageDetail?.selected == index) Color.White else Color.Black
                                                } else Color.Black,*//*
                                                fontSize = 10.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                            )
                                        }
                                    }
                                }*/

                                Spacer(modifier = Modifier.height(6.dp))

                                Column(modifier = Modifier.padding(vertical = 6.dp)) {

                                    Text(text =packageDetail?.description ?: "",
                                        color = Color(0xFF9D9D9D),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                    Spacer(modifier = Modifier.height(6.dp))

                                    dottedLine()
                                    Spacer(modifier = Modifier.height(6.dp))

                                    Row {
                                        Text(text = stringResource(id = R.string.tc),
                                            color = Color(0xFF000000),
                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                            fontSize = 11.sp)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(text = packageDetail?.termAndCond?:"",
                                            color = Color(0xFF9D9D9D),
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                            fontSize = 12.sp)
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))

                                    Divider(color = Color(0xFFF6F6F6), thickness = 1.dp,
                                        modifier = Modifier.fillMaxWidth())
                                }
                            }
                        }
                    }
                    /***********Bottom Part**************/


                    if (viewModel.viewCartStatus.value == true) {
                        Divider(
                            color = Color(0xFFF6F6F6),
                            thickness = 3.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(elevation = 6.dp, shape = RectangleShape, clip = false))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFFFFFFF))
                                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom =  WindowInsets.navigationBars
                                    .asPaddingValues()
                                    .calculateBottomPadding()
                                    .takeIf { it > 0.dp } ?: 16.dp)
                                .align(Alignment.CenterHorizontally)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {

                                Column(
                                    modifier = Modifier.padding(
                                        horizontal = 10.dp,
                                        vertical = 10.dp
                                    )
                                ) {
                                    Text(
                                        text = stringResource(R.string.gym_package),
                                        color = Color(0xFF9D9D9D),
                                        fontSize = 12.sp,
                                        textAlign = TextAlign.Center,
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(
                                        modifier = Modifier,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {

                                        Text(
                                            text = "KD ${viewModel.packageAmount.value}",
                                            color = Color(0xFF051117),
                                            fontSize = 16.sp,
                                            textAlign = TextAlign.Center,
                                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                                        )
                                        
                                    }

                                }
                                Spacer(modifier = Modifier.weight(1f))
                                androidx.compose.material3.Button(
                                    onClick = {
                                        navHostController.navigate("gym_cart_screen")
                                    },
                                    modifier = Modifier
                                        .width(160.dp)
                                        .height(50.dp),
                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                        containerColor = Color(0XFF33BD8C)
                                    )
                                ) {
                                    Text(
                                        text = stringResource(id = R.string.view_cart),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        fontSize = 14.sp,
                                        color = Color.White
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

fun manageDurationOptions(durations: List<RestaurantDetailPackagesListResponse.Data.Duration>?): Pair<Boolean, Boolean> {
    var isWeeklyEnabled = false
    var isMonthlyEnabled = false

    durations?.forEach { item ->
        when (item.duration) {
            1 -> isWeeklyEnabled = true
            2 -> isMonthlyEnabled = true

        }
    }

    /*  if (durations?.size!!> 1) {
          Log.d("TAG", "manageDurationOptions: ${durations?.size}")
          isWeeklyEnabled = true
          isMonthlyEnabled = true
      }*/

    return Pair(isWeeklyEnabled, isMonthlyEnabled)
}


@Composable
fun DotsIndicator(totalDots: Int, selectedIndex: Int) {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(CircleShape)
            .padding(6.dp)) {
        for (index in 0 until totalDots) {
            IndicatorDotShow(isSelected = index == selectedIndex)
        }
    }
}

@Composable
fun CheckWorkingDaysPackage(workingDays: List<String?>): Boolean {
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

//availability
@SuppressLint("MissingInflatedId")
fun showAvailablity(context: Context) {
    val dialog = android.app.AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.availability_popup, null)
    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
    }.show()
}

@Composable
fun setStatubar(color: Color){
    val view = LocalView.current
    if (!view.isInEditMode) {
        LaunchedEffect(key1 = true) {
            val window = (view.context as Activity).window
            window.statusBarColor = color.toArgb()
        }
    }
}

data class ChildItem(val title: String, val description: String)

@Composable
fun IndicatorDotShow(isSelected: Boolean,
                     selectedColor: Color = Color(0xFF4AB1A2),
                     unselectedColor: Color = Color(0xFFDCDCDC)) {
    Box(modifier = Modifier
        .padding(4.dp)
        .size(8.dp)
        .clip(CircleShape)
        .background(if (isSelected) selectedColor else unselectedColor))
}