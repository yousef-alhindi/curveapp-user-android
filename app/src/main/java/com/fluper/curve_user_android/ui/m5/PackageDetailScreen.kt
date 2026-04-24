package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.FoodPackageRequest
import com.fluper.curve_user_android.response.RestaurantDetailPackagesListResponse
import com.fluper.curve_user_android.ui.AnimatedShimmerDetailPackage
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.calories
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.goalKey
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.dottedLine
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun PackageDetailScreen(context: Activity,
                        navHostController: NavHostController,
                        viewModel: FoodPackageViewModel,
                        orderViewModel: M1ViewModel) {

    val scope = rememberCoroutineScope()
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val restaurantDetailData by viewModel.restaurantPackageDetailResponse.observeAsState()
    val restaurantDetailPackagesListData by viewModel.restauranDetailPackagesListResponse.observeAsState()
    val foodPackageSingleSelectedCartResponse by viewModel.foodPackageSingleSelectedCartResponse.observeAsState()
    val highlightResponse by viewModel.responseResHighlight.observeAsState()
    val foodPackageAddCartRes  by viewModel.foodPackageAddCartResponse.observeAsState()
    val wishlistResponse  by viewModel.addWishlistResponse.observeAsState()
    var showBottomSheetMoreDetails by remember { mutableStateOf(false) }
    val sheetStateMoreDetails = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedIndexBottom by remember { mutableIntStateOf(0) }
    var isActive by remember { mutableStateOf(true) }
    var isWorkingDays by remember { mutableStateOf(true) }


    val packageId = if (context is OrderFoodActivity) (context as OrderFoodActivity).restaurantPackageId
    else if(context is BottomNavigationActivity) (context as BottomNavigationActivity).restaurantPackageId
    else (context as RastaurantBannerOfferScreen).restaurantPackageId
    Log.d("TAG", "PackageDetailScreenfff: ${navHostController.previousBackStackEntry}")

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        restaurantDetailData?.data=null
        viewModel.restaurantPackageDetailApi(packageId, BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString(), SharedPreference.get(context).accessToken)
        viewModel.restaurantDetailPackagesListApi(
            packageId,
            calories,goalKey,
            SharedPreference.get(context).accessToken)
        viewModel.foodPackageSingleSelectedCart(
            packageId,
            SharedPreference.get(context).accessToken)
        viewModel.httpGetResHighlight(SharedPreference.get(context).accessToken, packageId)
    }

    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false

            restaurantDetailData?.data=null
            viewModel.restaurantPackageDetailApi(packageId, BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString(), SharedPreference.get(context).accessToken)
            viewModel.restaurantDetailPackagesListApi(
                packageId,
                calories,goalKey,
                SharedPreference.get(context).accessToken)
            viewModel.foodPackageSingleSelectedCart(
                packageId,
                SharedPreference.get(context).accessToken)
            viewModel.httpGetResHighlight(SharedPreference.get(context).accessToken, packageId)
        }
    }

    if(wishlistResponse?.success==true){
        wishlistResponse?.success=false
        showToastC(context,wishlistResponse?.message?:"")
    }

    if(foodPackageAddCartRes?.success==true){
        foodPackageAddCartRes?.success =false
        viewModel.foodPackageSingleSelectedCart(packageId, SharedPreference.get(context).accessToken)
    }

    if (foodPackageSingleSelectedCartResponse?.success == true) {
        foodPackageSingleSelectedCartResponse?.success = false
        if (foodPackageSingleSelectedCartResponse?.data != null) {
            viewModel.packageSelected.value = foodPackageSingleSelectedCartResponse?.data?.duration.toString()
            viewModel.packageAmount.value = foodPackageSingleSelectedCartResponse?.data?.amount.toString()
            viewModel.packageId.value = foodPackageSingleSelectedCartResponse?.data?.packageId.toString()
            restaurantDetailPackagesListData?.data?.find { it._id == foodPackageSingleSelectedCartResponse?.data?.packageId }?.selected =
                foodPackageSingleSelectedCartResponse?.data?.duration
            if (foodPackageSingleSelectedCartResponse?.data?.amount != 0) {
                viewModel.viewCartStatus.value = true
            } else {
                viewModel.viewCartStatus.value = false
            }
        }
    }

    if (showBottomSheetMoreDetails) {
        ModalBottomSheet(
            onDismissRequest = {
                showBottomSheetMoreDetails = false
                scope.launch { sheetStateMoreDetails.hide() }
            },
            dragHandle = {},
            sheetState = sheetStateMoreDetails,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .background(
                        Color.White, shape = RoundedCornerShape(
                            topStart = 19.dp, topEnd = 19.dp
                        )
                    )) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .background(color = Color(0xFFF7F7F7))) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(start = 18.dp, top = 16.dp)
                                .size(18.dp)) {
                            Image(
                                painter = painterResource(id = R.drawable.back),
                                contentDescription = "Back Button",
                                modifier = Modifier
                                    .size(24.dp)
                                    .clickable {
                                        scope.launch {
                                            if (sheetStateMoreDetails.isVisible) {
                                                sheetStateMoreDetails.hide()
                                                showBottomSheetMoreDetails = false
                                            } else {
                                                showBottomSheetMoreDetails = true
                                                sheetStateMoreDetails.show()
                                            }
                                        }
                                    },
                            )
                        }

                        Text(
                            text = stringResource(R.string.filter_by),
                            fontSize = 14.sp,
                            color = Color(0xFF333333),
                            textAlign = TextAlign.Center,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            modifier = Modifier
                                .align(Alignment.Center)
                                .fillMaxWidth()
                                .padding(bottom = 8.dp))
                    }

                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 400.dp)) {
                        LazyColumn(modifier = Modifier
                            .fillMaxWidth()
                            .padding()) {
                            items(
                                restaurantDetailPackagesListData?.data?.get(selectedIndexBottom)?.categories?.size
                                    ?: 0) { index ->
                                val packageData =
                                    restaurantDetailPackagesListData?.data?.get(selectedIndexBottom)?.categories?.get(
                                        index)

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(35.dp)
                                            .background(color = Color(0xFFF6F6F6))) {
                                        Text(
                                            text = packageData?.category ?: "",
                                            color = Color(0xFF000000),
                                            fontSize = 16.sp,
                                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                            modifier = Modifier.padding(start = 16.dp, top = 8.dp))
                                    }

                                    Spacer(modifier = Modifier.height(8.dp))

                                    packageData?.totalItems?.forEach { item ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 4.dp, horizontal = 16.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween // Ensures spacing between text and image
                                        ) {
                                            Column(
                                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                                modifier = Modifier.weight(1f) // Allows the text section to take available space
                                            ) {
                                                Text(
                                                    text = item.itemName ?: "",
                                                    color = Color(0xFF000000),
                                                    fontSize = 12.sp,
                                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                    modifier = Modifier.padding(start = 16.dp))

                                                val moreStartIndex =
                                                    item.description.indexOf("More")
                                                val moreLength = "More".length

                                                Text(
                                                    text = buildAnnotatedString {
                                                        append(item.description)
                                                        if (moreStartIndex != -1) {
                                                            addStyle(
                                                                style = SpanStyle(
                                                                    color = Color(
                                                                        0xFF333333)),
                                                                start = moreStartIndex,
                                                                end = moreStartIndex + moreLength)
                                                        }
                                                        addStyle(style = SpanStyle(
                                                            color = Color(
                                                                0xFF9D9D9D)),
                                                            start = 0,
                                                            end = moreStartIndex.takeIf { it != -1 }
                                                                ?: item.description.length)
                                                    },
                                                    fontSize = 10.sp,
                                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                                    modifier = Modifier.padding(start = 16.dp),
                                                    maxLines = 2,
                                                    overflow = TextOverflow.Ellipsis)
                                            }

                                            AsyncImage(
                                                model = if (item.image.isNullOrEmpty()) R.drawable.image_restaurant else item.image,
                                                contentDescription = null,
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .width(60.dp)
                                                    .height(62.dp)
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(color = Color(0xFFD5D0D0)))
                                        }

                                        Spacer(modifier = Modifier.height(3.dp))
                                        Divider(
                                            thickness = 1.dp,
                                            modifier = Modifier.fillMaxWidth(),
                                            color = Color(0xFFF6F6F6))
                                        Spacer(modifier = Modifier.height(3.dp))
                                    }

                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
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
        } else
        {


    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {

        var isSelected by remember {
            mutableStateOf(
                restaurantDetailData?.data?.isWishlist ?: false)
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
        Log.e("dataa", restaurantDetailPackagesListData?.data?.map { it.selected }.toString())

        Column(modifier = Modifier.fillMaxSize()) {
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

                            Text(
                                text = stringResource(R.string.detail),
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

                        LaunchedEffect(restaurantDetailData?.data?.addressDetails?.resLogo) {
                            imageState.value = null // Clear the old image
                            imageState.value = restaurantDetailData?.data?.addressDetails?.resLogo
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
                                    viewModel.addRemoveWishListApi(
                                        packageId, SharedPreference.get(context).accessToken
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

                        if(restaurantDetailData?.data?.documents?.workingDays!=null) {
                            isWorkingDays = CheckWorkingDaysPackage(restaurantDetailData?.data?.documents?.workingDays?: emptyList())
                        }

                        Text(
                            text = restaurantDetailData?.data?.resName ?: "",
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
                            text = "10k+ Ratings",
                            color = Color(0xFF333333),
                            fontSize = 10.sp,
                            textAlign = TextAlign.Start,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                    }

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
                            text = "${String.format("%.2f", restaurantDetailData?.data?.distance?.toDouble())
                            }  kms",
                            color = Color(0xFF333333),
                            fontSize = 10.sp,
                            textAlign = TextAlign.Start,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    val pagerState = rememberPagerState(initialPage = 0, pageCount = {
                        highlightResponse?.data?.size ?: 0
                    })
                    val contentPadding = 16.dp  // Adjust content padding
                    val itemSpacing = 8.dp  // Adjust spacing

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
                                            .weight(1f) // Use weight to take up available space on the left side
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

                                    Image(
                                        painter = painterResource(id = R.drawable.offer_badge),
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

                items(restaurantDetailPackagesListData?.data?.size ?: 0) { index ->

                    val packageDetail = restaurantDetailPackagesListData?.data?.get(index)
                    Column(modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, top = 10.dp, end = 16.dp, bottom = 16.dp)
                        .background(Color.White, RoundedCornerShape(12.dp))
                        .clickable {}) {
                        if (restaurantDetailPackagesListData?.data?.get(index)?._id == foodPackageSingleSelectedCartResponse?.data?.packageId && selectedIndex == -1) {
                            restaurantDetailPackagesListData?.data?.get(index)?.selected =
                                foodPackageSingleSelectedCartResponse?.data?.duration
                        }
                        Box(modifier = Modifier.height(155.dp)) {
                            AsyncImage(
                                model = R.drawable.image_restaurant,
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

                        Column(modifier = Modifier.padding(vertical = 6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(
                                    text = packageDetail?.name ?: "",
                                    color = Color(0xFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    fontSize = 14.sp)

                                Text(
                                    text = stringResource(R.string.view_menu),
                                    fontSize = 12.sp,
                                    modifier = Modifier.clickable {
                                        if((restaurantDetailPackagesListData?.data?.get(index)?.categories?.get(0)?.totalItems?.size
                                                ?: 0) > 0){
                                            selectedIndexBottom = index
                                            showBottomSheetMoreDetails = true
                                        }else{
                                            showToastC(context,
                                                context.getString(R.string.no_menu_available))
                                        }

                                    },
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    color = Color(0xFF33BD8C))
                            }
                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = packageDetail?.description ?: "",
                                color = Color(0xFF9D9D9D),
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                            Spacer(modifier = Modifier.height(6.dp))

                            dottedLine()
                            Spacer(modifier = Modifier.height(6.dp))

                            Row {
                                Text(
                                    text = stringResource(R.string.t_c),
                                    color = Color(0xFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    fontSize = 11.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = packageDetail?.termsAndCondition ?: "",
                                    color = Color(0xFF9D9D9D),
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    fontSize = 12.sp)
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(55.dp)
                                    .background(
                                        color = Color(0XFFF6F6F6), shape = RoundedCornerShape(
                                            bottomStart = 12.dp, bottomEnd = 12.dp
                                        )
                                    )) {

                                val (isWeeklyEnabled, isMonthlyEnabled) = manageDurationOptions(
                                    packageDetail?.durations)

                                Row(
                                    modifier = Modifier.fillMaxHeight(),
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Box(modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .clickable {
                                            if (SharedPreference.get(context).isLogin) {
                                                if (isActive == true && isWorkingDays) {
                                                    if (isWeeklyEnabled) {
                                                        packageDetail?.selected = 1
                                                        selectedIndex = index
                                                        CustomLoader.showLoader(context)
                                                        val model = FoodPackageRequest(
                                                            packageDetail?._id.toString(),
                                                            packageDetail?.durations?.get(0)?._id.toString()
                                                        )

                                                        viewModel.foodPackageAddToCart(
                                                            SharedPreference.get(
                                                                context
                                                            ).accessToken, model
                                                        )
//                                                    viewModel.foodPackageSingleSelectedCart(
//                                                        packageId,
//                                                        SharedPreference.get(context).accessToken)
                                                        viewModel.viewCartStatus.value = true
                                                    } else {
                                                        showToastC(
                                                            context,
                                                            context.getString(R.string.weekly_package_is_not_available)
                                                        )
                                                    }
                                                } else {
                                                    showAvailablity(context)
                                                }
                                            } else {
                                                NumberLoginActivity.moveToRes = true
                                                val intent = Intent(
                                                    context, NumberLoginActivity::class.java
                                                )
                                                context.startActivity(intent)
                                            }
                                        }, contentAlignment = Alignment.Center) {
                                        Text(
                                            text = stringResource(R.string.weekly),
                                            color = if (index == selectedIndex || selectedIndex == -1) {
                                                if (packageDetail?.selected == 1) Color(0xFFEA4335) else Color.Black
                                            } else Color.Black,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            fontSize = 14.sp)
                                    }

                                    Divider(
                                        thickness = 1.dp,
                                        modifier = Modifier
                                            .padding(top = 8.dp, bottom = 8.dp)
                                            .fillMaxHeight()
                                            .width(1.dp),
                                        color = Color(0xFFE1E1E1))

                                    Box(modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .clickable {
                                            val durationIndex =
                                                packageDetail?.durations?.lastIndex ?: 0

                                            if (isActive == true && isWorkingDays)
                                                if (isMonthlyEnabled) {
                                                    packageDetail?.selected = 2
                                                    selectedIndex = index
                                                    CustomLoader.showLoader(context)
                                                    val model = FoodPackageRequest(
                                                        packageDetail?._id.toString(),
                                                        packageDetail?.durations?.get(durationIndex)?._id.toString()
                                                    )

                                                    viewModel.foodPackageAddToCart(
                                                        SharedPreference.get(
                                                            context
                                                        ).accessToken, model
                                                    )
                                                    viewModel.foodPackageSingleSelectedCart(
                                                        packageId,
                                                        SharedPreference.get(context).accessToken
                                                    )
                                                    viewModel.viewCartStatus.value = true
                                                } else {
                                                    showToastC(
                                                        context,
                                                        context.getString(R.string.monthly_package_is_not_available)
                                                    )
                                                }
                                            else {
                                                showAvailablity(context)
                                            }

                                        }, contentAlignment = Alignment.Center) {
                                        Text(
                                            text = stringResource(R.string.monthly),
                                            color = if (selectedIndex == index || selectedIndex == -1) {
                                                if (packageDetail?.selected == 2) Color(0xFFEA4335) else Color.Black
                                            } else Color.Black,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            fontSize = 14.sp)
                                    }
                                }
                            }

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
                        .shadow(
                            elevation = 6.dp, shape = RectangleShape, clip = false
                        ))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFFFFF))
                        .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom =     max(
                            WindowInsets.systemBars
                                .asPaddingValues()
                                .calculateBottomPadding(),
                            16.dp
                        ))
                        .align(Alignment.CenterHorizontally)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {

                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                            Text(
                                text = stringResource(R.string.weekly_diet_package),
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
                                    text = "KD ${viewModel.packageAmount.value}",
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
                                navHostController.navigate("package_cart_screen")
                            },
                            modifier = Modifier
                                .width(160.dp)
                                .height(50.dp),
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = Color(0XFF33BD8C))) {
                            Text(
                                text = stringResource(R.string.view_cart),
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