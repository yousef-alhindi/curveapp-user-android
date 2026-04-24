package com.fluper.curve_user_android.ui.home

import android.app.Activity
import android.content.Intent
import android.graphics.Color.parseColor
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.annotation.StringRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.ResponseBannerApi
import com.fluper.curve_user_android.ui.AnimatedShimmer
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.home.orderfood.textViewSemiBold
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.ui.m7.RastaurantBannerOfferScreenSupplement
import com.fluper.curve_user_android.ui.m8.RastaurantBannerOfferScreenGym
import com.fluper.curve_user_android.ui.registration.ui.login.startActivity
import com.fluper.curve_user_android.ui.uat.LoyaltyRewardsScreen
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.removeZero
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel

import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.delay


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ImageSliderWithDotsOverlay(
    bannerData: List<ResponseBannerApi.Data>,
    model: M1ViewModel,
    value: String,
    bgColor: (Color) -> Unit
) {
    val context = LocalContext.current
    val actualSize = bannerData.size
    if (actualSize == 0) return

    val infinitePageCount = Int.MAX_VALUE
    val initialPage = (infinitePageCount / 2) - 3

    val pagerState = rememberPagerState(
        initialPage = initialPage,
        pageCount = { infinitePageCount })

    val bannerDataColors = bannerData.map { it.colorCode }

// Determine color for background or API response
    val apiColor: Color = if (model.color.value.contains("#")) {
        val hexColor = model.color.value.removePrefix("#")
        Color(parseColor("#$hexColor"))
    } else {
        colorResource(id = R.color.green)
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(5000) // Auto-scroll delay
            val nextPage = (pagerState.currentPage + 1) % infinitePageCount
            pagerState.animateScrollToPage(nextPage)
        }
    }

    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context as Activity)
        model.loyaltyHistory(
            accessToken = SharedPreference.get(context).accessToken,
            userId = SharedPreference.get(context).userID
        )
    }


// Track forward and backward scroll direction
    var isScrollingForward by remember { mutableStateOf(true) }
    var previousPage by remember { mutableStateOf(initialPage % actualSize) }

    LaunchedEffect(pagerState.currentPage) {
        val currentPage = pagerState.currentPage % actualSize // Normalize page

        // Update scrolling direction based on page change
        if (currentPage != previousPage) {
            isScrollingForward =
                currentPage > previousPage || (previousPage == actualSize - 1 && currentPage == 0)
            previousPage = currentPage
        }

        // Update model color based on current page
        if (bannerDataColors.isNotEmpty()) {
            model.color.value = bannerDataColors[currentPage]
        }
    }


    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context as Activity)
        model.getAllOrdersAppi(
            SharedPreference.get(context).userID,
            "all",
            SharedPreference.get(context).accessToken
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
    )
    {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .background(color = apiColor)
        )
        { page ->
            val pageIndex = page % actualSize
            val currentData = bannerData.getOrNull(pageIndex) ?: return@HorizontalPager
            bgColor(apiColor)

            Box {
                AsyncImage(
                    model = currentData.image,
                    contentDescription = "Image $pageIndex",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.BottomCenter)
                        .background(color = apiColor)
                )

                var valueDisplay: String = ""
                if (currentData?.offerRef?.percentDiscountValue != 0) {
                    valueDisplay = stringResource(
                        R.string.get_off,
                        currentData?.offerRef?.percentDiscountValue ?: 0
                    )
                } else if (currentData?.offerRef?.flatDiscountValue != 0) {
                    valueDisplay = stringResource(
                        R.string.get_flat_off,
                        currentData?.offerRef?.flatDiscountValue ?: 0
                    )

                } else if (currentData?.offerRef?.bogoValues?.buy != 0) {
                    valueDisplay = stringResource(
                        R.string.buy_get_off,
                        currentData?.offerRef?.bogoValues?.buy ?: 0,
                        currentData?.offerRef?.bogoValues?.get ?: 0
                    )
                }

                Column(modifier = Modifier.padding(start = 20.dp)) {
                    Spacer(modifier = Modifier.height(160.dp))
                    Text(
                        text = valueDisplay,
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        color = Color.White
                    )
                    Box(modifier = Modifier.width(160.dp)) {
                        Text(
                            text = currentData.name ?: "",
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 11.sp,
                            color = Color.White,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .background(color = Color.White, shape = CircleShape)
                            .clickable {
                                if (currentData.service.equals("Food")) {
                                    val intent =
                                        Intent(context, RastaurantBannerOfferScreen::class.java)
                                    intent.putExtra("offer_id", currentData?.offerRef?._id)
                                    context.startActivity(intent)
                                } else if (currentData.service.equals("Package")) {
                                    val intent =
                                        Intent(
                                            context,
                                            RastaurantBannerOfferScreenSupplement::class.java
                                        )
                                    intent.putExtra("offer_id", currentData?.offerRef?._id)
                                    context.startActivity(intent)
                                } else if (currentData?.service.equals("Gym")) {
                                    val intent =
                                        Intent(context, RastaurantBannerOfferScreenGym::class.java)
                                    intent.putExtra("offer_id", currentData?.offerRef?._id)
                                    context.startActivity(intent)
                                }
                            }, contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.order_now),
                            fontSize = 10.sp,
                            modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color(0XFF33BD8C)
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Log.d("TAG", "ImageSliderWithDotsOverlay: PAg ${pagerState.currentPage % actualSize}")
            DotsIndicator(
                totalDots = actualSize, selectedIndex = pagerState.currentPage % actualSize
            )
        }
    }

}

