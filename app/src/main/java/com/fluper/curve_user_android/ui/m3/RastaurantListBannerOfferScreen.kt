package com.fluper.curve_user_android.ui.m3

import android.app.Activity
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.GetBannerOfferResponse
import com.fluper.curve_user_android.ui.AnimatedShimmerItems
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m5.AdminPackageItemsAddedScreen
import com.fluper.curve_user_android.ui.m5.PackageDetailScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.CommonBackButton1
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel

class RastaurantBannerOfferScreen : ComponentActivity() {
    private val viewModel: M1ViewModel by viewModels()
    private val foodPackageViewModel: FoodPackageViewModel by viewModels()
    var selectedId = ""
    var distance = ""
    private var mOfferId: String? = null
    private var packageClicke: String? = null
    var restaurantPackageId = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mOfferId = intent.getStringExtra("offer_id")
        packageClicke = intent.getStringExtra("packageClick")
        Log.d("TAG", "onCreate: $mOfferId")
        setContent {
            greenStatusBarApp(activity = this, Color.White)
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = colorResource(id = R.color.white))
            ) {

                val navController = rememberNavController()
                MyAppNavBanner(
                    context = this,
                    viewModel = viewModel,
                    foodPackageViewModel = foodPackageViewModel,
                    navController = navController
                )
                /* LaunchedEffect(key1 = Unit) {
                     homeAllRestaurantBannerApi(
                         viewModel,
                         this@RastaurantBannerOfferScreen,
                         mOfferId)
                 }
                 TopSectionRasBanner(viewModel, navHostController = navController)*/
            }
        }
    }

    @Composable
    fun MyAppNavBanner(
        viewModel: M1ViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
        context: Activity,
        foodPackageViewModel: FoodPackageViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
        navController: NavHostController
    ) {
        NavHost(navController = navController, startDestination = "top_section") {
            composable("top_section") {
                RestaurantDisplayScreenBanner(viewModel, context, navController)
            }

            composable("package_details") {
                PackageDetailScreen(
                    context,
                    navController,
                    foodPackageViewModel,
                    viewModel
                )
            }
            composable("package_items_added") {
                AdminPackageItemsAddedScreen(
                    context,
                    navController,
                    foodPackageViewModel
                )
            }

            composable("detail_food_screen") {
                DetailsScreen(context = context, navController = navController)
            }
        }
    }


    @Composable
    fun RestaurantDisplayScreenBanner(
        viewModel: M1ViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
        context: Context,
        navHostController: NavHostController
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(color = colorResource(id = R.color.white))
        ) {
            LaunchedEffect(key1 = Unit) {
                homeAllRestaurantBannerApi(viewModel, this@RastaurantBannerOfferScreen, mOfferId)
            }
            TopSectionRasBanner(viewModel, navHostController)
        }
    }

    fun homeAllRestaurantBannerApi(viewModel: M1ViewModel, context: Context, mOfferId: String?) {
        if (viewModel.checkInternetConnection()) {
            if (mOfferId != null) {
                viewModel.getBannerOfferRestaurants(
                    mOfferId,
                    BottomNavigationActivity.lat.toString(),
                    BottomNavigationActivity.lng.toString(), ""
                )
            }
        }
    }

    fun searchAllRestaurants(viewModel: M1ViewModel, searchKeyword: String, context: Context) {
        viewModel.searchAllRestaurant(SharedPreference.get(context).accessToken, searchKeyword)
    }

    @Composable
    fun greenStatusBarApp(activity: Activity, color: Color) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            activity.window.insetsController?.setSystemBarsAppearance(
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
            )
        } else {
            @Suppress("DEPRECATION") activity.window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }

        // Optional: Change the status bar color
        activity.window.statusBarColor = ContextCompat.getColor(activity, R.color.white)
    }

    @Composable
    fun TopSectionRasBanner(viewModel: M1ViewModel, navHostController: NavHostController) {
        val scroll = rememberScrollState()
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(colorResource(id = R.color.white)),
            contentAlignment = Alignment.CenterStart
        ) {
            // Navigation Icon
            val context = LocalContext.current
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .background(Color(0xFFFFFFFF)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                CommonBackButton1(
                    title = "Restaurant ",
                    context = context as Activity,
                    R.drawable.back_btn,
                    R.font.montserrat_semibold,
                    R.color.text_black,
                    R.drawable.notification_1
                )

                Column(modifier = Modifier.verticalScroll(scroll)) {
                    SearchSectionRas(viewModel, context)

                    Spacer(modifier = Modifier.height(10.dp))

                    // Observe the restaurant data from ViewModel
                    val dataAllRestaurants by viewModel.responseGetBannerByOffer.observeAsState()

                    var isLoading =
                        dataAllRestaurants?.data == null || dataAllRestaurants?.data.isNullOrEmpty()

                    if (isLoading) {
                        Column {
                            repeat(5) {
                                AnimatedShimmerItems()

                            }
                        }
                    } else {
                        if (dataAllRestaurants?.data?.isNotEmpty() == true) {
                            RestaurantTitle(
                                title = "All Restaurants", viewModel, navHostController, context
                            )
                        } else {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {

                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    LottieAnimationView(
                                        assetName = "loading_animation.json"
                                    )
                                    Spacer(modifier = Modifier.height(16.dp)) // Add some space between animation and text
                                    Text(
                                        text = stringResource(R.string.no_restaurant_found),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 14.sp,
                                        color = colorResource(id = R.color.gray_9D9D9D),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

            }
        }
    }

    @Composable
    fun LottieAnimationView(assetName: String) {
        // Load the Lottie animation
        val composition by rememberLottieComposition(LottieCompositionSpec.Asset(assetName))
        val progress by animateLottieCompositionAsState(
            composition = composition,
            iterations = LottieConstants.IterateForever // Repeat the animation
        )
        LottieAnimation(
            composition = composition,
            progress = progress,
            modifier = Modifier
                .size(150.dp) // Set the desired size of the animation
                .aspectRatio(1f) // Ensure the animation is square-shaped
        )
    }

    @Composable
    fun SearchSectionRas(viewModel: M1ViewModel, context: Context) {
        var search by remember { mutableStateOf("") }
        var showSearch by remember { mutableStateOf(false) }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 10.dp),
                    value = search,
                    onValueChange = {
                        if (it.length > 0) {
                            showSearch = true
                        } else {
                            showSearch = false
                        }
                        search = it

                        viewModel.getBannerOfferRestaurants(
                            mOfferId ?: "",
                            BottomNavigationActivity.lat.toString(),
                            BottomNavigationActivity.lng.toString(), search = search
                        )
                    },
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color.Black
                    ),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFFF8F8F8),
                        focusedContainerColor = Color(0xFFF8F8F8),
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(8.dp),
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_restaurant_food),
                            fontSize = 10.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            color = Color(0xFFAEAEAE)
                        )
                    },
                    trailingIcon = {
                        if (showSearch) {
                            Image(
                                painter = painterResource(id = R.drawable.cross),
                                contentDescription = "cross",
                                modifier = Modifier
                                    .size(12.dp)
                                    .clickable {
                                        showSearch = false
                                        search = ""
                                        viewModel.getBannerOfferRestaurants(
                                            mOfferId ?: "",
                                            BottomNavigationActivity.lat.toString(),
                                            BottomNavigationActivity.lng.toString(),
                                            ""
                                        )
                                    },
                                colorFilter = ColorFilter.tint(color = Color(0xFF33BD8C))
                            )
                        }
                    },
                    leadingIcon = {
                        Image(
                            painter = painterResource(id = R.drawable.search),
                            contentDescription = "Search Icon"
                        )
                    }

                )

                Box(
                    modifier = Modifier
                        .size(60.dp) // Adjust the size as needed
                        .background(colorResource(id = R.color.gray_f8), shape = RoundedCornerShape(8.dp))
                        .clip(shape = RoundedCornerShape(8.dp))
                        .clickable {
                            // Handle filter button click here
                        }, contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.filter),
                        contentDescription = "Filter Icon"
                    )
                }
            }
        }
    }

    @Composable
    private fun RestaurantTitle(
        title: String,
        viewModel: M1ViewModel,
        navHostController: NavHostController,
        context: Context
    ) {
        val resData by viewModel.responseGetBannerByOffer.observeAsState()
        if (resData?.data?.toString() != "null") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Text(
                    text = stringResource(R.string.offer_restaurants),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    color = Color(0xFF333333)
                )
            }

            //  if (!viewModel.resList.isNullOrEmpty()) {
            resData?.data?.forEach { it ->
                // if (it<viewModel.resList.size-1){
                RestaurantItemRas(it, navHostController, viewModel, context = context)
                //    }
            }
            Divider(
                color = Color(0XFFE8E8E8),
                thickness = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp)
            )

        }
    }

    @Composable
    fun RestaurantItemRas(
        restaurant: GetBannerOfferResponse.Data,
        navHostController: NavHostController,
        viewModel: M1ViewModel,
        context: Context
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .background(
                    Color.White, RoundedCornerShape(12.dp)
                ) // Optional: Background and shape
                .clickable {
                    if (packageClicke.equals("yes")) {
                        (context as RastaurantBannerOfferScreen).restaurantPackageId =
                            restaurant?._id.toString()
                        navHostController.navigate("package_details")
                    } else if (packageClicke.equals("supp")) {
                        (context as OrderFoodActivity).supplementPackageId =
                            restaurant?._id.toString()
                        (context as OrderFoodActivity).selectedIdSupplement =
                            restaurant?._id.toString()
                        (context as OrderFoodActivity).distanceSupplement =
                            restaurant?.distanceInKm.toString() ?: "0"
                        navHostController.navigate("supplements_detail_screen")
                    } else {
                        selectedId = restaurant._id.toString() ?: "0"
                        distance = restaurant.distanceInKm.toString() ?: "0"
                        viewModel.setDistance(restaurant.distanceInKm.toString())
                        navHostController.navigate("detail_food_screen")
                    }

                }) {
            Box(modifier = Modifier.height(145.dp)) {
                AsyncImage(
                    model = if (!restaurant.addressDetails?.resLogo.isNullOrEmpty()) {
                        restaurant.addressDetails?.resLogo
                    } else {

                    },

                    contentDescription = "",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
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
                    androidx.compose.material3.Text(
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
                            .padding(5.dp))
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
                        painter = painterResource(id = R.drawable.rating_star),
                        contentDescription = ""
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
                    androidx.compose.material3.Text(
                        text = "${String.format("%.2f", restaurant.distanceInKm?.toDouble())} kms",
                        color = Color(0xFF333333),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp
                    )
                }
//            val resCategoryNames = restaurant.resCategory?.map { it.resCategory }?.joinToString("|")
                val resCategoryNames =
                    restaurant.resCategory?.map { it?.cuisineName }?.joinToString("  |  ")

                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.padding(top = 5.dp)
                ) {
                    Text(
                        text = "$resCategoryNames",
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0xFF8F8F8F)
                    )
                }
            }


        }
    }
}
