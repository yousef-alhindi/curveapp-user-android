package com.fluper.curve_user_android.ui.m10

import android.app.Activity
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.AnimatedShimmerDetail
import com.fluper.curve_user_android.ui.m3.DotsIndicator
import com.fluper.curve_user_android.ui.m7.selectedProduct
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import kotlinx.coroutines.launch

@Composable
fun GroceryDetailScreen(context:Activity,navHostController: NavHostController,foodPackageViewModel: FoodPackageViewModel,gymViewModel: GymViewModel){
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }
    var showSearch by remember { mutableStateOf(false) }
    var selectedDeliveryOpion by remember { mutableStateOf(1) }

    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val scope = rememberCoroutineScope()
    var showBottomSheetLocation by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    val scrollOffset = with(LocalDensity.current) { 190.dp.toPx() }
    if (scrollState.value > scrollOffset) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            (context as Activity).window.insetsController?.setSystemBarsAppearance(
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
        } else {
            @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
    }

    var isSelected by remember { mutableStateOf(/*supplementDetailData?.data?.isWishlist ?:*/ false) }
    /*if (supplementDetailData?.data?.isWishlist == true) {
        isSelected = true
    } else {
        isSelected = false
    }
*/
    val icon = if (isSelected) {
        painterResource(id = R.drawable.faavourite_active)
    } else {
        painterResource(id = R.drawable.faavourite_inactive)
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {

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
                    contentColor = colorResource(id = R.color.green)
                )
            }) {

            val isLoading = false//supplementDetailData?.data == null
            if (isLoading) {
                Column {
                    repeat(5) {
                        AnimatedShimmerDetail()
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .zIndex(2f)
                        .padding(bottom = 10.dp, top = 0.dp)
                        .fillMaxWidth()
                        .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent)
                )
                {
                    if (!showSearch) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Box(modifier = Modifier
                                .padding(top = 25.dp)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {

                                    /*   supplementsViewModel.supplementBundleFilter.value = ""
                                    supplementsViewModel.supplementProductFilter.value = ""
                                    backDispatcher?.onBackPressed()*/
                                }
                                .clip(CircleShape)
                                .background(Color(0xFF333333).copy(alpha = 0.3f))
                                .padding(8.dp)) {

                                Image(
                                    painter = painterResource(id = R.drawable.back),
                                    contentDescription = "Back Button",
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clickable {
                                            backDispatcher?.onBackPressed()
                                        }
                                )
                            }

                            Text(
                                text = "",
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                modifier = Modifier.padding(start = 10.dp),
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                            )

                            Row {
                                Box(modifier = Modifier
                                    .padding(top = 25.dp)
                                    .clickable {
                                        //  backDispatcher?.onBackPressed()
                                    }
                                    .padding(10.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF333333).copy(alpha = 0.3f))
                                    .padding(8.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.share),
                                        contentDescription = "ExitApp",
                                        modifier = Modifier.size(16.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Box(modifier = Modifier
                                    .padding(top = 25.dp)
                                    .clickable { backDispatcher?.onBackPressed() }
                                    .padding(top = 10.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF333333).copy(alpha = 0.3f))
                                    .padding(8.dp)) {

                                    Image(painter = painterResource(id = R.drawable.search_green),
                                        contentDescription = "Search",
                                        modifier = Modifier
                                            .size(16.dp)
                                            .clickable {
                                                showSearch = true
                                            })
                                }
                            }
                        }
                    } else {
                        var search by remember { mutableStateOf("") }
                        Box(
                            modifier = Modifier
                                .zIndex(2f)
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 10.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 35.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TextField(modifier = Modifier.fillMaxWidth(),
                                    value = search,
                                    onValueChange = {
                                        search = it
                                        /*upplementsViewModel.getSupplementProduct(
                                            SharedPreference.get(
                                                context
                                            ).accessToken, selectedId, "", search
                                        )*/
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
                                            text = stringResource(R.string.search_type,"Store/Supplements ...".toString()),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                            color = Color(0xFFAEAEAE)
                                        )
                                    },
                                    leadingIcon = {
                                        Image(
                                            painter = painterResource(id = R.drawable.search),
                                            contentDescription = ""
                                        )
                                    },
                                    trailingIcon = {
                                        Image(
                                            painter = painterResource(id = R.drawable.cross),
                                            contentDescription = "cross",
                                            modifier = Modifier
                                                .size(16.dp)
                                                .clickable {
                                                    showSearch = false
                                                    /*supplementsViewModel.getSupplementProduct(
                                                        SharedPreference.get(context).accessToken,
                                                        selectedId,
                                                        "",
                                                        ""
                                                    )*/
                                                },
                                            colorFilter = ColorFilter.tint(color = Color(0xFF33BD8C))
                                        )
                                    })
                            }
                        }
                    }

                }


                Column(modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White)) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Column(modifier = Modifier.verticalScroll(scrollState))
                        {
                            Box(
                                modifier = Modifier
                                    .zIndex(2f)
                                    .padding(bottom = 10.dp)
                                    .fillMaxWidth()
                                    .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent)
                            ) {

                                AsyncImage(
                                    model = R.drawable.grocery,
                                    contentDescription = null,
                                    contentScale = ContentScale.FillBounds,
                                    modifier = Modifier
                                        .height(250.dp)
                                        .fillMaxWidth()
                                        .background(color = Color(0xFFD5D0D0))
                                )

                                if (SharedPreference.get(context).isLogin) {
                                    Image(painter = icon,
                                        contentDescription = "",
                                        modifier = Modifier
                                            .padding(top = 0.dp, end = 16.dp)
                                            .align(Alignment.BottomEnd)
                                            .padding(18.dp)
                                            .background(
                                                shape = CircleShape, color = Color(0xFFF5F5F5)
                                            )
                                            .padding(5.dp)
                                            .clickable {
                                                isSelected = !isSelected
                                                /*supplementDetailData?.data?.isWishlist = isSelected
                                                CustomLoader.showLoader(context as Activity)
                                                supplementsViewModel.addWishlistSupplment(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    SharedPreference.get(context).userID
                                                )*/
                                            })
                                }
                            }
                            Spacer(modifier = Modifier.height(13.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            )

                            {
                                Text(
                                    text = "jh",//supplementDetailData?.data?.name ?: "",
                                    color = Color(0xFF000000),
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                )

                                Spacer(modifier = Modifier.weight(1f))
                                Icon(
                                    Icons.Default.Star,
                                    tint = Color(0xFF1D815D),
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )

                                Text(
                                    text = "4.3",
                                    color = Color(0xFF1D815D),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                )


                                Text(
                                    text = "|",
                                    color = Color(0xFFDAC6C6),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                )

                                Text(
                                    text = stringResource(id = R.string.ratings, "10k+".toString()),
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 6.dp)
                                    .clickable(
                                        interactionSource = MutableInteractionSource(),
                                        indication = null,
                                        enabled = true
                                    ) {
                                        showBottomSheetLocation = true
                                    },
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.location_search_pin),
                                    contentDescription = null,
                                    modifier = Modifier.size(10.dp)
                                )

                                // if (distance.toString() != "") {
                                Text(
                                    text = "657.23",
                                    /*"${
                                        String.format(
                                            "%.2f",
                                            supplementDetailData?.data?.distanceInKm?.toDouble()
                                        )
                                    }  kms",*/
                                    color = Color(0xFF333333),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                )
                                // }
                                Icon(
                                    Icons.Default.KeyboardArrowRight,
                                    tint = Color(0xFF1D815D),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .width(12.dp)
                                        .height(16.dp)
                                )
                            }

                            Row(
                                modifier = Modifier
                                    .padding(horizontal = 18.dp)
                                    .border(
                                        width = 1.dp, color = Color(0XFF33BD8C), shape = CircleShape
                                    )
                                    .background(color = Color(0XFFE6FFF5), shape = CircleShape)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(83.dp)
                                        .padding(3.dp)
                                        .background(
                                            color = if (selectedDeliveryOpion == 1) Color(0XFF33BD8C) else Color(
                                                0XFFE6FFF5
                                            ), shape = CircleShape
                                        )
                                        .clickable {
                                            selectedDeliveryOpion = 1
                                        }, contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = stringResource(R.string.delivery),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(vertical = 6.dp),
                                        textAlign = TextAlign.Center,
                                        color = if (selectedDeliveryOpion == 1) Color.White else Color(
                                            0XFF33BD8C
                                        )
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .width(83.dp)
                                        .padding(3.dp)
                                        .background(
                                            color = if (selectedDeliveryOpion == 0) Color(0XFF33BD8C) else Color(
                                                0XFFE6FFF5
                                            ), shape = CircleShape
                                        )
                                        .clickable {
                                            selectedDeliveryOpion = 0
                                        }, contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = stringResource(R.string.takeaway),
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 6.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        fontSize = 13.sp,
                                        color = if (selectedDeliveryOpion == 0) Color.White else Color(
                                            0XFF33BD8C
                                        )
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier
                                    .padding(start = 18.dp, end = 18.dp)
                                    .fillMaxWidth()
                                    .height(62.dp)
                                    .background(
                                        color = Color.White, shape = RoundedCornerShape(12.dp)
                                    )
                                    .border(
                                        .5.dp, Color(0xFFECECEC), RoundedCornerShape(12.dp)
                                    ),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Pricing & Fees Section
                                Column(modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally) {

                                    Text(
                                        text = stringResource(R.string.kd_delivery_fee, 22),
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(R.string.pricing_fees),
                                        color = Color(0xFF9D9D9D),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        textAlign = TextAlign.Center
                                    )
                                }

                                VerticalDivider(
                                    modifier = Modifier
                                        .width(1.dp)
                                        .background(Color(0xFFECECEC))
                                )
                                // Delivery Time Section
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    val time ="jhs"
                                        //supplementDetailData?.data?.deliveryEstimatedTime ?: ""
                                    Text(
                                        text = "${time}",
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(R.string.delivery_time),
                                        color = Color(0xFF9D9D9D),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(color = Color(0xFFE6FFF5))
                                    .height(50.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Image(
                                    painterResource(id = R.drawable.detail_page_delivery_charge),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .padding(start = 22.dp, end = 5.dp)
                                        .height(30.dp)
                                        .width(30.dp)
                                        .padding(5.dp)
                                )

                                Text(
                                    text = stringResource(R.string.get_free_delivery_order_above_kd,10),//${supplementDetailData?.data?.freeDeliveryAmount}",
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    textAlign = TextAlign.Center
                                )
                            }

                            //add banner
                            Spacer(Modifier.height(12.dp))
                            val pagerState =
                                rememberPagerState(initialPage = 0, pageCount = {2
                                    /*offerData?.data?.size ?: 0*/
                                })
                            val contentPadding = 16.dp
                            val itemSpacing = 8.dp

                            val scope = rememberCoroutineScope()

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 0.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                androidx.compose.foundation.pager.HorizontalPager(
                                    state = pagerState,
                                    flingBehavior = PagerDefaults.flingBehavior(
                                        state = pagerState,
                                        pagerSnapDistance = PagerSnapDistance.atMost(0)
                                    ),
                                    contentPadding = PaddingValues(horizontal = contentPadding),
                                    pageSpacing = itemSpacing,

                                    ) { page ->

                                    var valueDisplay: String = ""
                                  /*  if (offerData?.data?.get(page)?.percentDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${offerData?.data?.get(page)?.percentDiscountValue}% OFF"
                                    } else if (offerData?.data?.get(page)?.flatDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${offerData?.data?.get(page)?.flatDiscountValue} FLAT OFF"
                                    } else {
                                        valueDisplay = "BUY 1 GET 1 OFF"
                                    }*/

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

                                        Row(verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 15.dp)) {
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .align(Alignment.Top)
                                            ) {
                                                Spacer(modifier = Modifier.height(12.dp))
                                                Text(
                                                    text = "jgh",//valueDisplay,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                                    fontSize = 16.sp,
                                                    color = Color(0xFF333333)
                                                )
                                                Spacer(modifier = Modifier.height(6.dp))
                                                var creteria = ""
                                                /*if (offerData?.data?.get(page)?.eligibityCriteria == 1) {
                                                    creteria = "First Order"
                                                } else {
                                                    creteria = "Every Order"
                                                }
*/
                                                Text(
                                                    text = "Eligible For ${creteria}",
                                                    fontSize = 11.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    color = Color(0xFF9D9D9D)
                                                )
                                            }

                                            Image(
                                                painter = painterResource(id = R.drawable.offer_badge),
                                                contentDescription = "Image on the right",
                                                modifier = Modifier
                                                    .size(55.dp)
                                                    .padding(top = 16.dp)
                                            )
                                        }
                                    }
                                }

                                // Custom Dots Indicator
                                DotsIndicator(
                                    totalDots = 2//offerData?.data?.size
                                        ?: 0, // Change this to match your number of pages
                                    selectedIndex = pagerState.currentPage
                                )
                            }

                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically) {

                                Text(text = "Supplements Products",
                                    color = Color(0xFF333333),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    textAlign = TextAlign.Center)

                            }

                            val categoryList = listOf(
                                "Fruits & Vegetables", "Atta, Rice, Oil & Dals", "Masala & Dry Fruits",
                                "Sweet Cravings", "Frozen Food & Ice Creams", "Packaged Food", "Dairy, Bread & Eggs",
                                "Meats, Fish & Eggs", "Bath, Body & Hair", "Tea, Coffee & More", "Breakfast & Sauces"
                            )

                            LazyVerticalGrid(
                                columns = GridCells.Fixed(4), // Default 4 items per row
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 2000.dp)
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(categoryList.size, span = { index ->
                                    if (index == 0) GridItemSpan(2)
                                    else GridItemSpan(1)
                                }) { index ->

                                    val isFirstItem = index == 0
                                    val boxWidth = if (isFirstItem) 250.dp else 181.dp

                                    Column(modifier = Modifier.fillMaxWidth()) {
                                        Box(modifier = Modifier
                                            .width(boxWidth)
                                            .height(80.dp)
                                            .background(
                                                color = Color(0xFFEEEEEE),
                                                shape = RoundedCornerShape(
                                                    10.dp
                                                )
                                            )
                                            .padding(4.dp)
                                            .clickable {
                                                navHostController.navigate("grocery_add_cart")
                                            }
                                            .padding(8.dp)
                                        ) {
                                            AsyncImage(
                                                    model = R.drawable.order_grocery,
                                                    contentDescription = null,
                                                    contentScale = ContentScale.FillBounds,
                                                    modifier = Modifier
                                                        .padding(top = 8.dp)
                                                        .fillMaxWidth()
                                                        .height(80.dp)
                                                        .clip(RoundedCornerShape(10.dp))
                                                )
                                            }

                                        Spacer(modifier = Modifier.height(4.dp))

                                        Text(
                                            text = categoryList[index],
                                            fontSize = 12.sp,
                                            color = Color.Black,
                                            modifier = Modifier.padding(start = 8.dp),
                                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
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
}