@Composable
fun DotsIndicator(totalDots: Int, selectedIndex: Int) {
    Row(
        horizontalArrangement = Arrangement.Center, modifier = Modifier.padding(6.dp)
    ) {
        for (index in 0 until totalDots) {
            IndicatorDot(isSelected = index == selectedIndex)
        }
    }
}

@Composable
fun IndicatorDot(
    isSelected: Boolean,
    selectedColor: Color = Color(0xFF33BD8C),
    unselectedColor: Color = Color.White
) {
    val dotWidth by animateDpAsState(targetValue = if (isSelected) 20.dp else 10.dp)
    val dotHeight by animateDpAsState(targetValue = 10.dp)
    val dotColor by animateColorAsState(targetValue = if (isSelected) selectedColor else unselectedColor)

    Box(
        modifier = Modifier
            .padding(4.dp)
            .size(width = dotWidth, height = dotHeight)
            .clip(CircleShape)
            .background(dotColor)
            .graphicsLayer {
                shape = RoundedCornerShape(percent = 10)
                clip = true
            })
}


@Composable
fun PreviewImageSliderWithDotsOverlay(
    model: M1ViewModel,
    value: String,
    topColor: (Color) -> Unit
) {
    val bannerList by model.bannerResponse.observeAsState()

    Column {
        if ((bannerList?.data?.size ?: 0) > 0) {
            ImageSliderWithDotsOverlay(
                bannerList?.data?.take(5) ?: arrayListOf(), model, value,
            ) {
                topColor(it)
            }
        } else {
            Spacer(modifier = Modifier.height(320.dp))
        }
    }
}


@Composable
fun onLocation(
    onRowClick: () -> Unit,
    value: String,
    scrollState: ScrollState,
    model: M1ViewModel
) {
    Column {
        Spacer(modifier = Modifier.height(30.dp))
        Row(
            modifier = Modifier.clickable(onClick = onRowClick),
            verticalAlignment = Alignment.CenterVertically

        ) {
            val isWhiteColor = model.color.value == "#ffffff"
            val isScrollLessThan870 = scrollState.value < 870

            Image(
                painter = painterResource(id = R.drawable.location_ic), // Use your drawable image here
                contentDescription = "Location Icon",
                modifier = Modifier.size(14.dp), // Set the desired size for the image
                colorFilter = if (isWhiteColor) {
                    null // No color tint for white color
                } else {
                    ColorFilter.tint(if (isScrollLessThan870) Color.White else Color.Black)
                }
            )
            Text(
                text = if (value.length > 25) value.substring(0, 25) + "..." else value,
                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                color = if (model.color.value == "#ffffff") {
                    Color.Black
                } else {
                    if (scrollState.value < 870) Color.White else Color.Black
                },
                fontSize = 12.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Dropdown",
                tint = if (model.color.value == "#ffffff") {
                    Color.Black
                } else {
                    if (scrollState.value < 870) Color.White else Color.Black
                }
            )

        }
    }
}

