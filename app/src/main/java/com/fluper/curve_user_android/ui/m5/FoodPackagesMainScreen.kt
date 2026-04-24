package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.fontscaling.MathUtils.lerp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.LayoutFoodpackageBinding
import com.fluper.curve_user_android.ui.AnimatedShimmerOrder
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.FILTERSURVEY
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.calories
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.goalKey
import com.fluper.curve_user_android.ui.m3.lineView
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.InternetConnection
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.displayErrorMessage
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("RestrictedApi", "UnrememberedMutableInteractionSource")
@Composable
fun FoodPackageMainScreens(viewModel: FoodPackageViewModel, navController: NavHostController) {
    val serviceBanner by viewModel.adminServiceBannerResponse.observeAsState()
    val context = LocalContext.current
    val itemSpacing = 12.dp
    val contentPadding by remember { mutableStateOf(if ((serviceBanner?.data?.size ?: 0) < 2) 16.dp else 20.dp) }
    val actualSize = serviceBanner?.data?.size ?: 0
    val infinitePageCount = if (actualSize > 0) Int.MAX_VALUE else 0
    val scope = rememberCoroutineScope()


    var isLoading by remember { mutableStateOf(true) }
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(2000L)
        viewModel.isPopupVisible.value=true
        isLoading = false
    }

    LaunchedEffect(Unit) {
       // CustomLoader.showLoader(context as Activity)
        viewModel.restaurantPackageListApi(BottomNavigationActivity.lng.toString(), BottomNavigationActivity.lat.toString(), "", calories, goalKey,SharedPreference.get(context).accessToken)
        viewModel.adminServiceBanner(SharedPreference.get(context).accessToken)
    }

    if (InternetConnection.checkConnection(context)) {
        if(isLoading) {
            Column {
                repeat(4) {
                    AnimatedShimmerOrder()
                }
            }
        }
    }else {

    }

    if (viewModel.isPopupVisible.value) {
            AlertDialog(onDismissRequest = { viewModel.isPopupVisible.value = false },
                properties = DialogProperties(dismissOnClickOutside = false)) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .width(350.dp)
                        .height(370.dp)
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding()
                                .clickable(
                                    interactionSource = MutableInteractionSource(),
                                    indication = null,
                                    enabled = true
                                ) { viewModel.isPopupVisible.value = true },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = stringResource(R.string.welcome_to_curve),
                                color = Color(0xFF33BD8C),
                                fontSize = 18.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                            Text(
                                text = stringResource(R.string.find_the_right_meal_plan_for_your_goal),
                                color = Color(0xFF9D9D9D),
                                fontSize = 11.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp, start = 24.dp, end = 24.dp),
                                horizontalArrangement = Arrangement.Absolute.SpaceBetween) {
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally) {
                                    Image(
                                        painter = painterResource(id = R.drawable.lose_weight_1),
                                        contentDescription = null,
                                        modifier = Modifier.size(30.dp))
                                    Text(
                                        text = stringResource(R.string.lose),
                                        color = Color(0xFF33BD8C),
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                }

                                Column(
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally) {
                                    Image(
                                        painter = painterResource(id = R.drawable.maintain_weight_1),
                                        contentDescription = null,
                                        modifier = Modifier.size(30.dp))
                                    Text(
                                        text = stringResource(R.string.maintain),
                                        color = Color(0xFF33BD8C),
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                }
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally) {
                                    Image(
                                        painter = painterResource(id = R.drawable.gain_weight_1),
                                        contentDescription = null,
                                        modifier = Modifier.size(30.dp))
                                    Text(
                                        text = stringResource(R.string.gain),
                                        color = Color(0xFF33BD8C),
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.need_help_choosing_the_right_meal_plan),
                                Modifier.fillMaxWidth(),
                                color = Color(0xFF333333),
                                textAlign = TextAlign.Center,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                fontSize = 12.sp)
                            Text(
                                text = stringResource(R.string.click_below_and_we_will_find_the_best_plan_based_on_your_caloric_needs),
                                Modifier
                                    .fillMaxWidth()
                                    .padding(),
                                color = Color(0xFF9D9D9D),
                                textAlign = TextAlign.Center,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 10.sp)
                            Spacer(modifier = Modifier.height(18.dp))
                            Button(
                                onClick = {
                                    viewModel.isPopupVisible.value = false
                                    navController.navigate("survey_first_screen")
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(36.dp)
                                    .padding(start = 16.dp, end = 16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0XFF33BD8C))) {
                                Text(
                                    text = stringResource(R.string.calculate),
                                    textAlign = TextAlign.Center,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    fontSize = 14.sp,
                                    color = Color.White)
                            }
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(
                                text = stringResource(R.string.skip),
                                Modifier
                                    .fillMaxWidth()
                                    .clickable(
                                        interactionSource = MutableInteractionSource(),
                                        indication = null,
                                        enabled = true
                                    ) {
                                        viewModel.isPopupVisible.value = false
                                    },
                                textAlign = TextAlign.Center,
                                color = Color(0xFF33BD8C),
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                fontSize = 14.sp)
                        }
                    }
                }
            }
        }

       val pagerState = rememberPagerState(initialPage = infinitePageCount / 2, pageCount = {
            if ((serviceBanner?.data?.size
                    ?: 0) > 1) infinitePageCount else serviceBanner?.data?.size ?: 0
        })
      var scroll = rememberScrollState()

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scroll)
                    .background(color = colorResource(id = R.color.white))) {

                if (viewModel.selectedTabIndexValue.value == 0) {
                    SearchRestaurant(viewModel = viewModel, context = context, navController)
                } else {
                    SearchRestuarntAdmin(viewModel = viewModel, context = context)

                }
                Spacer(modifier = Modifier.height(12.dp))

                if (viewModel.selectedTabIndexValue.value == 0) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        HorizontalPager(
                            state = pagerState,
                            modifier = Modifier,
                            flingBehavior = PagerDefaults.flingBehavior(
                                state = pagerState, snapPositionalThreshold = 0.1f),
                            contentPadding = PaddingValues(horizontal = contentPadding),
                            pageSpacing = itemSpacing) { page ->
                            val actualPage = if (actualSize > 0) page % actualSize else 0
                            Box(modifier = Modifier.padding(horizontal = 0.dp)) {
                                AsyncImage(model = null,
                                    contentDescription = "Image $actualPage",
                                    contentScale = ContentScale.FillBounds,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(160.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(color = Color(0xFFE8F8F2))
                                        .clickable(
                                            interactionSource = MutableInteractionSource(),
                                            indication = null,
                                            enabled = true
                                        ) {
                                            scope.launch { pagerState.animateScrollToPage(page) }
                                        })

                                Column(
                                    modifier = Modifier
                                        .padding()
                                        .clickable { viewModel.isPopupVisible.value = true },
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = stringResource(R.string.welcome_to_curve),
                                        color = Color(0xFF33BD8C),
                                        fontSize = 18.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                    Text(
                                        text = stringResource(R.string.find_the_right_meal_plan_for_your_goal),
                                        color = Color(0xFF9D9D9D),
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 12.dp, start = 24.dp, end = 24.dp),
                                        horizontalArrangement = Arrangement.Absolute.SpaceBetween) {
                                        Column(
                                            verticalArrangement = Arrangement.spacedBy(4.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally) {
                                            Image(
                                                painter = painterResource(id = R.drawable.lose_weight_1),
                                                contentDescription = null,
                                                modifier = Modifier.size(30.dp))
                                            Text(
                                                text = stringResource(R.string.lose),
                                                color = Color(0xFF33BD8C),
                                                fontSize = 11.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                        }

                                        Column(
                                            verticalArrangement = Arrangement.spacedBy(6.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally) {
                                            Image(
                                                painter = painterResource(id = R.drawable.maintain_weight_1),
                                                contentDescription = null,
                                                modifier = Modifier.size(30.dp))
                                            Text(
                                                text = stringResource(R.string.maintain),
                                                color = Color(0xFF33BD8C),
                                                fontSize = 11.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                        }
                                        Column(
                                            verticalArrangement = Arrangement.spacedBy(6.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally) {
                                            Image(
                                                painter = painterResource(id = R.drawable.gain_weight_1),
                                                contentDescription = null,
                                                modifier = Modifier.size(30.dp))
                                            Text(
                                                text = stringResource(R.string.gain),
                                                color = Color(0xFF33BD8C),
                                                fontSize = 11.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        HorizontalPager(
                            state = pagerState,
                            modifier = Modifier,
                            flingBehavior = PagerDefaults.flingBehavior(
                                state = pagerState, snapPositionalThreshold = 0.1f),
                            contentPadding = PaddingValues(horizontal = contentPadding),
                            pageSpacing = itemSpacing) { page ->
                            val actualPage = if (actualSize > 0) page % actualSize else 0
                            val banner = serviceBanner?.data?.get(actualPage)

                            if (actualSize == 1) {
                                Box(
                                    modifier = Modifier.fillMaxSize()) {
                                    AsyncImage(
                                        model = banner?.image,
                                        contentDescription = "Image ${banner?.name}",
                                        contentScale = ContentScale.FillBounds,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(160.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(color = Color(0xFFD5D0D0)))
                                    var valueDisplay: String = ""
                                    if (banner?.offerRef?.percentDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${banner?.offerRef?.percentDiscountValue}% OFF"
                                    } else if (banner?.offerRef?.flatDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${banner?.offerRef?.flatDiscountValue} FLAT OFF"
                                    } else {
                                        valueDisplay = "BUY 1 GET 1 OFF"
                                    }

                                    Column(
                                        modifier = Modifier
                                            .padding(start = 20.dp)
                                            .align(Alignment.TopStart)) {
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

                                        Box(modifier = Modifier
                                            .clickable {
                                                viewModel.adminPackageOfferId.value =
                                                    banner?.offerRef?._id.toString()
                                                navController.navigate("admin_package_offer_restuarnt_screen")
                                            }
                                            .background(
                                                color = Color(0xFF33BD8C),
                                                shape = CircleShape
                                            ),
                                            contentAlignment = Alignment.Center) {
                                            Text(
                                                text = stringResource(R.string.order_now),
                                                fontSize = 10.sp,
                                                modifier = Modifier.padding(
                                                    horizontal = 15.dp,
                                                    vertical = 8.dp),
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

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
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
                                                enabled = true
                                            ) {
                                                scope.launch {
                                                    pagerState.animateScrollToPage(page)
                                                }
                                            })

                                    var valueDisplay: String = ""
                                    if (banner?.offerRef?.percentDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${banner?.offerRef?.percentDiscountValue}% OFF"
                                    } else if (banner?.offerRef?.flatDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${banner?.offerRef?.flatDiscountValue} FLAT OFF"
                                    } else {
                                        valueDisplay = "BUY 1 GET 1 OFF"
                                    }
                                    Column(
                                        modifier = Modifier
                                            .padding(start = 20.dp)
                                            .align(Alignment.TopStart)) {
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
                                        Spacer(modifier = Modifier.height(30.dp))
                                        val context = LocalContext.current
                                        Box(modifier = Modifier
                                            .background(
                                                color = Color(0XFF7EA269), shape = CircleShape
                                            )
                                            .clickable {
                                                viewModel.adminPackageOfferId.value =
                                                    banner?.offerRef?._id.toString()
                                                navController.navigate("admin_package_offer_restuarnt_screen")
                                            }, contentAlignment = Alignment.BottomEnd) {
                                            Text(
                                                text = stringResource(R.string.order_now),
                                                fontSize = 10.sp,
                                                modifier = Modifier.padding(
                                                    horizontal = 15.dp,
                                                    vertical = 8.dp),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color.White)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                CustomTabsFoodPackage(
                    navController = navController,
                    foodPackageViewModel = viewModel)
            }
        }

}

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun SearchRestaurant(viewModel: FoodPackageViewModel, context: Context, navController: NavHostController) {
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
                    navController.navigate("search_rest_screen")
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
                        navController.navigate("search_rest_screen")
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

            Box(modifier = Modifier
                .padding(start = 8.dp)
                .size(50.dp)
                .background(
                    color = colorResource(id = R.color.gray_f8),
                    shape = RoundedCornerShape(8.dp)
                )
                .clickable(
                    interactionSource = MutableInteractionSource(),
                    indication = null,
                    enabled = true
                ) {
                    filterFoodPackgesMonths(context, viewModel)
                },
                contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(id = R.drawable.filter),
                    contentDescription = "Filter Icon")
            }
        }
    }
}


@Composable
fun SearchRestuarntAdmin(viewModel: FoodPackageViewModel, context: Context) {
    var search by remember { mutableStateOf("") }
    var showSearch by remember { mutableStateOf(false) }

    Box(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            TextField(modifier = Modifier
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
                    viewModel.adminPackagesListApi(BottomNavigationActivity.lng.toString(), BottomNavigationActivity.lat.toString(),search,viewModel.adminFilterIndex.value.toString(),
                        "",
                        SharedPreference.get(context).accessToken)
                },
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    color = Color.Black),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFF8F8F8),
                    focusedContainerColor = Color(0xFFF8F8F8),
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent),
                shape = RoundedCornerShape(8.dp),
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_restaurant_packages),
                        fontSize = 8.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0xFFAEAEAE))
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
                                    viewModel.adminPackagesListApi(
                                        BottomNavigationActivity.lng.toString(),
                                        BottomNavigationActivity.lat.toString(),
                                        search,
                                        viewModel.adminFilterIndex.value.toString(),
                                        "",
                                        SharedPreference.get(context).accessToken
                                    )
                                },
                            colorFilter = ColorFilter.tint(color = Color(0xFF33BD8C)))
                    }
                },
                leadingIcon = {
                    Image(
                        painter = painterResource(id = R.drawable.search),
                        contentDescription = "Search Icon")
                })

            Box(modifier = Modifier
                .size(60.dp)
                .background(
                    colorResource(id = R.color.gray_f8), shape = RoundedCornerShape(8.dp)
                )
                .clickable {
                    filterFoodPackgesMonths(context, viewModel)
                }, contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(id = R.drawable.filter),
                    contentDescription = "Filter Icon")
            }
        }
    }
}

