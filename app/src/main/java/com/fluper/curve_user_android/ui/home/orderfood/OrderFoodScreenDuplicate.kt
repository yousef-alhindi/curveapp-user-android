package com.fluper.curve_user_android.ui.home.orderfood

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
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.fontscaling.MathUtils.lerp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.recyclerview.widget.GridLayoutManager
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.adapter.CuisineAdapter
import com.fluper.curve_user_android.databinding.CuisineLayoutBinding
import com.fluper.curve_user_android.databinding.DeliveryLayoutBinding
import com.fluper.curve_user_android.databinding.PriceLayoutBinding
import com.fluper.curve_user_android.databinding.RatingLayoutBinding
import com.fluper.curve_user_android.response.AllRestaurantResponse
import com.fluper.curve_user_android.response.ResponseRestaurantByType
import com.fluper.curve_user_android.ui.AnimatedShimmerOrder
import com.fluper.curve_user_android.ui.home.Enums
import com.fluper.curve_user_android.ui.home.response.restaurant.HomePageRestaurantResponse
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.InternetConnection
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.util.toColorOrDefault
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.google.android.material.bottomsheet.BottomSheetDialog
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@Composable
fun OrderFoodScreenDuplicate1(
    viewModel: M1ViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    context: Activity,
    navController: NavHostController
) {

    viewModel.logout.observe((context as ComponentActivity)) {
        if (it) {
            SharedPreference.get(context).isLogin = false
            val intent = Intent(context, NumberLoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            context.startActivity(intent)
        }
    }

    val data by viewModel.homePageResponse.observeAsState()
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
            homePageApi(viewModel, context, "")
            homeAllRestaurantApi1(viewModel, context)
        }
    }

    // Launch API call
    LaunchedEffect(key1 = Unit) {
        homePageApi(viewModel, context, "")
        homeAllRestaurantApi1(viewModel, context)
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center)
    {
        if ((data?.data?.size ?: 0) > 0) {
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
                        contentColor = colorResource(id = R.color.green)
                    )
                }) {
                render(context, viewModel, data?.data!!, navController)
            }
        } else {
            if (InternetConnection.checkConnection(context)) {
                val isLoading = data?.data == null || data?.data.isNullOrEmpty()
                if (isLoading) {
                    Column {
                        repeat(4) {
                            AnimatedShimmerOrder()
                        }
                    }
                }

                //     CircularProgressIndicator(color = colorResource(id = R.color.app_color))
            }
        }
    }
}

/************sorteddata***********/
fun homePageApi(viewModel: M1ViewModel, context: Context, filter: String) {

    Log.d(
        "TAG",
        "homePageApi Lat: ${BottomNavigationActivity.lat}, ${BottomNavigationActivity.lng}"
    )
    if (NetworkUtil.isConnectionAvailable(context)) {
        viewModel.homePageRestaurant(
            SharedPreference.get(context).accessToken,
            BottomNavigationActivity.lat.toString(),
            BottomNavigationActivity.lng.toString(),
            filter,
            ""
        )
    }
}

fun homeAllRestaurantApi1(viewModel: M1ViewModel, context: Context) {
    if (NetworkUtil.isConnectionAvailable(context)) {
        viewModel.allRestaurantsRestaurant(
            BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString()
        )
    }
}

@Composable
fun render(
    context: Activity,
    viewModel: M1ViewModel,
    data: List<HomePageRestaurantResponse.Data>,
    navHostController: NavHostController
) {
    var scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .verticalScroll(scrollState)
            .fillMaxSize()
    ) {
        Spacer(Modifier.height(16.dp))
        SearchSectionHome(navHostController)
        Spacer(Modifier.height(16.dp))
        FilterRowDuplicate(context1 = context, viewModel)
//        Spacer(Modifier.height(8.dp))
        repeat(data.size ?: 0) { it ->
            // if (it > 0) {
            categoryType(
                data[it].categoryName.toString(),
                data[it],
                context,
                navHostController,
                viewModel
            )
        }

        Spacer(Modifier.height(8.dp))
        QuickPicksDuplicate(viewModel, context, navHostController)
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(
            thickness = 1.dp,
            color = Color(0XFFE8E8E8),
            modifier = Modifier
                .height(12.dp)
                .padding(horizontal = 8.dp)
        )
        val dataAllRestaurants by viewModel.allRestaurantsPageResponse.observeAsState()

        if (!dataAllRestaurants?.data.isNullOrEmpty()) {
            RestaurantTitle1(
                title = stringResource(R.string.all_restaurants), viewModel, navHostController
            )
        }

    }
}