@Composable
fun FeatureItems(
    context: Activity,
    value: String,
    latl: LatLng,
    model: M1ViewModel,
    foodviewmodel: FoodPackageViewModel
) {


    val orderAllDataList by model.getAllOrdersResponse.observeAsState()

    Column(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {

                // --- Foods ---
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .height(88.dp)
                            .background(
                                brush = Brush.verticalGradient(
                                    listOf(Color(0XFFEEEEEE), Color(0XFFFCFCFC))
                                ),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                if (latl.latitude != 0.0) {
                                    context.startActivity(
                                        Intent(context, OrderFoodActivity::class.java)
                                            .putExtra("location", value.toString())
                                            .putExtra("lat", latl.latitude.toString())
                                            .putExtra("lng", latl.longitude.toString())
                                            .putExtra("selectedTab", "0")
                                    )
                                } else {
                                    context.startActivity(
                                        Intent(context, OrderFoodActivity::class.java)
                                            .putExtra("location", value.toString())
                                            .putExtra("lat", model.lat.value.toString())
                                            .putExtra("lng", model.lng.value.toString())
                                            .putExtra("selectedTab", "0")
                                    )
                                }
                            }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.food),
                            contentDescription = "",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .clip(RoundedCornerShape(8.dp))
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = stringResource(R.string._20_mins),
                        color = Color(0XFF3A3A3A),
                        fontSize = 8.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        modifier = Modifier
                            .background(Color(0XFFF8EA0F), RoundedCornerShape(4.dp))
                            .padding(horizontal = 11.dp, vertical = 3.dp),
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = stringResource(R.string.foods),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                    )
                }

                // --- Supplements ---
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .height(88.dp)
                            .background(
                                brush = Brush.verticalGradient(
                                    listOf(Color(0XFFEEEEEE), Color(0XFFFCFCFC))
                                ),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                if (latl.latitude != 0.0) {
                                    context.startActivity(
                                        Intent(context, OrderFoodActivity::class.java)
                                            .putExtra("location", value.toString())
                                            .putExtra("lat", latl.latitude.toString())
                                            .putExtra("lng", latl.longitude.toString())
                                            .putExtra("selectedTab", "1")
                                    )
                                } else {
                                    context.startActivity(
                                        Intent(context, OrderFoodActivity::class.java)
                                            .putExtra("location", value.toString())
                                            .putExtra("lat", model.lat.value.toString())
                                            .putExtra("lng", model.lng.value.toString())
                                            .putExtra("selectedTab", "1")
                                    )
                                }
                            }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.supplements),
                            contentDescription = "supplements",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .clip(RoundedCornerShape(8.dp))
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = stringResource(R.string._20_mins),
                        color = Color(0XFF3A3A3A),
                        fontSize = 8.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        modifier = Modifier
                            .background(Color(0XFFF8EA0F), RoundedCornerShape(4.dp))
                            .padding(horizontal = 11.dp, vertical = 3.dp),
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = stringResource(R.string.supplements),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .height(88.dp)
                            .background(
                                brush = Brush.verticalGradient(
                                    listOf(Color(0XFFEEEEEE), Color(0XFFFCFCFC))
                                ),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                SharedPreference.get(context).selectType = "others"
                                if (foodviewmodel.caloricIntake.value.isNotEmpty()) {
                                    foodviewmodel.caloricIntake.value = ""
                                    foodviewmodel.goalKey.value = ""
                                }
                                if (latl.latitude != 0.0) {
                                    context.startActivity(
                                        Intent(context, OrderFoodActivity::class.java)
                                            .putExtra("location", value.toString())
                                            .putExtra("lat", latl.latitude.toString())
                                            .putExtra("lng", latl.longitude.toString())
                                            .putExtra("selectedTab", "3")
                                    )
                                } else {
                                    context.startActivity(
                                        Intent(context, OrderFoodActivity::class.java)
                                            .putExtra("location", value.toString())
                                            .putExtra("lat", model.lat.value.toString())
                                            .putExtra("lng", model.lng.value.toString())
                                            .putExtra("selectedTab", "3")
                                    )
                                }
                            }) {
                        Image(
                            painter = painterResource(id = R.drawable.food_package),
                            contentDescription = "food",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .clip(RoundedCornerShape(8.dp))
                        )
                    }

                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.food_package),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .height(88.dp)
                            .background(
                                brush = Brush.verticalGradient(
                                    listOf(Color(0XFFEEEEEE), Color(0XFFFCFCFC))
                                ),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                if (latl.latitude != 0.0) {
                                    context.startActivity(
                                        Intent(context, OrderFoodActivity::class.java)
                                            .putExtra("location", value.toString())
                                            .putExtra("lat", latl.latitude.toString())
                                            .putExtra("lng", latl.longitude.toString())
                                            .putExtra("selectedTab", "2")
                                    )
                                } else {
                                    context.startActivity(
                                        Intent(context, OrderFoodActivity::class.java)
                                            .putExtra("location", value.toString())
                                            .putExtra("lat", model.lat.value.toString())
                                            .putExtra("lng", model.lng.value.toString())
                                            .putExtra("selectedTab", "2")
                                    )
                                }
                            }) {
                        Image(
                            painter = painterResource(id = R.drawable.gym_memebership),
                            contentDescription = stringResource(R.string.gym_membership),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .clip(RoundedCornerShape(8.dp))
                        )
                    }


                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.gym_membership),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                    )
                }

            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.past_orders),
            fontSize = 16.sp,
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            color = Color(0XFF333333),
            modifier = Modifier.padding(20.dp)
        )
        /*    var plist = ArrayList<PastList>()
            plist.add(PastList(R.drawable.ans_nutrition, stringResource(R.string.ans_nutrition)))
            plist.add(PastList(R.drawable.burger_king, stringResource(R.string.burger_king)))
            plist.add(PastList(R.drawable.wendys, stringResource(R.string.wendy_s)))
            plist.add(PastList(R.drawable.market_icon, stringResource(R.string.the_market)))*/
        Spacer(modifier = Modifier.height(8.dp))

        val dataList = orderAllDataList?.data ?: emptyList()

        LazyRow {
            items(dataList) { item ->

                Spacer(modifier = Modifier.width(20.dp))

                Column(verticalArrangement = Arrangement.Center) {

                    Box(
                        modifier = Modifier
                            .height(88.dp)
                            .width(91.dp)
                            .background(
                                color = Color(0XFFF6F6F6), shape = RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(R.drawable.wendys)/*rememberAsyncImagePainter(item)*/,
                            contentDescription = ""
                        )
                    }

                    Text(
                        text = item.restaurant.resName,
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color.Black
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.clock),
                            contentDescription = ""
                        )
                        Text(
                            text = context.getString(R.string._0_mins),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            fontSize = 10.sp,
                            modifier = Modifier.padding(start = 5.dp),
                            color = Color.DarkGray
                        )
                    }
                }
            }
        }

        if (dataList.isNullOrEmpty()) Text(
            text = stringResource(R.string.no_past_order),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color(0XFFF6F6F6), shape = RoundedCornerShape(10.dp))
                    .padding(16.dp)
            ) {
                Column {

                    Text(
                        text = stringResource(R.string.easiest_way_to),
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0XFF33BD8C)
                    )

                    Text(
                        text = stringResource(R.string.refer_and_earn),
                        modifier = Modifier.padding(top = 8.dp),
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        fontSize = 16.sp,
                        color = Color(0XFF333333)
                    )
                    Text(
                        text = stringResource(R.string.lorem_ipsum_dolor_sit_amet_consectetur_adipiscing_elit_proin),
                        modifier = Modifier.padding(top = 8.dp, end = 100.dp),
                        color = Color(0XFF9D9D9D),
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular))
                    )


                    Spacer(modifier = Modifier.height(25.dp))
                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF33BD8C),
                            //buttonColor= buttonColor.green,
                            //contentColor = textColor
                        ),

                        ) {

                        Text(
                            text = stringResource(R.string.refer_now),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_medium))
                        )

                    }
                }
                Image(
                    painter = painterResource(R.drawable.illustration),
                    contentDescription = "",
                    modifier = Modifier.align(Alignment.TopEnd)
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }

}