/***************filter section***********************/
fun filterFoodPackgesMonths(context: Context,viewModel: FoodPackageViewModel) {
    val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
    val binding = LayoutFoodpackageBinding.inflate(LayoutInflater.from(context))
    dialog.setContentView(binding.root)
    dialog.show()
    if(viewModel.selectedTabIndexValue.value == 0){
        binding.mHighToLow.setText("High to Low")
        binding.mLowToHigh.setText("Low to High")
    }else{
        binding.mHighToLow.setText("Weekly")
        binding.mLowToHigh.setText("Monthly")
    }
    binding.mHighToLow.setOnClickListener {
        dialog.dismiss()
        viewModel.adminFilterIndex.value = CommonUtils.DURATION.WEEKLY.type
        CustomLoader.showLoader(context as Activity)
        viewModel.adminPackagesListApi(
            BottomNavigationActivity.lng.toString(), BottomNavigationActivity.lat.toString(),"",viewModel.adminFilterIndex.value.toString(),
            "",
            SharedPreference.get(context).accessToken)
    }
    binding.mLowToHigh.setOnClickListener {
        dialog.dismiss()
        viewModel.adminFilterIndex.value = CommonUtils.DURATION.MONTHLY.type
        CustomLoader.showLoader(context as Activity)
        viewModel.adminPackagesListApi(BottomNavigationActivity.lng.toString(), BottomNavigationActivity.lat.toString(),"",viewModel.adminFilterIndex.value.toString(),
            "",
            SharedPreference.get(context).accessToken)
    }
    binding.backBtn.setOnClickListener {
        dialog.dismiss()
    }
}

