package com.fluper.curve_user_android.ui.m7

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.fontscaling.MathUtils.lerp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.GetSupplementSellerListResponse
import com.fluper.curve_user_android.ui.AnimatedShimmerOrder
import com.fluper.curve_user_android.ui.home.Enums
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.home.orderfood.horizontalSpacer
import com.fluper.curve_user_android.ui.home.orderfood.imageViewTint
import com.fluper.curve_user_android.ui.home.orderfood.priceSheetDuplicate
import com.fluper.curve_user_android.ui.home.orderfood.ratingSheetDuplicate
import com.fluper.curve_user_android.ui.home.orderfood.render
import com.fluper.curve_user_android.ui.home.orderfood.textViewBold
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.InternetConnection
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.google.type.LatLng
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@Composable
fun SupplementMainScreen1(viewModel: SupplementsViewModel,navHostController: NavHostController){
    val context = LocalContext.current
    val supplementData by viewModel.supplementPageResponse.observeAsState()
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
            homePageSupplementApi(viewModel, context, "")
        }
    }

    LaunchedEffect(key1 = Unit) {
        homePageSupplementApi(viewModel, context, "")
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center)
    {
        if ((supplementData?.data?.size ?: 0) > 0) {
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
                        contentColor = colorResource(id = R.color.green))
                }) {
                SupplementsMainScreen(viewModel,navHostController)
            }

        } else {
            if (InternetConnection.checkConnection(context)) {
                val isLoading = supplementData?.data == null || supplementData?.data.isNullOrEmpty()
                if(isLoading) {
                    Column {
                        repeat(4) {
                            AnimatedShimmerOrder()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SupplementsMainScreen(viewModel: SupplementsViewModel,navController: NavHostController) {
    val context = LocalContext.current
    var verticalScroll= rememberScrollState()
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }
    val supplementData by viewModel.supplementPageResponse.observeAsState()
    val supplementAllSellersData  by viewModel.supplementAllPageResponse.observeAsState()

    // Launch API call
    /*LaunchedEffect(key1 = Unit) {
        homePageSupplementApi(viewModel, context, "")
    }
*/
    if (refreshStatus) {
        LaunchedEffect(Unit) {
                kotlinx.coroutines.delay(2000)
                isRefreshing = false
                homePageSupplementApi(viewModel, context, "")
        }
    }

    viewModel.logout.observe((context as ComponentActivity)){
        if (it){
            SharedPreference.get(context).isLogin=false
            val intent = Intent(context, NumberLoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            context.startActivity(intent)
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier
            .fillMaxSize()
            .verticalScroll(verticalScroll)
            .background(color = colorResource(id = R.color.white))) {
            SearchRestaurantSupplements(viewModel = viewModel, context = context, navController)
            FilterRowDuplicate(context1 = context, viewModel = viewModel)
//            Spacer(modifier = Modifier.height(12.dp))
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                if ((supplementData?.data?.size?:0) > 0) {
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
                                contentColor = colorResource(id = R.color.green)) }) {
                        renderData(context as Activity, viewModel,supplementData?.data, navController)
                    }
                }
                /*else {
                    if (InternetConnection.checkConnection(context)) {
                        CircularProgressIndicator(color = colorResource(id = R.color.app_color))
                    }
                }*/
            }
        }
    }
}

fun homePageSupplementApi(viewModel: SupplementsViewModel, context: Context, filter: String) {
    Log.d("TAG", "homePageApi Lat: ${BottomNavigationActivity.lat}, ${BottomNavigationActivity.lng}")
    if (NetworkUtil.isConnectionAvailable(context)) {
        viewModel.getSupplementSellerRestaurant(SharedPreference.get(context).accessToken, BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString(), "")
    }
}

@Composable
fun renderData(context: Activity, viewModel: SupplementsViewModel, data:List<GetSupplementSellerListResponse.Data>?, navHostController: NavHostController){
    val supplementAllSellersData  by viewModel.supplementAllPageResponse.observeAsState()
    val wishlist by viewModel.addWishListSupplementResponse.observeAsState()

    if(wishlist?.success==true){
        wishlist?.success=false
        showToastC(context,wishlist?.message?:"")
    }
    Column(modifier = Modifier
        .padding(start = 8.dp, top = 8.dp, bottom = 8.dp)
        .fillMaxSize()) {

        repeat(data?.size?:0) { it ->
            CategoryTypeSupplements(data?.get(it)?.categoryName.toString(),
                data?.get(it),viewModel,context,navHostController)
        }

        Spacer(modifier = Modifier.height(12.dp))
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(
                interactionSource = MutableInteractionSource(), indication = null, enabled = true) {
                navHostController.navigate("supplements_rest_screen")
            })
        {
            Text(text ="All Sellers To Explore(${supplementAllSellersData?.data?.size})",
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                color = Color(0xFF333333))
           /* Image(painter = painterResource(id = R.drawable.next_1),
                contentDescription = "",
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true) {
                        *//*(context as OrderFoodActivity).restIDCategories =
                            data?.get(it)?._id.toString()*//*
                        navHostController.navigate("supplements_rest_screen")
                    })*/
        }

        LazyColumn(modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 2000.dp)
            .padding())
        {
            val lastIndex = supplementAllSellersData?.data?.lastIndex?:0
            items(supplementAllSellersData?.data?.size?:0) { index ->
                val isLastItem = index == lastIndex
                val itemPadding = if (isLastItem) 12.dp else 12.dp
                val restaurantData = supplementAllSellersData?.data?.get(index)

                Column(modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp, start = 16.dp, end = itemPadding)
                    .clickable {
                        (context as OrderFoodActivity).supplementPackageId =
                            restaurantData?._id.toString()
                        (context as OrderFoodActivity).selectedIdSupplement =
                            restaurantData?._id.toString()
                        (context as OrderFoodActivity).distanceSupplement =
                            restaurantData?.distanceInKm.toString() ?: "0"
                        navHostController.navigate("supplements_detail_screen")
                    }) {

                    Column(modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 5.dp)) {
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .height(145.dp)) {

                            AsyncImage(
                                model = if(restaurantData?.addressDetails?.supLogo.isNullOrEmpty()) R.drawable.supplement else restaurantData?.addressDetails?.supLogo,
                                contentDescription = "",
                                contentScale = ContentScale.FillBounds,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(color = Color(0xFFD5D0D0))
                                    .height(135.dp))

                            Row(
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .padding(20.dp)
                                    .background(
                                        Color.White, shape = RoundedCornerShape(12.dp))
                                    .padding(7.dp)
                                    .align(Alignment.BottomEnd)) {
                                Image(
                                    painter = painterResource(id = R.drawable.delivery_charge),
                                    contentDescription = "")

                                Spacer(modifier = Modifier.width(5.dp))
                                Text(
                                    text = "KD ${restaurantData?.deliveryAmount?:0}",
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    color = Color(0xFF333333))
                            }

                             var icon by remember { mutableStateOf(restaurantData?.isWishlist) }
                             if (restaurantData?.isWishlist == true){
                                 icon=true
                             }
                             else{
                                 icon=false
                             }

                            Box(modifier = Modifier
                                .padding(start = 16.dp, top = 16.dp)
                                .background(
                                    color = Color(0xFF37B185), shape = RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.TopStart) {

                                /*var valueDisplay: String = "BUY 1 GET 1 OFF"
                                if (restaurantData?.offerRef?.offerId?.percentDiscountValue != 0) {
                                    valueDisplay = "GET ${restaurantData?.offerRef?.offerId?.percentDiscountValue}% OFF"
                                } else if (restaurantData?.offerRef?.offerId?.flatDiscountValue != 0) {
                                    valueDisplay = "GET ${restaurantData?.offerRef?.offerId?.flatDiscountValue} FLAT OFF"
                                } else {
                                    valueDisplay = "BUY 1 GET 1 OFF"
                                }

                                if(!valueDisplay.contains("null")) {
                                    Text(
                                        text = valueDisplay,
                                        modifier = Modifier.padding(8.dp),
                                        fontSize = 8.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0XFFFFFFFF))
                                }*/
                            }

                            if (SharedPreference.get(context).isLogin) {
                                Image(painter = painterResource(if (icon == true) R.drawable.faavourite_active else R.drawable.faavourite_inactive),
                                    contentDescription = "",
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(10.dp)
                                        .background(
                                            shape = CircleShape, color = Color(0xFFF5F5F5))
                                        .padding(5.dp)
                                        .clickable {
                                            CustomLoader.showLoader(context as Activity)
                                            Log.d("TAG", "renderData:Data ${restaurantData?._id} ")
                                            CustomLoader.showLoader(context as Activity)
                                            viewModel.addWishlistSupplment(
                                                SharedPreference.get(context).accessToken,
                                                restaurantData?._id.toString(),
                                                SharedPreference.get(context).userID)

                                            if (icon == true) {
                                                icon = false
                                            } else {
                                                icon = true
                                            }
                                            restaurantData?.isWishlist = icon as Boolean
                                        }
                                )
                            }
                        }

                        Column(modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(
                                    text = restaurantData?.name?:"",
                                    color = Color(0xFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    fontSize = 14.sp)
                                Spacer(modifier = Modifier.height(5.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier) {
                                    Image(
                                        painter = painterResource(id = R.drawable.rating_star),
                                        contentDescription = "")

                                    Text(
                                        text = "4.3",
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(start = 5.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0xFF1D815D))

                                    /*VerticalDivider(
                                        thickness = 0.5.dp,
                                        color = Color(0xFF707070),
                                        modifier = Modifier
                                            .height(12.dp)
                                            .padding(horizontal = 8.dp))
                                    Text(
                                        text = "${String.format("%.2f", restaurantData?.distanceInKm?.toDouble())}  kms",
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        fontSize = 12.sp)*/
                                }
                            }

                            /* val resCategoryNames = restaurantData?.resCategory?.map { it.cuisineName }?.joinToString("  |  ")

                             Text(modifier = Modifier.padding(top = 4.dp),
                                 text = if (resCategoryNames.toString() != "null") "$resCategoryNames" else "",
                                 fontSize = 10.sp,
                                 fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                 color = Color(0xFF8F8F8F))*/

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(top = 5.dp)) {
                                Image(
                                    painter = painterResource(id = R.drawable.rating_star), contentDescription = "")

                                androidx.compose.material3.Text(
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
                                androidx.compose.material3.Text(
                                    text = "${String.format("%.2f", restaurantData?.distanceInKm?.toDouble())} kms",
                                    color = Color(0xFF333333),
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    fontSize = 12.sp)
                            }

                           /* Text(modifier = Modifier.padding(top = 4.dp),
                                text = "Sponsored",
                                fontSize = 10.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0xFF444444))*/

                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerBannerDisplayRestaurantSupplement(getBanner: List<GetSupplementSellerListResponse.Data.Banner>?,
                                           context: Activity
) {
    val itemSpacing = 12.dp
    val contentPadding by remember { mutableStateOf(if ((getBanner?.size ?: 0) < 2) 16.dp else 20.dp) }
    val actualSize = getBanner?.size ?: 0
    val infinitePageCount = if (actualSize > 0) Int.MAX_VALUE else 0

    val pagerState = rememberPagerState(initialPage = infinitePageCount / 2,
        pageCount = {
            if ((getBanner?.size ?: 0) > 1) infinitePageCount else getBanner?.size ?: 0
        }
    )

    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxWidth())
    {
        Spacer(Modifier.height(8.dp))

        HorizontalPager(state = pagerState,
            modifier = Modifier,
            flingBehavior = PagerDefaults.flingBehavior(
                state = pagerState,
                snapPositionalThreshold = 0.1f),
            contentPadding = PaddingValues(horizontal = contentPadding),
            pageSpacing = itemSpacing) { page ->
            val actualPage = if (actualSize > 0) page % actualSize else 0
            val banner = getBanner?.get(actualPage)

            if (actualSize == 1) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(model =banner?.image,
                        contentDescription = "Image ${banner?.name}",
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(color = Color(0xFFD5D0D0)))
                    var valueDisplay: String = "BUY 1 GET 1 OFF"
                     if (banner?.offerRef?.percentDiscountValue != 0) {
                         valueDisplay = "GET ${banner?.offerRef?.percentDiscountValue}% OFF"
                     } else if (banner?.offerRef?.flatDiscountValue != 0) {
                         valueDisplay = "GET ${banner?.offerRef?.flatDiscountValue} FLAT OFF"
                     } else {
                         valueDisplay = "BUY 1 GET 1 OFF"
                     }

                    Column(
                        modifier = Modifier
                            .padding(start = 20.dp)
                            .align(Alignment.TopStart))
                    {
                        Spacer(modifier = Modifier.height(30.dp))
                        Text(
                            text = valueDisplay,
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                            color = Color.White)
                        Box(modifier = Modifier.width(160.dp)) {
                            Text(
                                text = "${banner?.name}",
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 11.sp,
                                color = Color.White,
                                modifier = Modifier.padding(top = 8.dp))
                        }
                        Spacer(modifier = Modifier.height(26.dp))

                        Box(
                            modifier = Modifier
                                .clickable {
                                    val intent = Intent(context, RastaurantBannerOfferScreenSupplement::class.java)
                                    intent.putExtra("offer_id", banner?.offerRef?._id)
                                    intent.putExtra("packageClick", "supp")
                                    context.startActivity(intent)
                                }
                                .background(color = Color(0xFF33BD8C), shape = CircleShape), contentAlignment = Alignment.Center) {
                            Text(text = stringResource(R.string.order_now),
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color.White)
                        }
                    }
                }
            } else {
                val pageOffset =
                    ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction).absoluteValue
                val scale = lerp(0.85f, 1f, 1 - pageOffset.coerceIn(0f, 1f))
                val animatedScale = animateFloatAsState(targetValue = scale).value

                Box(modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 0.dp)
                ) {
                    AsyncImage(model = banner?.image,
                        contentDescription = "Image $actualPage",
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(color = Color(0xFFD5D0D0))
                            .clickable(
                                interactionSource = MutableInteractionSource(),
                                indication = null,
                                enabled = true) {
                                scope.launch {
                                    pagerState.animateScrollToPage(page)
                                }
                            })

                    var valueDisplay: String = "BUY 1 GET 1 OFF"
                    if (banner?.offerRef?.percentDiscountValue != 0) {
                        valueDisplay = "GET ${banner?.offerRef?.percentDiscountValue}% OFF"
                    } else if (banner?.offerRef?.flatDiscountValue != 0) {
                        valueDisplay = "GET ${banner?.offerRef?.flatDiscountValue} FLAT OFF"
                    } else {
                        valueDisplay = "BUY 1 GET 1 OFF"
                    }
                    Column(
                        modifier = Modifier
                            .padding(start = 20.dp)
                            .align(Alignment.TopStart)) {
                        Spacer(modifier = Modifier.height(30.dp))
                        Text(text = valueDisplay,
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                            color = Color.White)
                        Box(modifier = Modifier.width(160.dp)) {
                            Text(text = "${banner?.name}",
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 11.sp,
                                color = Color.White,
                                modifier = Modifier.padding(top = 8.dp))
                        }
                        Spacer(modifier = Modifier.height(30.dp))
                        val context = LocalContext.current
                        Box(modifier = Modifier
                            .background(color = Color(0XFF7EA269), shape = CircleShape)
                            .clickable {
                                val intent = Intent(
                                    context,
                                    RastaurantBannerOfferScreenSupplement::class.java)
                                intent.putExtra("offer_id", banner?.offerRef?._id)
                                intent.putExtra("packageClick", "supp")
                                context.startActivity(intent)
                            }, contentAlignment = Alignment.BottomEnd) {
                            Text(text = stringResource(R.string.order_now),
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun CategoryTypeSupplements(categoryType: String,
                            dataListItem: GetSupplementSellerListResponse.Data?,
                            viewModel: SupplementsViewModel,
                            context: Activity,
                            navHostController: NavHostController)
{
    Column(modifier = Modifier.fillMaxWidth())
    {
        Log.d("TAG", "renderDataRes: ${dataListItem}")
        Spacer(Modifier.height(12.dp))
        if(categoryType== Enums.CategoryType.CATEGORY_BANNER.resType){
            PagerBannerDisplayRestaurantSupplement(dataListItem?.banners,context)
        }else
        {
            if ((dataListItem?.supplementSellers?.size ?: 0) > 0) {
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true) {
                        (context as OrderFoodActivity).supplementIDCategories =
                            dataListItem?._id.toString()
                        navHostController.navigate("supplements_rest_screen")
                    }) {
                    Text(
                        text = dataListItem?.categoryName?:"",
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        color = Color(0xFF333333))
                    Image(painter = painterResource(id = R.drawable.next_1),
                        contentDescription = "",
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .clickable(
                                interactionSource = MutableInteractionSource(),
                                indication = null,
                                enabled = true) {
                                (context as OrderFoodActivity).supplementIDCategories =
                                    dataListItem?._id.toString()
                                navHostController.navigate("supplements_rest_screen")
                            })
                }
            }

            if ((dataListItem?.supplementSellers?.size ?: 0) > 0)
            {
                LazyRow(modifier = Modifier
                    .fillMaxWidth()
                    .padding())
            {
                val lastIndex = dataListItem?.supplementSellers?.lastIndex?:0
                items(dataListItem?.supplementSellers?.size?:0) { index ->
                    val isLastItem = index == lastIndex
                    val itemPadding = if (isLastItem) 12.dp else 0.dp
                    val restaurantData = dataListItem?.supplementSellers?.get(index)
                    Column(modifier = Modifier
                        .width(262.dp)
                        .padding(top = 0.dp, start = 16.dp, end = itemPadding)
                        .clickable {
                            (context as OrderFoodActivity).supplementPackageId =
                                restaurantData?._id.toString()
                            (context as OrderFoodActivity).selectedIdSupplement =
                                restaurantData?._id.toString()
                            (context as OrderFoodActivity).distanceSupplement =
                                restaurantData?.distanceInKm.toString() ?: "0"

                            navHostController.navigate("supplements_detail_screen")
                        }) {

                        Column(modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 5.dp)) {
                            Box(modifier = Modifier
                                .fillMaxWidth()
                                .height(145.dp)) {

                                AsyncImage(model = if(restaurantData?.addressDetails?.supLogo.isNullOrEmpty()) R.drawable.supplement else restaurantData?.addressDetails?.supLogo,
                                    contentDescription = "",
                                    contentScale = ContentScale.FillBounds,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(color = Color(0xFFD5D0D0))
                                        .height(135.dp))

                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .padding(20.dp)
                                        .background(
                                            Color.White, shape = RoundedCornerShape(12.dp))
                                        .padding(7.dp)
                                        .align(Alignment.BottomEnd)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.delivery_charge),
                                        contentDescription = "")

                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = "KD ${restaurantData?.deliveryAmount?:0}",
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0xFF333333))
                                }

                                var icon by remember { mutableStateOf(restaurantData?.isWishlist) }
                                if (restaurantData?.isWishlist == true){
                                    icon=true
                                }
                                else{
                                    icon=false
                                }

                                Box(modifier = Modifier
                                    .padding(start = 16.dp, top = 16.dp)
                                    .background(
                                        color = Color(0xFF37B185), shape = RoundedCornerShape(8.dp)),
                                    contentAlignment = Alignment.TopStart) {

                                    /*var valueDisplay: String = "BUY 1 GET 1 OFF"
                                    if (restaurantData?.offerRef?.offerId?.percentDiscountValue != 0) {
                                        valueDisplay = "GET ${restaurantData?.offerRef?.offerId?.percentDiscountValue}% OFF"
                                    } else if (restaurantData?.offerRef?.offerId?.flatDiscountValue != 0) {
                                        valueDisplay = "GET ${restaurantData?.offerRef?.offerId?.flatDiscountValue} FLAT OFF"
                                    } else {
                                        valueDisplay = "BUY 1 GET 1 OFF"
                                    }

                                   *//* if(!valueDisplay.contains("null")) {
                                        Text(
                                            text = valueDisplay,
                                            modifier = Modifier.padding(8.dp),
                                            fontSize = 8.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            color = Color(0XFFFFFFFF))
                                    }*/
                                }

                                if (SharedPreference.get(context).isLogin) {
                                    Image(painter = painterResource(if (icon == true) R.drawable.faavourite_active else R.drawable.faavourite_inactive),
                                        contentDescription = "",
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(10.dp)
                                            .background(
                                                shape = CircleShape, color = Color(0xFFF5F5F5))
                                            .padding(5.dp)
                                            .clickable {
                                                Log.d(
                                                    "TAG",
                                                    "CategoryTypeSupplements:GG ${restaurantData?._id}")
                                                CustomLoader.showLoader(context as Activity)
                                                viewModel.addWishlistSupplment(
                                                    SharedPreference.get(context).accessToken,
                                                    restaurantData?._id.toString(),
                                                    SharedPreference.get(context).userID)

                                                if (icon == true) {
                                                    icon = false
                                                } else {
                                                    icon = true
                                                }
                                                restaurantData?.isWishlist = icon as Boolean
                                            }
                                    )
                                }
                            }

                            Column(modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(
                                        text = restaurantData?.name?:"",
                                        color = Color(0xFF000000),
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                        fontSize = 14.sp)
                                    Spacer(modifier = Modifier.height(5.dp))
                                }

                                /* val resCategoryNames = restaurantData?.resCategory?.map { it.cuisineName }?.joinToString("  |  ")

                                 Text(modifier = Modifier.padding(top = 4.dp),
                                     text = if (resCategoryNames.toString() != "null") "$resCategoryNames" else "",
                                     fontSize = 10.sp,
                                     fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                     color = Color(0xFF8F8F8F))*/

                                Row(verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(top = 5.dp)) {

                                    Image(painter = painterResource(id = R.drawable.rating_star), contentDescription = "")

                                    androidx.compose.material3.Text(text = "4.3",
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
                                    androidx.compose.material3.Text(
                                        text = "${String.format("%.2f", restaurantData?.distanceInKm?.toDouble())} kms",
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        fontSize = 12.sp)
                                }

                               /* Text(modifier = Modifier.padding(top = 4.dp),
                                    text = "Sponsored",
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    color = Color(0xFF444444))*/

                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider(thickness = 1.dp, color = Color(0XFFE8E8E8),
                    modifier = Modifier.height(12.dp).padding(horizontal = 8.dp, vertical = 8.dp))
        }else {
           /* Box(
                    modifier = Modifier
                        .height(100.dp)
                        .fillMaxWidth()
                        .background(color = Color(0xFFDAF4EB)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No Restaurant Found",
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 15.sp,
                        textAlign = TextAlign.Center
                    )
                }*/
            }
        }
    }
}

@Composable
fun FilterRowDuplicate(context1: Context, viewModel: SupplementsViewModel) {
    val filters = listOf(stringResource(R.string.rating), stringResource(R.string.price))

    LazyRow(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items(filters.size) { index ->
            val filter = filters[index]
            Row(

                modifier = Modifier
                    .background(Color(0xFFF8F8F8), shape = RoundedCornerShape(14.dp))
                    .padding(horizontal = 15.dp, vertical = 5.dp)
                    .clickable {
                        /*when (filter) {
                            "Rating" -> ratingSheetDuplicate(context1)
                            "Price" -> priceSheetDuplicate(context1)
                        }*/
                    }) {
               /* if (!viewModel.filterList.isNullOrEmpty() && index == 2) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(color = Color.Red, shape = CircleShape))
                }*/
                textViewBold(text = filter, fontSize = 12, color = R.color.black)
                horizontalSpacer(value = 5)
                imageViewTint(image = R.drawable.dropdown, tint = R.color.black)
            }
        }
    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun SearchRestaurantSupplements(viewModel: SupplementsViewModel, context: Context, navController: NavHostController) {
    var search by remember { mutableStateOf("") }
    var showSearch by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = MutableInteractionSource(),
                    indication = null,
                    enabled = true) {
                    navController.navigate("supplements_main_search_screen")
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .padding(top = 16.dp, bottom = 16.dp)
                    .background(color = Color(0xFFF8F8F8), shape = RoundedCornerShape(12.dp))
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true) {
                        navController.navigate("supplements_main_search_screen")
                    }
                    .padding(horizontal = 8.dp, vertical = 16.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.search),
                    contentDescription = "",
                    modifier = Modifier.padding(start = 8.dp)
                )
                Text(
                    text = stringResource(R.string.search_restaurant_food),
                    fontSize = 10.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    color = Color(0xFFAEAEAE))
            }
        }
    }
}