@Composable
private fun categoryType(
    categoryType: String,
    dataListItem: HomePageRestaurantResponse.Data,
    context: Activity,
    navController: NavHostController,
    viewModel: M1ViewModel,
) {
    if (categoryType == Enums.CategoryType.CATEGORY_BANNER.resType) {
        PagerBannerDisplayDuplicate(getBanner = dataListItem.banners)

    } else {
        Column {
            CategoryTitlDuplicate(
                title = categoryType,
                dataListItem,
                navController,
                viewModel,
                onClick = {
                    (context as OrderFoodActivity).catId = dataListItem._id.toString()
                    navController.navigate("rest_screen")
                    // context.startActivity(Intent(context, RastaurantScreen::class.java))
                })
            /* Spacer(modifier = Modifier.height(10.dp))
             dottedLine()
             Spacer(modifier = Modifier.height(10.dp))*/
        }
    }
}

/***************filter section***********************/
fun priceSheetDuplicate(context: Context) {
    val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
    val binding = PriceLayoutBinding.inflate(LayoutInflater.from(context))
    dialog.setContentView(binding.root)
    dialog.show()
    binding.mHighToLow.setOnClickListener {
        //dialog.dismiss()
    }
    binding.mLowToHigh.setOnClickListener {
        // dialog.dismiss()

    }
}

fun ratingSheetDuplicate(context: Context) {
    val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
    val binding = RatingLayoutBinding.inflate(LayoutInflater.from(context))
    dialog.setContentView(binding.root)
    dialog.show()
    binding.mHighToLow.setOnClickListener {
        //dialog.dismiss()
    }
    binding.mLowToHigh.setOnClickListener {
        // dialog.dismiss()

    }
}

//fun cuisineSheetDuplicate(context: Context, viewModel: M1ViewModel) {
//    val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
//    val binding = CuisineLayoutBinding.inflate(LayoutInflater.from(context))
//    dialog.setContentView(binding.root)
//    setupCheckboxListeners(binding, context, viewModel, dialog)
//    dialog.show()
//}

fun getCusinesFilter(viewModel: M1ViewModel, context: Context) {
    if (NetworkUtil.isConnectionAvailable(context)) {
        viewModel.getCusinesFilterResponse()
    }
}

private var resCategoryList: List<String>? = null
private var adapter: CuisineAdapter? = null

fun observer(viewModel: M1ViewModel, context: Context, binding: CuisineLayoutBinding) {
    viewModel.getCusineResponse.observe(context as ComponentActivity) { response ->
        // Handle the API response
        if (response.success == true) {
            if (response.data != null) {
                resCategoryList = response.data.map { it.cuisineName ?: "" }
                adapter = resCategoryList?.let { CuisineAdapter(context, it, viewModel.filterList) }
                binding.cuisineRecyclerView.layoutManager =
                    GridLayoutManager(context, 2) // 2 columns
                binding.cuisineRecyclerView.adapter = adapter
            }
        } else {
            // Handle failure
            context.showToast(response.message.toString())
        }
    }
}


fun cuisineSheetDuplicate(context: Context, viewModel: M1ViewModel) {
    val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
    val binding = CuisineLayoutBinding.inflate(LayoutInflater.from(context))
    dialog.setContentView(binding.root)
    dialog.setCancelable(false)
    getCusinesFilter(viewModel, context)
    observer(viewModel, context, binding)
    // List of cuisines
    val cuisines = listOf(
        context.getString(R.string.italian),
        context.getString(R.string.mexican), context.getString(R.string.chinese), context.getString(
            R.string.breakfast
        )
    )

    // Handle done button click
    binding.btnDone.setOnClickListener {
        homePageApi(viewModel, context, viewModel.filterList.joinToString(","))
        dialog.dismiss()
    }

    binding.btnReset.setOnClickListener {
        viewModel.filterList.clear()
//        adapter?.notifyDataSetChanged()

        homePageApi(viewModel, context, viewModel.filterList.joinToString(","))
        dialog.dismiss()
    }

    binding.backBtn.setOnClickListener { dialog.dismiss() }

    dialog.show()
}