@Composable
fun CustomTabsFoodPackage(navController: NavHostController,
                          foodPackageViewModel: FoodPackageViewModel) {
    val context = LocalContext.current

    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabTitles = listOf(stringResource(R.string.restaurant_package), stringResource(R.string.admin_packages))
    var selectedPos by remember { mutableStateOf(0) }
    foodPackageViewModel.selectedTabIndexValue.value= selectedPos

    Box(modifier = Modifier
        .fillMaxWidth()
        .background(Color.White)
        .padding(horizontal = 10.dp)) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(30.dp),
            verticalAlignment = Alignment.CenterVertically) {
            items(tabTitles.size) { pos ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    androidx.compose.material.Text(
                        text = tabTitles[pos],
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 15.dp)
                            .clickable {
                                selectedPos = pos
                                foodPackageViewModel.selectedTabIndexValue.value = selectedPos
                            },
                        color = if (selectedPos == pos) Color(0XFF333333) else Color(0XFF333333).copy(
                            alpha = 0.3f),

                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                    if (selectedPos == pos) {
                        HorizontalDivider(modifier = Modifier.width(93.dp),
                            thickness = 2.dp,
                            color = Color(0XFF33BD8C))
                    }
                }
            }
        }
        lineView(modifier1 = Modifier.align(Alignment.BottomCenter), 1.dp)
    }
    when (selectedPos) {
        0 -> RestaurantPackage(navController,foodPackageViewModel,context as Activity)
        1 -> AdminPackage(navController,foodPackageViewModel,context as Activity)
    }
}


