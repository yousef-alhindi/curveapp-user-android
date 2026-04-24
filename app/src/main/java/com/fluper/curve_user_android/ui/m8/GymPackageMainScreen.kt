package com.fluper.curve_user_android.ui.m8

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.fontscaling.MathUtils.lerp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.GenderFilterLayoutBinding
import com.fluper.curve_user_android.response.GetSupplementSellerListResponse
import com.fluper.curve_user_android.response.GymHomePageResponse
import com.fluper.curve_user_android.ui.AnimatedShimmerOrder
import com.fluper.curve_user_android.ui.home.Enums
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.home.orderfood.horizontalSpacer
import com.fluper.curve_user_android.ui.home.orderfood.imageViewTint
import com.fluper.curve_user_android.ui.home.orderfood.priceSheetDuplicate
import com.fluper.curve_user_android.ui.home.orderfood.ratingSheetDuplicate
import com.fluper.curve_user_android.ui.home.orderfood.textViewBold
import com.fluper.curve_user_android.ui.m7.RastaurantBannerOfferScreenSupplement
import com.fluper.curve_user_android.ui.m7.homePageSupplementApi
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.InternetConnection
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.google.android.material.bottomsheet.BottomSheetDialog
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@Composable
fun GymPackageMainScreen(viewModel: GymViewModel, navHostController: NavHostController){
    val context = LocalContext.current
    val supplementData by viewModel.gymHomePageResponse.observeAsState()

    LaunchedEffect(key1 = Unit) {
        homePageGymApi(viewModel, context, "")
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center)
    {
        if ((supplementData?.data?.size ?: 0) > 0) {
            GymPackageMainScreen1(viewModel,navHostController)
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

fun homePageGymApi(viewModel: GymViewModel, context: Context, filter: String) {
    Log.d("TAG", "homePageApi Lat: ${BottomNavigationActivity.lat}, ${BottomNavigationActivity.lng}")
    if (NetworkUtil.isConnectionAvailable(context)) {
        viewModel.gymHomePage(SharedPreference.get(context).accessToken, BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString(), "")
    }
}

@Composable
fun GymPackageMainScreen1(viewModel: GymViewModel,navController: NavHostController) {
    val context = LocalContext.current
    var verticalScroll = rememberScrollState()
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }
    val supplementData by viewModel.gymHomePageResponse.observeAsState()

    viewModel.logout.observe((context as ComponentActivity)){
        if (it){
            SharedPreference.get(context).isLogin=false
            val intent = Intent(context, NumberLoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            context.startActivity(intent)
        }
    }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
            homePageGymApi(viewModel, context, "")
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier
            .fillMaxSize()
            .verticalScroll(verticalScroll)
            .background(color = colorResource(id = R.color.white))) {
            SearchRestaurantGym(viewModel = viewModel, context = context, navController)
            FilterRowDuplicateGym(context1 = context, viewModel = viewModel)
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
                        renderDataGym(context as Activity, viewModel,supplementData?.data, navController)
                    }
                }
            }

           // NearByRestaurants(context = context)
        }
    }
}