fun latLngToList(latLng: LatLng): List<Double> {
    return listOf(latLng.longitude, latLng.latitude)
}

@Composable
fun DefaultPreview(
    foodviewmodel: FoodPackageViewModel,
    model: M1ViewModel,
    context: Activity,
    value: String,
    Latl: LatLng
) {
    val latLngList: List<Double> = latLngToList(Latl)
    SharedPreference.get(context).homeAddressCoordinates = latLngList
    val scrollState = rememberScrollState()
    val bannerList by model.bannerResponse.observeAsState()


    Log.d("TAG", "DefaultPreview:Uer ${SharedPreference.get(context).userID}")
    var statusColor by remember { mutableStateOf(Color.Transparent) }
    val scrollOffset = with(LocalDensity.current) { 220.dp.toPx() }
    if (scrollState.value > scrollOffset) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            context.window.insetsController?.setSystemBarsAppearance(
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
            )
        } else {
            @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
    } else {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            context.window.insetsController?.setSystemBarsAppearance(
                0,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
            )
        } else {
            @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility = 0
        }
    }

    val isLoading = bannerList == null || bannerList?.data.isNullOrEmpty()
    var heigh by remember { mutableStateOf(0) }
    var opacity by remember { mutableStateOf(1f) }
    val loyaltyHistoryData = model.historyResponse.observeAsState()



    if (isLoading) {
        Column {
            repeat(7) {
                AnimatedShimmer()
            }
        }
    } else {
        Box(
            modifier = Modifier
                .zIndex(2f)
                .padding(bottom = 10.dp)
                .fillMaxWidth()
                .background(color = if (scrollState.value > scrollOffset || bannerList?.data.isNullOrEmpty()) Color.White else Color.Transparent)
        )
        {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(top = 50.dp, start = 16.dp, bottom = 8.dp)
                    .align(Alignment.TopStart)
            ) {
                Row(
                    modifier = Modifier
                        .clickable {
                            val intent = Intent(context, LocationSearchActivity::class.java)
                            context.startActivity(intent)
                        }
                        .align(Alignment.Top), verticalAlignment = Alignment.CenterVertically) {

                    val isWhiteColor = model.color.value == "#ffffff"
                    val isScrollLessThan870 = scrollState.value < 870

                    Image(
                        painter = painterResource(id = R.drawable.location_ic), // Use your drawable image here
                        contentDescription = "Location Icon",
                        modifier = Modifier.size(14.dp),
                        colorFilter = if (isWhiteColor) {
                            null
                        } else {
                            ColorFilter.tint(if (isScrollLessThan870) Color.White else Color.Black)
                        }
                    )

                    if (value != "null") {
                        Text(
                            text = if (value.length > 25) value.substring(0, 25) + "..." else value,
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            color = if (model.color.value == "#ffffff") {
                                Color.Black
                            } else {
                                if (scrollState.value < scrollOffset && (bannerList?.data?.size
                                        ?: 0) > 0
                                ) Color.White else Color.Black
                            },
                            fontSize = 12.sp,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    } else {
                        Text(
                            text = stringResource(R.string.enter_location),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            color = if (model.color.value == "#ffffff") {
                                Color.Black
                            } else {
                                if (scrollState.value < scrollOffset && (bannerList?.data?.size
                                        ?: 0) > 0
                                ) Color.White else Color.Black
                            },
                            fontSize = 12.sp,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Dropdown",
                        tint = if (model.color.value == "#ffffff") {
                            Color.Black
                        } else {
                            if (scrollState.value < 870) Color.White else Color.Black
                        }
                    )

                }

                Spacer(modifier = Modifier.weight(1f))
                val point = loyaltyHistoryData.value?.data?.balanceValue?.removeZero()
                    ?.let { if ((it) > "1") stringResource(R.string.points) else stringResource(R.string.points) }

                Box(
                    modifier = Modifier
                        .padding(end = 20.dp)
                        .background(Color(0XFFD7FFF0), shape = RoundedCornerShape(8.dp))
                        .clickable {
                            startActivity(context, LoyaltyRewardsScreen::class)
                        }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(8.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.reward_points),
                            contentDescription = "Reward Points",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "${loyaltyHistoryData.value?.data?.balanceValue?.removeZero()} $point",
                            color = Color(0xFF333333),
                            fontSize = 10.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                }
            }

        }
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.verticalScroll(scrollState)) {

                Box {
                    PreviewImageSliderWithDotsOverlay(model, value) {
                        statusColor = it
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                textViewSemiBold(
                    text = stringResource(R.string.lorem_ipsum_dolor_sit_amet_sam),
                    fontSize = 14,
                    color = R.color.black,
                    modifier1 = Modifier.padding(start = 20.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                FeatureItems(context, value, Latl, model, foodviewmodel)
                Spacer(modifier = Modifier.height(30.dp))
                Spacer(modifier = Modifier.height(40.dp))
            }

        }
    }
}

data class PastList(var image: Int, var name: String)



