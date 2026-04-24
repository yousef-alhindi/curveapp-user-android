package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.util.Log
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.fontscaling.MathUtils.lerp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.RestaurantPackageListResponse
import com.fluper.curve_user_android.ui.AnimatedShimmerOrder
import com.fluper.curve_user_android.ui.home.Enums
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.calories
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.goalKey
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.InternetConnection
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@Composable
fun RestaurantPackage(navHostController: NavHostController,viewModel:FoodPackageViewModel,context:Activity){
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
        }
    }

    val restaurantPackageListData by viewModel.restaurantPackageListResponse.observeAsState()
    Log.d("TAG", "RestaurantPackage:Calories ${calories},${goalKey}")
    LaunchedEffect(Unit) {
        Log.d("TAG", "RestaurantPackage: Api ht ${viewModel.caloricIntake.value}")
        if (NetworkUtil.isConnectionAvailable(context)) {
            viewModel.restaurantPackageListApi(BottomNavigationActivity.lng.toString(), BottomNavigationActivity.lat.toString(), "",
                calories, goalKey,SharedPreference.get(context).accessToken)
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if ((restaurantPackageListData?.data?.size ?: 0) > 0) {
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
                renderData(context, viewModel, restaurantPackageListData?.data, navHostController)
            }
        } else {
            if (InternetConnection.checkConnection(context)) {
                CircularProgressIndicator(color = colorResource(id = R.color.app_color))
            }

           /* if (InternetConnection.checkConnection(context)) {
                val isLoading = restaurantPackageListData?.data == null || restaurantPackageListData?.data.isNullOrEmpty()
                if(isLoading) {
                    Column {
                        repeat(4) {
                            AnimatedShimmerOrder()
                        }
                    }
                }

            }*/
        }
    }
}


@Composable
fun renderData(context:Activity,viewModel: FoodPackageViewModel,data:List<RestaurantPackageListResponse.Data>?,navHostController: NavHostController){
    Column(modifier = Modifier
        .padding(start = 8.dp, top = 8.dp, bottom = 8.dp)
        .fillMaxSize()) {
        repeat(data?.size?:0) { it ->
            CategoryType(viewModel,context,navHostController,it,data)
        }
    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun CategoryType(viewModel: FoodPackageViewModel,
                 context: Activity,
                 navHostController:NavHostController,
                 it:Int,
                 data: List<RestaurantPackageListResponse.Data>?) {
    Column(modifier = Modifier.fillMaxWidth())
    {
        Spacer(Modifier.height(12.dp))
        if(data?.get(it)?.categoryName== Enums.CategoryType.CATEGORY_BANNER.resType){
            PagerBannerDisplayRestaurant(data[it].banners)
        }else{
            Box(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clickable(
                    interactionSource = MutableInteractionSource(),
                    indication = null,
                    enabled = true) {
                    (context as OrderFoodActivity).restIDCategories = data?.get(it)?._id.toString()
                    navHostController.navigate("restaurant_package_category")
                })
            {
                Text(text = data?.get(it)?.categoryName?:"",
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
                            (context as OrderFoodActivity).restIDCategories =
                                data?.get(it)?._id.toString()
                            navHostController.navigate("restaurant_package_category")
                        })
            }

            LazyRow(modifier = Modifier
                .fillMaxWidth()
                .padding())
            {
                val lastIndex = data?.get(it)?.restaurants?.lastIndex?:0
                items(data?.get(it)?.restaurants?.size?:0) { index ->
                    val isLastItem = index == lastIndex
                    val itemPadding = if (isLastItem) 12.dp else 0.dp
                    val restaurantData = data?.get(it)?.restaurants?.get(index)

                    Column(modifier = Modifier
                        .width(262.dp)
                        .padding(top = 0.dp, start = 16.dp, end = itemPadding)
                        .clickable {
                            (context as OrderFoodActivity).restaurantPackageId = restaurantData?._id.toString()
                            navHostController.navigate("package_details")
                        }) {

                        Column(modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 5.dp)) {
                            Box(modifier = Modifier
                                .fillMaxWidth()
                                .height(145.dp)) {

                                AsyncImage(
                                    model = if(restaurantData?.addressDetails?.resLogo.isNullOrEmpty()) R.drawable.image_restaurant else restaurantData?.addressDetails?.resLogo,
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

                                    var valueDisplay: String = ""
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
                                    }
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
                                                viewModel.addRemoveWishListApi(
                                                    restaurantData?._id.toString(),
                                                    SharedPreference.get(context).accessToken)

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
                                        text = restaurantData?.resName?:"",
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

                                Text(
                                    modifier = Modifier.padding(top = 4.dp),
                                    text = stringResource(R.string.weekly_monthly),
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    color = Color(0xFF8F8F8F))

                                Text(modifier = Modifier.padding(top = 4.dp),
                                    text = stringResource(R.string.sponsored),
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    color = Color(0xFF444444))

                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerBannerDisplayRestaurant(getBanner: List<RestaurantPackageListResponse.Data.Banner>?) {
    val itemSpacing = 12.dp  // Adjust spacing
    val contentPadding by remember {
        mutableStateOf(
            if ((getBanner?.size ?: 0) < 2) 16.dp else 20.dp)
    }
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
                    AsyncImage(model = banner?.image,
                        contentDescription = "Image ${banner?.name}",
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(color = Color(0xFFD5D0D0)))
                    var valueDisplay: String = ""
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
                            modifier = Modifier.background(
                                color = Color(0xFF33BD8C),
                                shape = CircleShape), contentAlignment = Alignment.Center) {
                            Text(
                                text = stringResource(R.string.order_now),
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color.White)
                        }
                    }
                }
            } else {
                // Scaling logic for multiple banners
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

                    var valueDisplay: String = ""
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
                                val intent =
                                    Intent(context, RastaurantBannerOfferScreen::class.java)
                                intent.putExtra("offer_id", banner?.offerRef?._id)
                                intent.putExtra("packageClick", "yes")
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