@Composable
fun renderDataGym(context: Activity, viewModel: GymViewModel, data:List<GymHomePageResponse.Data>?, navHostController: NavHostController){
    val wishlist by viewModel.addWishListResponse.observeAsState()

    if(wishlist?.success==true){
        wishlist?.success=false
        showToastC(context,wishlist?.message?:"")
    }
    Column(modifier = Modifier
        .padding(start = 8.dp, top = 8.dp, bottom = 8.dp)
        .fillMaxSize()) {

        repeat(data?.size?:0) { it ->
            CategoryTypeGym(data?.get(it)?.categoryName.toString(),
                data?.get(it),viewModel,context,navHostController)
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun CategoryTypeGym(categoryType: String,
                            dataListItem: GymHomePageResponse.Data?,
                            viewModel: GymViewModel,
                            context: Activity,
                            navHostController: NavHostController)
{
    Column(modifier = Modifier.fillMaxWidth())
    {
        Log.d("TAG", "renderDataRes: ${dataListItem}")
        Spacer(Modifier.height(4.dp))
        if(categoryType== Enums.CategoryType.CATEGORY_BANNER.resType){
            PagerBannerDisplayRestaurantGym(dataListItem?.banners,context)
        }else
        {
            if ((dataListItem?.gyms?.size ?: 0) > 0) {
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true
                    ) {
                        (context as OrderFoodActivity).supplementIDCategories =
                            dataListItem?._id.toString()
                        navHostController.navigate("gym_rest_screen")
                    })
                {
                    Text(
                        text = dataListItem?.categoryName?:"",
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        color = Color(0xFF333333))

                    Image(painter = painterResource(id = R.drawable.map_view_ic),
                        contentDescription = "",
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 30.dp)
                            .clickable(
                                interactionSource = MutableInteractionSource(),
                                indication = null,
                                enabled = true
                            ) {
                                (context as OrderFoodActivity).supplementIDCategories =
                                    dataListItem?._id.toString()
                                navHostController.navigate("gym_nearby_gym")
                            })

                    Image(painter = painterResource(id = R.drawable.next_1),
                        contentDescription = "",
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .clickable(
                                interactionSource = MutableInteractionSource(),
                                indication = null,
                                enabled = true
                            ) {
                                (context as OrderFoodActivity).supplementIDCategories =
                                    dataListItem?._id.toString()
                                navHostController.navigate("gym_rest_screen")
                            })
                }
            }

            if ((dataListItem?.gyms?.size ?: 0) > 0)
            {
                LazyRow(modifier = Modifier
                    .fillMaxWidth()
                    .padding())
                {
                    val lastIndex = dataListItem?.gyms?.lastIndex?:0
                    items(dataListItem?.gyms?.size?:0) { index ->
                        val isLastItem = index == lastIndex
                        val itemPadding = if (isLastItem) 12.dp else 0.dp
                        val restaurantData = dataListItem?.gyms?.get(index)
                        Column(modifier = Modifier
                            .width(262.dp)
                            .padding(top = 0.dp, start = 16.dp, end = itemPadding)
                            .clickable {
                                (context as OrderFoodActivity).restaurantPackageId =
                                    restaurantData?._id.toString()
                                //  (context as OrderFoodActivity).selectedIdSupplement = restaurantData?._id.toString()
                                (context as OrderFoodActivity).distance =
                                    restaurantData?.distanceInKm.toString() ?: "0"
                                navHostController.navigate("gym_details")
                            }) {

                            Column(modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 5.dp)) {
                                Box(modifier = Modifier
                                    .fillMaxWidth()
                                    .height(145.dp)) {

                                    AsyncImage(model = if(restaurantData?.addressDetails?.gymLogo.isNullOrEmpty()) R.drawable.gym_memebership else restaurantData?.addressDetails?.gymLogo,
                                        contentDescription = "",
                                        contentScale = ContentScale.FillBounds,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(color = Color(0xFFD5D0D0))
                                            .height(135.dp))

                                    /*Row(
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
                                    }*/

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
                                            color = Color(0xFF37B185),
                                            shape = RoundedCornerShape(8.dp)
                                        ),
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
                                                    shape = CircleShape, color = Color(0xFFF5F5F5)
                                                )
                                                .padding(5.dp)
                                                .clickable {
                                                    Log.d(
                                                        "TAG",
                                                        "CategoryTypeSupplements:GG ${restaurantData?._id}"
                                                    )
                                                    CustomLoader.showLoader(context as Activity)
                                                    viewModel.addWishlistGym(
                                                        restaurantData?._id.toString(),
                                                        SharedPreference.get(context).accessToken,
                                                    )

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


                                    Row(verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(top = 5.dp)) {
                                        Image(painter = painterResource(id = R.drawable.location_search_pin), contentDescription = "")

                                        Text(text = "${String.format("%.2f", restaurantData?.distanceInKm?.toDouble())} kms",
                                            fontSize = 12.sp,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(start = 5.dp),
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            color = Color(0xFF333333))

                                        VerticalDivider(thickness = 0.5.dp,
                                            color = Color(0xFF707070),
                                            modifier = Modifier
                                                .height(12.dp)
                                                .padding(horizontal = 8.dp))
                                        Image(painter = painterResource(id = R.drawable.rating_star), contentDescription = "")
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(text = "4.3",
                                            color = Color(0xFF333333), fontFamily = FontFamily(Font(R.font.montserrat_medium)),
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
                HorizontalDivider(
                    thickness = 1.dp,
                    color = Color(0XFFE8E8E8),
                    modifier = Modifier
                        .height(12.dp)
                        .padding(horizontal = 8.dp))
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

@SuppressLint("UnrememberedMutableInteractionSource")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerBannerDisplayRestaurantGym(getBanner: List<GymHomePageResponse.Data.Banner>?,
                                           context: Activity) {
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
                    //<string name="get_discount">GET %1$s%% OFF</string>
                    //context.getString(R.string.get_discount, percentDiscountValue);
                    if (banner?.offerRef?.percentDiscountValue != 0) {
                        valueDisplay = "GET ${banner?.offerRef?.percentDiscountValue}% OFF"
                    } else if (banner.offerRef.flatDiscountValue != 0) {
                        valueDisplay = "GET ${banner.offerRef.flatDiscountValue} FLAT OFF"
                    } else {
                        valueDisplay = "BUY 1 GET 1 OFF"
                    }

                    Column(modifier = Modifier
                        .padding(start = 20.dp)
                        .align(Alignment.TopStart))
                    {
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
                        Spacer(modifier = Modifier.height(26.dp))

                        Box(
                            modifier = Modifier
                                .clickable {
                                    val intent =
                                        Intent(context, RastaurantBannerOfferScreenGym::class.java)
                                    intent.putExtra("offer_id", banner?.offerRef?._id)
                                    intent.putExtra("packageClick", "gym")
                                    context.startActivity(intent)
                                }
                                .background(color = Color(0xFF33BD8C), shape = CircleShape), contentAlignment = Alignment.Center) {
                            Text(text = stringResource(R.string.book_now),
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
                    .padding(horizontal = 0.dp)) {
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
                                enabled = true
                            ) {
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
                    Column(modifier = Modifier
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
                                    RastaurantBannerOfferScreenGym::class.java
                                )
                                intent.putExtra("offer_id", banner?.offerRef?._id)
                                intent.putExtra("packageClick", "gym")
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

    Spacer(Modifier.height(12.dp))

}

fun genderSheetDuplicate(context: Context) {
    val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
    val binding = GenderFilterLayoutBinding.inflate(LayoutInflater.from(context))
    dialog.setContentView(binding.root)
    dialog.setCancelable(false)

    // Handle done button click
    binding.btnDone.setOnClickListener {
       // homePageApi(viewModel, context, viewModel.filterList.joinToString(","))
        dialog.dismiss()
    }

    binding.btnReset.setOnClickListener {
        //homePageApi(viewModel, context, viewModel.filterList.joinToString(","))
        dialog.dismiss()
    }

    binding.backBtn.setOnClickListener { dialog.dismiss() }

    dialog.show()
}

@Composable
fun SearchRestaurantGym(viewModel: GymViewModel, context: Context, navController: NavHostController) {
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
                    enabled = true
                ) {
                    navController.navigate("grocery_main_search_screen")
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
                        enabled = true
                    ) {
                        navController.navigate("grocery_main_search_screen")
                    }
                    .padding(horizontal = 8.dp, vertical = 16.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.search),
                    contentDescription = "",
                    modifier = Modifier.padding(start = 8.dp)
                )
                Text(
                    text = stringResource(R.string.search_gym),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    color = Color(0xFFAEAEAE))
            }
        }
    }
}

@Composable
fun FilterRowDuplicateGym(context1: Context, viewModel: GymViewModel) {
    val filters = listOf(stringResource(R.string.rating),stringResource(R.string.price),stringResource(R.string.gender),)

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
                        /* when (filter) {
                            "Rating" -> ratingSheetDuplicate(context1)
                            "Price" -> priceSheetDuplicate(context1)
                            "Gender" -> genderSheetDuplicate(context1)
                        }*/
                    }) {
                textViewBold(text = filter, fontSize = 10, color = R.color.black)
                horizontalSpacer(value = 5)
                imageViewTint(image = R.drawable.dropdown, tint = R.color.black)
            }
        }
    }
}