fun deliverySheetDuplicate(context: Context) {
    val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
    val binding = DeliveryLayoutBinding.inflate(LayoutInflater.from(context))
    dialog.setContentView(binding.root)
    dialog.show()
    binding.mHighToLow.setOnClickListener {
        //dialog.dismiss()
    }
    binding.mLowToHigh.setOnClickListener {
        // dialog.dismiss()
    }
}

/*********************************search section************************/
@Composable
fun SearchSectionHome(navController: NavHostController) {
    var search by remember { mutableStateOf("") }
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(color = Color(0XFFF8F8F8))
            .padding(16.dp)
            .clickable {
                navController.navigate("search_screen")
            }) {
        Image(painter = painterResource(id = R.drawable.search), contentDescription = "")
        Text(
            text = stringResource(R.string.search_restaurant_food),
            fontSize = 10.sp,
            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
            color = Color(0XFFAEAEAE)
        )
    }
}

@Composable
fun FilterRowDuplicate(context1: Context, viewModel: M1ViewModel) {
    val filters = listOf(
        stringResource(R.string.rating),
        stringResource(R.string.price),
        stringResource(R.string.cuisine),
        stringResource(R.string.delivery)
    )

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(filters.size) { index ->
            val filter = filters[index]
            Row(

                modifier = Modifier
                    .background(Color(0xFFF8F8F8), shape = RoundedCornerShape(14.dp))
                    .padding(horizontal = 15.dp, vertical = 10.dp)
                    .clickable {
                        when (filter) {
                            "Rating" -> ratingSheetDuplicate(context1)
                            "Price" -> priceSheetDuplicate(context1)
                            "Cuisine" -> cuisineSheetDuplicate(context1, viewModel)
                            "Delivery" -> deliverySheetDuplicate(context1)
                        }
                    }) {
                if (!viewModel.filterList.isNullOrEmpty() && index == 2) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(color = Color.Red, shape = CircleShape)
                    )
                }
                textViewBold(text = filter, fontSize = 10, color = R.color.black)
                horizontalSpacer(value = 5)
                imageViewTint(image = R.drawable.dropdown, tint = R.color.black)
            }
        }
    }
}

/***********************category box with title********************/
@Composable
private fun CategoryTitlDuplicate(
    title: String,
    dataListItem: HomePageRestaurantResponse.Data,
    navController: NavHostController,
    viewModel: M1ViewModel,
    onClick: () -> Unit
) {
    if ((dataListItem.restaurants?.size ?: 0) > 0) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp)
                .clickable(onClick = onClick)
        ) {

            Text(
                text = title,
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                color = Color(0xFF333333)
            )
            Image(
                painter = painterResource(id = R.drawable.next_1),
                contentDescription = "",
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }
    }

    if ((dataListItem.restaurants?.size ?: 0) > 0) {

        val lastIndex = dataListItem.restaurants?.lastIndex ?: 0

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding()
        ) {
            items(dataListItem.restaurants?.size ?: 0) { index ->
                val isLastItem = index == lastIndex
                val itemPadding = if (isLastItem) 12.dp else 0.dp
                dataListItem.restaurants?.get(index)
                    ?.let {
                        RestaurantItemDuplicate(
                            restaurant = it,
                            navController,
                            viewModel,
                            itemPadding
                        )
                    }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(
            thickness = 1.dp,
            color = Color(0XFFE8E8E8),
            modifier = Modifier
                .height(12.dp)
                .padding(horizontal = 8.dp)
        )

    } else {/*  Box(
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

/**********single list item***************/
@Composable
fun RestaurantItemDuplicate(
    restaurant: HomePageRestaurantResponse.Data.Restaurant,
    navController: NavHostController,
    viewModel: M1ViewModel,
    itemPadding: Dp
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .width(262.dp)
            .padding(top = 0.dp, start = 16.dp, end = itemPadding)
            .clickable {
                viewModel.setSelectedId(restaurant._id.toString() ?: "0")
                (context as OrderFoodActivity).selectedId = restaurant._id.toString() ?: "0"
                (context as OrderFoodActivity).distance = restaurant.distanceInKm.toString() ?: "0"
                viewModel.setDistance(restaurant.distanceInKm.toString())
                navController.navigate("detail_food_screen")
            }) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 5.dp)
        )
        {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp)
            ) {
                AsyncImage(
                    model = restaurant.addressDetails?.resLogo,
                    contentDescription = "",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(color = Color(0xFFD5D0D0))
                        .height(135.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(20.dp)
                        .background(
                            Color.White, shape = RoundedCornerShape(12.dp)
                        )
                        .padding(7.dp)
                        .align(Alignment.BottomEnd)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.delivery_charge),
                        colorFilter = ColorFilter.tint(restaurant.colorCode.toColorOrDefault()),
                        contentDescription = ""
                    )

                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = "KD ${restaurant.deliveryAmount}",
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color(0xFF333333)
                    )
                }

                var icon by remember { mutableStateOf(restaurant.isWishlist) }
                if (restaurant.isWishlist == true) {
                    icon = true
                } else {
                    icon = false
                }

                if (SharedPreference.get(context).isLogin) {
                    Image(
                        painter = painterResource(if (icon == true) R.drawable.faavourite_active else R.drawable.faavourite_inactive),
                        contentDescription = "",
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp)
                            .background(
                                shape = CircleShape, color = Color(0xFFF5F5F5)
                            )
                            .padding(5.dp)
                            .clickable {
                                CustomLoader.showLoader(context as Activity)
                                viewModel.addRemoveWishListApi(
                                    restaurant._id.toString(),
                                    SharedPreference.get(context).accessToken
                                )

                                if (icon == true) {
                                    icon = false
                                } else {
                                    icon = true
                                }
                                restaurant.isWishlist = icon
                            }

                    )
                }
            }

            Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                if (restaurant.resName.toString().isNotEmpty()) {
                    Text(
                        text = restaurant.resName ?: "",
                        color = Color(0xFF000000),
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 5.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.rating_star),
                        contentDescription = ""
                    )

                    Text(
                        text = "4.3",
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 5.dp),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color(0xFF1D815D)
                    )

                    VerticalDivider(
                        thickness = 0.5.dp,
                        color = Color(0xFF707070),
                        modifier = Modifier
                            .height(12.dp)
                            .padding(horizontal = 8.dp)
                    )
                    Text(
                        text = "${String.format("%.2f", restaurant.distanceInKm?.toDouble())}  kms",
                        color = Color(0xFF333333),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp
                    )
                    /*  VerticalDivider(
                          thickness = 0.5.dp,
                          color = Color(0xFF707070),
                          modifier = Modifier
                              .height(12.dp)
                              .padding(horizontal = 8.dp))*/
                    Text(
                        text = "",
                        color = Color(0xFF333333),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.padding(top = 5.dp)
                ) {

                    val resCategoryNames =
                        restaurant.resCategory?.map { it.cuisineName }?.joinToString("  |  ")

                    Text(
                        text = if (resCategoryNames.toString() != "null") "$resCategoryNames" else "",
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0xFF8F8F8F)
                    )

//                    VerticalDivider(thickness = 1.dp, color = Color(0xFF8F8F8F))
                }

                /*Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 5.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.rating_star),
                        contentDescription = ""
                    )

                    Text(
                        text = "Top Rated",
                        fontSize = 10.sp,
                        modifier = Modifier.padding(start = 5.dp),
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        color = Color(0xFF1D815D)
                    )
                }*/
            }
        }
    }
}

@Composable
fun RestaurantItemTypeViseDuplicate(
    restaurant: ResponseRestaurantByType.Data?,
    navController: NavHostController,
    viewModel: M1ViewModel = androidx.lifecycle.viewmodel.compose.viewModel(), context: Context,
    itemPadding: Dp
) {
    Column(
        modifier = Modifier
            .width(262.dp)
            .padding(start = 16.dp, end = itemPadding)
            .clickable {
                viewModel.setSelectedId(restaurant?._id.toString() ?: "0")
                (context as OrderFoodActivity).selectedId = restaurant?._id.toString() ?: "0"
                (context as OrderFoodActivity).distance = restaurant?.distanceInKm.toString() ?: "0"
                viewModel.setDistance("3")

                navController.navigate("detail_food_screen")
            }) {
        Column(modifier = Modifier.padding(bottom = 5.dp)) {
            Box(modifier = Modifier.height(145.dp)) {
                AsyncImage(
                    model = if (!restaurant?.addressDetails?.resLogo.isNullOrEmpty()) {
                        restaurant?.addressDetails?.resLogo
                    } else {

                    },
                    contentDescription = "",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(color = Color(0xFFD5D0D0))
                        .height(135.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(20.dp)
                        .background(
                            Color.White, shape = RoundedCornerShape(12.dp)
                        )
                        .padding(7.dp)
                        .align(Alignment.BottomEnd)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.delivery_charge),
                        contentDescription = ""
                    )

                    Spacer(modifier = Modifier.width(5.dp))
                    val amount = restaurant?.deliveryAmount ?: ""
                    Text(
                        text = "KD ${amount}",
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color(0xFF333333)
                    )
                }

                Image(
                    painter = painterResource(id = R.drawable.faavourite_active),
                    contentDescription = "",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .background(
                            shape = CircleShape, color = Color.White.copy(alpha = 0.2f)
                        )
                        .padding(5.dp)
                )
            }


            Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                if (restaurant?.resName.toString().isNotEmpty()) {
                    Text(
                        text = restaurant?.resName ?: "",
                        color = Color(0xFF000000),
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.rating_star),
                        contentDescription = ""
                    )

                    Text(
                        text = "4.3",
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 5.dp),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color(0xFF1D815D)
                    )

                    VerticalDivider(
                        thickness = 0.5.dp,
                        color = Color(0xFF707070),
                        modifier = Modifier
                            .height(12.dp)
                            .padding(horizontal = 8.dp)
                    )
                    Text(
                        text = "3 kms",
                        color = Color(0xFF333333),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp
                    )

                    /*VerticalDivider(
                        thickness = 0.5.dp,
                        color = Color(0xFF707070),
                        modifier = Modifier
                            .height(12.dp)
                            .padding(horizontal = 8.dp))*/
                    Text(
                        text = "",
                        color = Color(0xFF333333),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp
                    )
                }

                val resCategoryNames =
                    restaurant?.resCategory?.map { it.cuisineName }?.joinToString("  |  ")

                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.padding(top = 5.dp)
                ) {
                    Text(
                        text = if (resCategoryNames.toString() != "null") "$resCategoryNames" else "",
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0xFF8F8F8F)
                    )
                }

//                Row(
//                    verticalAlignment = Alignment.CenterVertically,
//                    modifier = Modifier.padding(top = 5.dp)
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.rating_star),
//                        contentDescription = ""
//                    )
//
//                    Text(
//                        text = "Top Rated",
//                        fontSize = 10.sp,
//                        modifier = Modifier.padding(start = 5.dp),
//                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
//                        color = Color(0xFF1D815D)
//                    )
//                }
            }
        }
    }
}

/**************banner section****************/
@SuppressLint("UnrememberedMutableInteractionSource")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerBannerDisplayDuplicate3(getBanner: List<HomePageRestaurantResponse.Data.Banner>?) {
    // Constants
    val itemSpacing = 8.dp  // Reduced spacing for side images visibility
    val contentPadding = 40.dp  // Increased padding to show side images
    val actualSize = getBanner?.size ?: 0
    val infinitePageCount = if (actualSize > 0) Int.MAX_VALUE else 0

    // Initialize PagerState
    val pagerState = rememberPagerState(
        initialPage = infinitePageCount / 2, // Start in the middle
        pageCount = { infinitePageCount } // Infinite pages
    )

    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxWidth()) {
        Spacer(Modifier.height(8.dp))

        HorizontalPager(
            state = pagerState,
            flingBehavior = PagerDefaults.flingBehavior(
                state = pagerState, pagerSnapDistance = PagerSnapDistance.atMost(0)
            ),
            contentPadding = PaddingValues(horizontal = contentPadding),
            pageSpacing = itemSpacing
        ) { page ->
            // Calculate the actual page index
            val actualPage = page % actualSize
            val banner = getBanner?.get(actualPage)

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 0.dp)
            ) {
                AsyncImage(
                    model = banner?.image,
                    placeholder = painterResource(id = R.drawable.food),
                    contentDescription = "Image $actualPage",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(
                            interactionSource = MutableInteractionSource(),
                            indication = null,
                            enabled = true
                        ) {
                            scope.launch {
                                pagerState.animateScrollToPage(page)
                            }
                        })

                Column(
                    modifier = Modifier
                        .padding(start = 20.dp)
                        .align(Alignment.TopStart)
                ) {
                    Spacer(modifier = Modifier.height(30.dp))
                    Text(
                        text = "GET ${banner?.offerRef?.percentDiscountValue}% OFF",
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        color = Color.White
                    )
                    Box(modifier = Modifier.width(160.dp)) {
                        Text(
                            text = stringResource(R.string.get_delicious_goodness_from_fresh_menu),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 11.sp,
                            color = Color.White,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier.background(color = Color.White, shape = CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.order_now),
                            fontSize = 10.sp,
                            modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color(0XFF7EA269)
                        )
                    }
                }
            }
        }
    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerBannerDisplayDuplicate(getBanner: List<HomePageRestaurantResponse.Data.Banner>?) {
    val itemSpacing = 12.dp  // Adjust spacing
    val contentPadding by remember {
        mutableStateOf(
            if ((getBanner?.size ?: 0) < 2) 16.dp else 20.dp
        )
    }
    val actualSize = getBanner?.size ?: 0
    val infinitePageCount = if (actualSize > 0) Int.MAX_VALUE else 0

    // Initialize PagerState
    val pagerState = rememberPagerState(
        initialPage = infinitePageCount / 2, // Start in the middle
        pageCount = {
            if ((getBanner?.size ?: 0) > 1) infinitePageCount else getBanner?.size ?: 0
        } // Infinite pages
    )

    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxWidth())
    {
        Spacer(Modifier.height(8.dp))

        HorizontalPager(
            state = pagerState,
            modifier = Modifier,
            flingBehavior = PagerDefaults.flingBehavior(
                state = pagerState,
                snapPositionalThreshold = 0.1f
            ),
            contentPadding = PaddingValues(horizontal = contentPadding),
            pageSpacing = itemSpacing
        ) { page ->
            val actualPage = if (actualSize > 0) page % actualSize else 0
            val banner = getBanner?.get(actualPage)

            if (actualSize == 1) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    AsyncImage(
                        model = banner?.image,
                        contentDescription = "Image ${banner?.name}",
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(color = Color(0xFFD5D0D0))
                    )
                    var valueDisplay: String = ""
                    if (banner?.offerRef?.percentDiscountValue != 0) {
                        valueDisplay = "GET ${banner?.offerRef?.percentDiscountValue}% OFF"
                    } else if (banner?.offerRef?.flatDiscountValue != 0) {
                        valueDisplay = "GET ${banner?.offerRef?.flatDiscountValue} FLAT OFF"
                    } else {
                        valueDisplay = stringResource(R.string.buy_1_get_1_off)
                    }

                    Column(
                        modifier = Modifier
                            .padding(start = 20.dp)
                            .align(Alignment.TopStart)
                    )
                    {
                        Spacer(modifier = Modifier.height(30.dp))
                        Text(
                            text = valueDisplay,
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                            color = Color.White
                        )
                        Box(modifier = Modifier.width(160.dp)) {
                            Text(
                                text = "${banner?.name}",
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 11.sp,
                                color = Color.White,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(26.dp))

                        Box(
                            modifier = Modifier.background(
                                color = Color(0xFF33BD8C),
                                shape = CircleShape
                            ), contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.order_now),
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color.White
                            )
                        }
                    }
                }
            } else {
                // Scaling logic for multiple banners
                val pageOffset =
                    ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction).absoluteValue
                val scale = lerp(0.85f, 1f, 1 - pageOffset.coerceIn(0f, 1f))
                val animatedScale = animateFloatAsState(targetValue = scale).value

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 0.dp)
//                        .scale(animatedScale) // Apply animated scale
                ) {
                    AsyncImage(
                        model = banner?.image,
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

                    var valueDisplay: String = ""
                    if (banner?.offerRef?.percentDiscountValue != 0) {
                        valueDisplay = "GET ${banner?.offerRef?.percentDiscountValue}% OFF"
                    } else if (banner?.offerRef?.flatDiscountValue != 0) {
                        valueDisplay = "GET ${banner?.offerRef?.flatDiscountValue} FLAT OFF"
                    } else {
                        valueDisplay = stringResource(R.string.buy_1_get_1_off)
                    }
                    Column(
                        modifier = Modifier
                            .padding(start = 20.dp)
                            .align(Alignment.TopStart)
                    ) {
                        Spacer(modifier = Modifier.height(30.dp))
                        Text(
                            text = valueDisplay,
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                            color = Color.White
                        )
                        Box(modifier = Modifier.width(160.dp)) {
                            Text(
                                text = "${banner?.name}",
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 11.sp,
                                color = Color.White,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(30.dp))
                        val context = LocalContext.current
                        Box(
                            modifier = Modifier
                                .background(
                                    color = Color(0XFF7EA269), shape = CircleShape
                                )
                                .clickable {
                                    val intent =
                                        Intent(context, RastaurantBannerOfferScreen::class.java)
                                    intent.putExtra("offer_id", banner?.offerRef?._id)
                                    intent.putExtra("packageClick", "no")
                                    context.startActivity(intent)
                                }, contentAlignment = Alignment.BottomEnd
                        ) {
                            Text(
                                text = stringResource(R.string.order_now),
                                fontSize = 10.sp,
                                modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun QuickPicksDuplicate(
    viewModel: M1ViewModel,
    context: Context,
    navHostController: NavHostController
) {
    Box(modifier = Modifier.padding(horizontal = 0.dp)) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth() // Make the Row fill the entire width of the parent
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.Top // Align children vertically to the top of the Row
            ) {
                Text(
                    text = stringResource(R.string.quick_picks_for_you),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    color = Color(0xFF333333),
                    modifier = Modifier.weight(1f)/*.clickable {
                        navHostController.navigate("detail_food_screen")

                    }// Take up the remaining space in the Row*/
                )
                Image(
                    painter = painterResource(id = R.drawable.next_1),
                    contentDescription = null,
                    modifier = Modifier.align(Alignment.Top) // Align the Image to the top of the Row
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            var selected by remember { mutableStateOf(0) }
            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .background(color = Color(0XFFDAF4EC), shape = CircleShape)
            ) {
                Box(
                    modifier = Modifier
                        .width(97.dp)
                        .background(
                            color = if (selected == 0) Color(0XFF33BD8C) else Color(0XFFDAF4EB),
                            shape = CircleShape
                        )
                        .clickable {
                            selected = 0
                            viewModel.httpGetResByType(
                                SharedPreference.get(context).accessToken,
                                null,
                                BottomNavigationActivity.lat.toString(),
                                BottomNavigationActivity.lng.toString(),
                                "1"
                            )

                        }, contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.delivery),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp, modifier = Modifier.padding(vertical = 10.dp),

                        textAlign = TextAlign.Center,
                        color = if (selected == 0) Color.White else Color(0XFF333333),
                    )
                }
                Box(
                    modifier = Modifier
                        .width(97.dp)
                        .background(
                            color = if (selected == 1) Color(0XFF33BD8C) else Color(0XFFDAF4EB),
                            shape = CircleShape
                        )
                        .clickable {
                            selected = 1
                            viewModel.httpGetResByType(
                                SharedPreference.get(context).accessToken,
                                null,
                                BottomNavigationActivity.lat.toString(),
                                BottomNavigationActivity.lng.toString(),
                                "2"
                            )


                        }, contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.takeaway),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 10.dp),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp,
                        color = if (selected == 1) Color.White else Color(0XFF333333)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            val dataRest by viewModel.responseRestaurantByType.observeAsState()
            if ((dataRest?.data?.size ?: 0) > 0) {
                var lastIndex = dataRest?.data?.lastIndex ?: 0
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 0.dp)
                ) {
                    items(dataRest?.data?.size!!) { index ->
                        val isLastItem = index == lastIndex
                        val itemPadding = if (isLastItem) 12.dp else 0.dp
                        RestaurantItemTypeViseDuplicate(
                            dataRest?.data?.get(index),
                            navHostController,
                            viewModel, context, itemPadding
                        )
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .height(100.dp)
                        .fillMaxWidth()
                        .background(color = Color(0xFFDAF4EB)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.no_restaurant_found),
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 15.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

/********************
 * tuarnt ******************************/
@Composable
private fun RestaurantTitle1(
    title: String,
    viewModel: M1ViewModel,
    navHostController: NavHostController
) {
    Box(
        modifier = Modifier
            .width(262.dp)
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 16.dp),
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            color = Color(0xFF333333)
        )
    }

    //  if (!viewModel.resList.isNullOrEmpty()) {
    var lastIndex = viewModel.resList.lastIndex ?: 0
    LazyRow(
        modifier = Modifier.padding(start = 8.dp, top = 0.dp, bottom = 16.dp, end = 0.dp)
    ) {
        items(viewModel.resList.size) { it ->
            // if (it<viewModel.resList.size-1){

            val isLastItem = it == lastIndex
            val itemPadding = if (isLastItem) 12.dp else 0.dp
            RestaurantItemRas1(
                viewModel.resList[it],
                viewModel.resList[it].distanceInKm,
                navHostController,
                viewModel, itemPadding
            )
            // }
        }
    }
}

@Composable
fun RestaurantItemRas1(
    restaurant: AllRestaurantResponse.Data,
    distanceInKm: String?,
    navController: NavHostController,
    viewModel: M1ViewModel, itemPadding: Dp
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .clickable {
                viewModel.setSelectedId(restaurant._id.toString() ?: "0")
                (context as OrderFoodActivity).selectedId = restaurant._id.toString() ?: "0"
                (context as OrderFoodActivity).distance = restaurant.distanceInKm.toString() ?: "0"
                viewModel.setDistance(distanceInKm.toString())
                navController.navigate("detail_food_screen")
            }) {
        Box(
            modifier = Modifier
                .height(145.dp)
                .width(262.dp)
                .padding(start = 16.dp, end = itemPadding)
        ) {
            AsyncImage(
                model = restaurant.addressDetails?.resLogo,
                contentDescription = "",
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(color = Color(0xFFD5D0D0))
                    .height(135.dp),
                contentScale = ContentScale.FillBounds,
            )

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(20.dp)
                    .background(
                        Color.White, shape = RoundedCornerShape(12.dp)
                    )
                    .padding(7.dp)
                    .align(Alignment.BottomEnd)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.delivery_charge),
                    contentDescription = ""
                )

                Spacer(modifier = Modifier.width(5.dp))
                androidx.compose.material3.Text(
                    text = "KD  ${restaurant.deliveryAmount}",
                    fontSize = 10.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                    color = Color(0xFF333333)
                )
            }

            val icon = if (restaurant.isWishlist == true) {
                painterResource(id = R.drawable.faavourite_active)
            } else {
                painterResource(id = R.drawable.faavourite_inactive)
            }


            if (SharedPreference.get(context).isLogin) {
                Image(
                    painter = icon,
                    contentDescription = "",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .background(
                            shape = CircleShape, color = Color(0xFFF5F5F5)
                        )
                        .padding(5.dp)
                        .clickable {
                            CustomLoader.showLoader(context as Activity)
                            viewModel.addRemoveWishListApi(
                                restaurant._id.toString(),
                                SharedPreference.get(context).accessToken
                            )
                        })
            }
        }

        Spacer(modifier = Modifier.height(5.dp))

        Column(modifier = Modifier.padding(horizontal = 12.dp)) {
            if (restaurant.resName.toString().isNotEmpty()) {
                Text(
                    text = restaurant.resName ?: "",
                    color = Color(0xFF000000),
                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(5.dp))
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 5.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.rating_star), contentDescription = ""
                )

                androidx.compose.material3.Text(
                    text = "4.3",
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 5.dp),
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                    color = Color(0xFF1D815D)
                )

                VerticalDivider(
                    thickness = 0.5.dp,
                    color = Color(0xFF707070),
                    modifier = Modifier
                        .height(12.dp)
                        .padding(horizontal = 8.dp)
                )
                Text(
                    text = "${String.format("%.2f", distanceInKm?.toDouble())} kms",
                    color = Color(0xFF333333),
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                    fontSize = 12.sp
                )

                /*VerticalDivider(
                    thickness = 0.5.dp,
                    color = Color(0xFF707070),
                    modifier = Modifier
                        .height(12.dp)
                        .padding(horizontal = 8.dp))*/
                Text(
                    text = "",
                    color = Color(0xFF333333),
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                    fontSize = 12.sp
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                modifier = Modifier.padding(top = 5.dp)
            ) {
//                val resCategoryNames = restaurant.resCategory?.map { it.resCategory }?.joinToString("|")
                val resCategoryNames =
                    restaurant.resCategory?.map { it.cuisineName }?.joinToString("  |  ")


                Text(
                    text = "$resCategoryNames",
                    fontSize = 10.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    color = Color(0xFF8F8F8F)
                )

                VerticalDivider(thickness = 1.dp, color = Color(0xFF8F8F8F))
            }

            /*Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 5.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.rating_star),
                    contentDescription = ""
                )

                Text(
                    text = "Top Rated",
                    fontSize = 10.sp,
                    modifier = Modifier.padding(start = 5.dp),
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    color = Color(0xFF1D815D)
                )
            }*/
        }
    }
}





