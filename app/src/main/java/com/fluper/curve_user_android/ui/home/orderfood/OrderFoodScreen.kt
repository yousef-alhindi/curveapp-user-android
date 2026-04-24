package com.fluper.curve_user_android.ui.home.orderfood

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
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
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.CuisineLayoutBinding
import com.fluper.curve_user_android.databinding.DeliveryLayoutBinding
import com.fluper.curve_user_android.databinding.PriceLayoutBinding
import com.fluper.curve_user_android.databinding.RatingLayoutBinding
import com.fluper.curve_user_android.request.RequestDeliveryType
import com.fluper.curve_user_android.response.DashboardBannerResp1
import com.fluper.curve_user_android.response.ResponseRestaurantByNear
import com.fluper.curve_user_android.response.ResponseRestaurantByType
import com.fluper.curve_user_android.ui.registration.ui.login.startActivity
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import kotlinx.coroutines.launch

@SuppressLint("UnrememberedMutableInteractionSource")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerDemo3(getBanner: DashboardBannerResp1?) {
    val itemSpacing = 16.dp
    val pagerState = rememberPagerState(pageCount = {
        getBanner?.data?.size ?: 0
    })
    val scope = rememberCoroutineScope()
    Box(modifier = Modifier.fillMaxWidth())
    {
        HorizontalPager(
            modifier = Modifier,
            state = pagerState,
            flingBehavior = PagerDefaults.flingBehavior(
                state = pagerState,
                pagerSnapDistance = PagerSnapDistance.atMost(0)),
            contentPadding = PaddingValues(horizontal = 35.dp),
            pageSpacing = itemSpacing
        )
        { page ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 0.dp))
            {
                AsyncImage(
                    model = getBanner?.data?.get(page)?.image,
                    placeholder = painterResource(id = R.drawable.food),
                    contentDescription = "Image $page",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(
                            interactionSource = MutableInteractionSource(),
                            indication = null,
                            enabled = true,
                        )
                        {
                            scope.launch {
                                pagerState.animateScrollToPage(page)
                            }
                        })
                Column(
                    modifier = Modifier
                        .padding(start = 20.dp)
                        .align(Alignment.TopStart))
                {
                    Spacer(modifier = Modifier.height(30.dp))
                    Text(
                        text = "${stringResource(R.string.get_off)} ${getBanner?.data?.get(page)?.percentage}% OFF",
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
                        modifier = Modifier
                            .background(color = Color.White, shape = CircleShape),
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
//        Row(
//            modifier = Modifier
//                .align(Alignment.BottomCenter)
//                .padding(bottom = 16.dp),
//            horizontalArrangement = Arrangement.Center
//        ) {
//            DotsIndicator(
//                totalDots = getBanner?.data?.size ?: 0,
//                selectedIndex = pagerState.currentPage
//            )
//        }
    }
}

@Composable
fun verticalSpacer(value: Int) {
    Spacer(modifier = Modifier.height(value.dp)) }

@Composable
fun horizontalSpacer(value: Int) {
    Spacer(modifier = Modifier.width(value.dp))
}

@Composable
fun textViewBold(text: String, fontSize: Int, color: Int) {
    androidx.compose.material3.Text(
        text = text,
        fontSize = fontSize.sp,
        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
        color = colorResource(R.color.black)
    )
}

@Composable
fun textViewSemiBold(
    text: String, fontSize: Int, color: Int, modifier1: Modifier = Modifier,
    textAlign1: TextAlign? = null
) {
    androidx.compose.material3.Text(
        text = text,
        fontSize = fontSize.sp,
        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
        color = colorResource(color),
        modifier = modifier1,
        textAlign = textAlign1
    )
}

@Composable
fun textViewMedium(
    text: String,
    fontSize: Int,
    color: Int,
    modifier1: Modifier = Modifier,
    textAlign1: TextAlign? = null
) {
    androidx.compose.material3.Text(
        text = text,
        fontSize = fontSize.sp,
        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
        color = colorResource(color),
        modifier = modifier1,
        textAlign = textAlign1
    )
}

@Composable
fun textViewRegular(text: String, fontSize: Int, color: Int, modifier1: Modifier) {
    androidx.compose.material3.Text(
        text = text,
        fontSize = fontSize.sp,
        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
        color = colorResource(color),
        modifier = modifier1
    )
}

@Composable
fun imageView(image: Int, modifier1: Modifier = Modifier) {
    Image(
        painter = painterResource(id = image),
        contentDescription = null,
        modifier = modifier1
    )
}


@Composable
fun imageViewTint(image: Int, tint: Int) {
    Image(
        modifier = Modifier.size(12.dp),
        painter = painterResource(id = image),
        contentDescription = null,
        colorFilter = ColorFilter.tint(colorResource(id = tint))
    )
}
/*
*/

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OrderFoodScreen(context1: Context, model: M1ViewModel) {
    var scroll = rememberScrollState()
    val nearByLisy by model.responseRestaurantByNear.observeAsState()
    val getResByType by model.responseRestaurantByType.observeAsState()
    val getBanner by model.responseDashboardBannerResp1.observeAsState()

    LaunchedEffect(key1 = Unit) {

        model.httpFilterBanners(SharedPreference.get(context1).accessToken, "Food")
    }

    Column(
        modifier = Modifier
            .verticalScroll(scroll)
            .padding(vertical = 16.dp),
        content = function(nearByLisy, getBanner, model, getResByType)
    )
}

/*************starts from here*************/
@Composable
private fun function(
    nearByLisy: ResponseRestaurantByNear?,
    getBanner: DashboardBannerResp1?,
    model: M1ViewModel,
    getResByType: ResponseRestaurantByType?
): @Composable() (ColumnScope.() -> Unit) =
    {
        var search by remember { mutableStateOf("") }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 10.dp),
                value = search,
                onValueChange = { search = it },
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    color = Color.Black
                ),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0XFFF8F8F8),
                    focusedContainerColor = Color(0XFFF8F8F8),
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent
                ), shape = RoundedCornerShape(8.dp),
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_restaurant_food),
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0XFFAEAEAE)
                    )
                },
                leadingIcon = {
                    Image(
                        painter = painterResource(id = R.drawable.search),
                        contentDescription = ""
                    )
                })

        }
        Spacer(modifier = Modifier.height(16.dp))
        val context = LocalContext.current
        FilterRow(context)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp)
        )
        {
            Text(
                text = stringResource(R.string.top_rated_near_you),
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                color = Color(0XFF333333)
            )
            Image(
                painter = painterResource(id = R.drawable.next_1),
                contentDescription = "",
                modifier = Modifier
                    .align(
                        Alignment.CenterEnd
                    )
                    .clickable {
                        context.startActivity(Intent(context, RastaurantScreen::class.java))
                    }
            )
        }
        if (!nearByLisy?.data.isNullOrEmpty()) {
            LazyRow(modifier = Modifier.fillMaxWidth())
            {
                items(nearByLisy?.data?.size ?: 0)
                {
                    Column(
                        modifier = Modifier
                            .width(320.dp)
                            .padding(16.dp),
                    ) {
                        Column(modifier = Modifier.padding(bottom = 5.dp))
                        {
                            Box(modifier = Modifier.height(145.dp))
                            {
                                AsyncImage(
                                    model = if (!nearByLisy?.data?.get(it)?.addressDetails?.resLogo.isNullOrEmpty()) nearByLisy?.data?.get(
                                        it
                                    )?.addressDetails?.resLogo else R.drawable.image_place_holder,
                                    placeholder = painterResource(
                                        id = R.drawable.image_place_holder
                                    ),
                                    contentDescription = "",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .height(135.dp)
                                )

                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .padding(20.dp)
                                        .background(
                                            Color.White,
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .padding(7.dp)
                                        .align(Alignment.BottomEnd)

                                )
                                {
                                    Image(
                                        painter = painterResource(id = R.drawable.delivery_charge),
                                        contentDescription = ""
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = "KD 20",
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0XFF333333)
                                    )
                                }


                                Image(
                                    painter = painterResource(id = R.drawable.faavourite_active),
                                    contentDescription = "",
                                    modifier =
                                    Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(10.dp)
                                        .background(
                                            shape = CircleShape,
                                            color = Color.White.copy(alpha = 0.2f)
                                        )
                                        .padding(5.dp)
                                )


                            }
                            Spacer(modifier = Modifier.height(5.dp))
                            Column(modifier = Modifier.padding(horizontal = 12.dp))
                            {
                                Text(
                                    text = nearByLisy?.data?.get(it)?.resName.toString(),
                                    color = Color(0XFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    fontSize = 14.sp
                                )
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
                                        fontSize = 12.sp, modifier = Modifier.padding(start = 5.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0XFF1D815D)
                                    )
                                    VerticalDivider(
                                        thickness = 0.5.dp,
                                        color = Color(0XFF707070),
                                        modifier = Modifier
                                            .height(12.dp)
                                            .padding(horizontal = 8.dp)
                                    )
                                    Text(
                                        text = "3 kms",
                                        color = Color(0XFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        fontSize = 12.sp
                                    )
                                }
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                    modifier = Modifier.padding(top = 5.dp)
                                ) {
                                    Text(
                                        text = stringResource(R.string.north_indian_fast_food_deserts),
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(
                                            Font(R.font.montserrat_regular)
                                        ),
                                        color = Color(0XFF8F8F8F)
                                    )
                                    VerticalDivider(thickness = 1.dp, color = Color(0XFF8F8F8F))

                                }
                            }
                        }
                    }
                }

            }

        } else {
            Box(
                modifier = Modifier
                    .height(100.dp)
                    .fillMaxWidth()
                    .background(color = Color(0XFFDAF4EB)), contentAlignment = Alignment.Center
            )
            {
                Text(
                    text = stringResource(R.string.no_restaurant_found),
                    color = Color.Gray,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    fontSize = 15.sp,

                    textAlign = TextAlign.Center
                )
            }
        }

        lineView()
        Spacer(modifier = Modifier.height(16.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
        )
        {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 10.dp)

            ) {
                Text(
                    text = stringResource(R.string.in_the_spot_light_featured),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    color = Color(0XFF333333)
                )
                Image(
                    painter = painterResource(id = R.drawable.next_1),
                    contentDescription = "",
                    modifier = Modifier.align(
                        Alignment.CenterEnd
                    )
                )
            }

            if (!nearByLisy?.data.isNullOrEmpty()) {
                LazyRow(modifier = Modifier.fillMaxWidth())
                {
                    items(nearByLisy?.data?.size ?: 0)
                    {
                        Column(modifier = Modifier
                            .width(320.dp)
                            .padding(16.dp), ) {
                            Column(modifier = Modifier.padding(bottom = 5.dp))
                            {
                                Box(modifier = Modifier.height(145.dp))
                                {
                                    AsyncImage(
                                        model = if (!nearByLisy?.data?.get(it)?.addressDetails?.resLogo.isNullOrEmpty()) nearByLisy?.data?.get(
                                            it)?.addressDetails?.resLogo else R.drawable.image_place_holder,
                                        placeholder = painterResource(
                                            id = R.drawable.image_place_holder),
                                        contentDescription = "",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .height(135.dp))

                                    Row(
                                        horizontalArrangement = Arrangement.Center,
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .padding(20.dp)
                                            .background(
                                                Color.White,
                                                shape = RoundedCornerShape(12.dp)
                                            )
                                            .padding(7.dp)
                                            .align(Alignment.BottomEnd)

                                    )
                                    {
                                        Image(
                                            painter = painterResource(id = R.drawable.delivery_charge),
                                            contentDescription = ""
                                        )
                                        Spacer(modifier = Modifier.width(5.dp))
                                        Text(
                                            text = "KD 20",
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            color = Color(0XFF333333)
                                        )
                                    }


                                    Image(
                                        painter = painterResource(id = R.drawable.faavourite_active),
                                        contentDescription = "",
                                        modifier =
                                        Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(10.dp)
                                            .background(
                                                shape = CircleShape,
                                                color = Color.White.copy(alpha = 0.2f)
                                            )
                                            .padding(5.dp)
                                    )


                                }
                                Spacer(modifier = Modifier.height(5.dp))
                                Column(modifier = Modifier.padding(horizontal = 12.dp))
                                {
                                    Text(
                                        text = nearByLisy?.data?.get(it)?.resName.toString(),
                                        color = Color(0XFF000000),
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                        fontSize = 14.sp
                                    )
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
                                            color = Color(0XFF1D815D)
                                        )
                                        VerticalDivider(
                                            thickness = 0.5.dp,
                                            color = Color(0XFF707070),
                                            modifier = Modifier
                                                .height(12.dp)
                                                .padding(horizontal = 8.dp)
                                        )
                                        Text(
                                            text = "3 kms",
                                            color = Color(0XFF333333),
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            fontSize = 12.sp
                                        )
                                    }
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                                        modifier = Modifier.padding(top = 5.dp)
                                    ) {
                                        Text(
                                            text = stringResource(R.string.north_indian_fast_food_deserts),
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_regular)
                                            ),
                                            color = Color(0XFF8F8F8F)
                                        )
                                        VerticalDivider(thickness = 1.dp, color = Color(0XFF8F8F8F))

                                    }
                                }
                            }
                        }
                    }

                }

            } else {
                Box(
                    modifier = Modifier
                        .height(100.dp)
                        .fillMaxWidth()
                        .background(color = Color(0XFFDAF4EB)), contentAlignment = Alignment.Center
                )
                {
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

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(color = Color(0XFFEEEEEE))
        )
        Spacer(modifier = Modifier.height(16.dp))
        PagerDemo3(getBanner)
        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )
        {
            Text(
                text = stringResource(R.string.quick_picks_for_you),
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                color = Color(0XFF333333)
            )
            Image(
                painter = painterResource(id = R.drawable.next_1),
                contentDescription = "",
                modifier = Modifier.align(
                    Alignment.CenterEnd
                )
            )

        }

        var selected by remember { mutableStateOf(0) }
        Spacer(modifier = Modifier.height(10.dp))
        Box(modifier = Modifier.padding(horizontal = 16.dp))
        {
            Row(modifier = Modifier.background(color = Color(0XFFDAF4EC), shape = CircleShape)) {
                Box(
                    modifier = Modifier
                        .width(97.dp)
                        .background(
                            color = if (selected == 0) Color(0XFF33BD8C) else Color(0XFFDAF4EB),
                            shape = CircleShape
                        )
                        .clickable {
                            selected = 0
                            /* model.httpGetResByType(
                                SharedPreference.get(context).accessToken,
                                null,la.toString(),lng.toString(),"1"
                            )*/

                        }, contentAlignment = Alignment.Center
                )
                {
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
                            /* model.httpGetResByType(
                                SharedPreference.get(context).accessToken,
                                RequestDeliveryType(2)
                            )*/

                        }, contentAlignment = Alignment.Center
                ) {


                    Text(
                        text = stringResource(R.string.takeaway),
                        textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 10.dp),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp,
                        color = if (selected == 1) Color.White else Color(0XFF333333)
                    )


                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))

        if (!nearByLisy?.data.isNullOrEmpty()) {
            LazyRow(modifier = Modifier.fillMaxWidth())
            {
                items(nearByLisy?.data?.size ?: 0)
                {
                    Column(
                        modifier = Modifier
                            .width(320.dp)
                            .padding(16.dp),
                    ) {
                        Column(modifier = Modifier.padding(bottom = 5.dp))
                        {
                            Box(modifier = Modifier.height(145.dp))
                            {
                                AsyncImage(
                                    model = if (!nearByLisy?.data?.get(it)?.addressDetails?.resLogo.isNullOrEmpty()) nearByLisy?.data?.get(
                                        it
                                    )?.addressDetails?.resLogo else R.drawable.image_place_holder,
                                    placeholder = painterResource(
                                        id = R.drawable.image_place_holder
                                    ),
                                    contentDescription = "",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .height(135.dp)
                                )

                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .padding(20.dp)
                                        .background(
                                            Color.White,
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .padding(7.dp)
                                        .align(Alignment.BottomEnd)

                                )
                                {
                                    Image(
                                        painter = painterResource(id = R.drawable.delivery_charge),
                                        contentDescription = ""
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = "KD 20",
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0XFF333333)
                                    )
                                }


                                Image(
                                    painter = painterResource(id = R.drawable.faavourite_active),
                                    contentDescription = "",
                                    modifier =
                                    Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(10.dp)
                                        .background(
                                            shape = CircleShape,
                                            color = Color.White.copy(alpha = 0.2f)
                                        )
                                        .padding(5.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(5.dp))
                            Column(modifier = Modifier.padding(horizontal = 12.dp))
                            {
                                Text(
                                    text = nearByLisy?.data?.get(it)?.resName.toString(),
                                    color = Color(0XFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    fontSize = 14.sp
                                )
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
                                        fontSize = 12.sp, modifier = Modifier.padding(start = 5.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0XFF1D815D)
                                    )
                                    VerticalDivider(
                                        thickness = 0.5.dp,
                                        color = Color(0XFF707070),
                                        modifier = Modifier
                                            .height(12.dp)
                                            .padding(horizontal = 8.dp)
                                    )
                                    Text(
                                        text = "3 kms",
                                        color = Color(0XFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        fontSize = 12.sp
                                    )
                                }
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                    modifier = Modifier.padding(top = 5.dp)
                                ) {
                                    Text(
                                        text = stringResource(R.string.north_indian_fast_food_deserts),
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(
                                            Font(R.font.montserrat_regular)
                                        ),
                                        color = Color(0XFF8F8F8F)
                                    )
                                    VerticalDivider(thickness = 1.dp, color = Color(0XFF8F8F8F))

                                }
                            }
                        }
                    }
                }
            }

        } else {
            Box(
                modifier = Modifier
                    .height(100.dp)
                    .fillMaxWidth()
                    .background(color = Color(0XFFDAF4EB)), contentAlignment = Alignment.Center
            )
            {
                Text(
                    text = stringResource(R.string.no_restaurant_found),
                    color = Color.Gray,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    fontSize = 15.sp,

                    textAlign = TextAlign.Center
                )
            }
        }


        lineView()

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.all_restaurants),
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 16.dp),
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            color = Color(0XFF333333)
        )

        if (!nearByLisy?.data.isNullOrEmpty()) {
            LazyColumn(
                modifier = Modifier
                    .height(500.dp)
                    .fillMaxWidth()
                    .padding(16.dp)
                    .background(color = Color.White),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            )
            {


                items(nearByLisy?.data?.size ?: 0)
                {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(),
                        elevation = 0.dp,
                        shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp),
                        backgroundColor = Color.White
                    ) {
                        Column(modifier = Modifier.padding(bottom = 12.dp)) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .height(145.dp)
                            ) {
                                AsyncImage(
                                    model = if (!nearByLisy?.data?.get(it)?.addressDetails?.resLogo.isNullOrEmpty()) nearByLisy?.data?.get(
                                        it
                                    )?.addressDetails?.resLogo else R.drawable.image_place_holder,
                                    placeholder = painterResource(
                                        id = R.drawable.image_place_holder
                                    ), contentDescription = "",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                                        .height(135.dp)
                                )
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .padding(end = 10.dp)
                                ) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .background(
                                                Color.White,
                                                shape = RoundedCornerShape(12.dp)
                                            )
                                            .padding(7.dp)
                                    ) {
                                        Image(
                                            painter = painterResource(id = R.drawable.delivery_charge),
                                            contentDescription = ""
                                        )
                                        Text(
                                            text = "KD 20",
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            color = Color(0XFF333333)
                                        )
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(5.dp)
                                        .background(
                                            shape = CircleShape,
                                            color = Color.White.copy(alpha = 0.4f)
                                        )
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.faavourite_active),
                                        contentDescription = "",
                                        modifier = Modifier.padding(8.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                                Text(
                                    text = nearByLisy?.data?.get(it)?.resName.toString(),
                                    color = Color(0XFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    fontSize = 14.sp
                                )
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
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0XFF1D815D)
                                    )
                                    VerticalDivider(
                                        thickness = 0.5.dp,
                                        color = Color(0XFF707070),
                                        modifier = Modifier
                                            .padding(horizontal = 8.dp)
                                            .height(12.dp)
                                    )
                                    Text(
                                        text = "3 kms",
                                        color = Color(0XFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        fontSize = 12.sp
                                    )
                                }
                                Spacer(modifier = Modifier.height(5.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                    Text(
                                        text = stringResource(R.string.north_indian_fast_food_deserts),
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color(0XFF8F8F8F)
                                    )
                                    VerticalDivider(thickness = 1.dp, color = Color(0XFF8F8F8F))
                                }
                                Spacer(modifier = Modifier.height(16.dp))
                                lineView()
                            }
                        }
                    }
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .height(100.dp)
                    .fillMaxWidth()
                    .background(color = Color(0XFFDAF4EB)), contentAlignment = Alignment.Center
            )
            {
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

@Composable
private fun lineView() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.5.dp)
            .background(color = Color(0XFFEEEEEE))
    )
}

/***************filter section***********************/
fun priceSheet(context: Context) {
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

fun ratingSheet(context: Context) {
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

fun cuisineSheet(context: Context) {
    val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
    val binding = CuisineLayoutBinding.inflate(LayoutInflater.from(context))
    dialog.setContentView(binding.root)
    dialog.show()
}

fun deliverySheet(context: Context) {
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

/***********************category box with title********************/
@Composable
private fun CategoryTitle(title: String, nearByLisy: ResponseRestaurantByNear?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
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

    if (!nearByLisy?.data.isNullOrEmpty()) {
        LazyRow(modifier = Modifier.fillMaxWidth()) {
            items(nearByLisy?.data?.size!!) { index ->
                RestaurantItem(restaurant = nearByLisy.data.get(index))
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

@Composable
fun FilterRow(context1: Context) {
    val filters = listOf("${stringResource(R.string.rating)}",
        "${stringResource(R.string.price)}", "${stringResource(R.string.cuisine)}", "${stringResource(R.string.delivery)}")

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(filters.size) { index ->
            val filter = filters[index]
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .background(Color(0xFFF8F8F8), shape = RoundedCornerShape(14.dp))
                    .padding(horizontal = 15.dp, vertical = 10.dp)
                    .clickable {
                        when (filter) {
                            "Rating" -> ratingSheet(context1)
                            "Price" -> priceSheet(context1)
                            "Cuisine" -> cuisineSheet(context1)
                        }
                    })
            {
                textViewBold(text = filter, fontSize = 12, color = R.color.black)
                horizontalSpacer(value = 5)
                imageViewTint(image = R.drawable.dropdown, tint = R.color.black)
            }
        }
    }
}

/**********single list item***************/
@Composable
fun RestaurantItem(restaurant: ResponseRestaurantByNear.Data) {
    Column(
        modifier = Modifier
            .width(320.dp)
            .padding(16.dp)) {
        Column(modifier = Modifier.padding(bottom = 5.dp)) {
            Box(modifier = Modifier.height(145.dp)) {
                AsyncImage(
                    model = if (!restaurant.addressDetails.resLogo.isNullOrEmpty()) {
                        restaurant.addressDetails.resLogo
                    } else {

                    },
                    placeholder = painterResource(id = R.drawable.grey_border),
                    contentDescription = "",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .height(135.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(20.dp)
                        .background(
                            Color.White,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(7.dp)
                        .align(Alignment.BottomEnd)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.delivery_charge),
                        contentDescription = ""
                    )

                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = "KD 20",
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
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.2f)
                        )
                        .padding(5.dp)
                )
            }

            Spacer(modifier = Modifier.height(5.dp))

            Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                Text(
                    text = restaurant.resName ?: "",
                    color = Color(0xFF000000),
                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                    fontSize = 14.sp
                )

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
                        text = "3 kms",
                        color = Color(0xFF333333),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        fontSize = 12.sp
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.padding(top = 5.dp)
                ) {
                    Text(
                        text = stringResource(R.string.north_indian_fast_food_deserts),
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0xFF8F8F8F)
                    )

                    VerticalDivider(thickness = 1.dp, color = Color(0xFF8F8F8F))
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 5.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.rating_star),
                        contentDescription = ""
                    )

                    Text(
                        text = stringResource(R.string.top_rated),
                        fontSize = 10.sp,
                        modifier = Modifier.padding(start = 5.dp),
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        color = Color(0xFF1D815D)
                    )
                }
            }
        }
    }
}

/**************banner section****************/
@SuppressLint("UnrememberedMutableInteractionSource")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerBannerDisplay(getBanner: DashboardBannerResp1?) {
    val itemSpacing = 16.dp
    val pagerState = rememberPagerState(pageCount = {
        getBanner?.data?.size ?: 0
    })
    val scope = rememberCoroutineScope()
    Box(modifier = Modifier.fillMaxWidth())
    {
        HorizontalPager(
            modifier = Modifier,
            state = pagerState,
            flingBehavior = PagerDefaults.flingBehavior(
                state = pagerState,
                pagerSnapDistance = PagerSnapDistance.atMost(0)
            ),
            contentPadding = PaddingValues(horizontal = 35.dp),
            pageSpacing = itemSpacing)
        { page ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 0.dp))
            {
                AsyncImage(
                    model = getBanner?.data?.get(page)?.image,
                    placeholder = painterResource(id = R.drawable.food),
                    contentDescription = "Image $page",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(
                            interactionSource = MutableInteractionSource(),
                            indication = null,
                            enabled = true,
                        )
                        {
                            scope.launch {
                                pagerState.animateScrollToPage(page)
                            }
                        })

                Column(
                    modifier = Modifier
                        .padding(start = 20.dp)
                        .align(Alignment.TopStart)) {
                    Spacer(modifier = Modifier.height(30.dp))
                    Text(
                        text = "GET ${getBanner?.data?.get(page)?.percentage}% OFF",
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
                        modifier = Modifier
                            .background(color = Color.White, shape = CircleShape),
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

@Composable
fun QuickPicks(model: M1ViewModel,context: Context,nearByLisy: ResponseRestaurantByNear?){
    Box(modifier = Modifier.padding(horizontal = 16.dp))
    {
        var selected by remember { mutableStateOf(0) }
        Row(modifier = Modifier.background(color = Color(0XFFDAF4EC), shape = CircleShape)) {
            Box(
                modifier = Modifier
                    .width(97.dp)
                    .background(
                        color = if (selected == 0) Color(0XFF33BD8C) else Color(0XFFDAF4EB),
                        shape = CircleShape
                    )
                    .clickable {
                        selected = 0
                        /*  model.httpGetResByType(
                            SharedPreference.get(context).accessToken,
                            RequestDeliveryType(1)
                        )*/

                    }, contentAlignment = Alignment.Center)
            {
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
                        /* model.httpGetResByType(
                            SharedPreference.get(context).accessToken,
                            RequestDeliveryType(2)
                        )*/

                    }, contentAlignment = Alignment.Center) {
                Text(
                    text = "Takeaway",
                    textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 10.dp),
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                    fontSize = 12.sp,
                    color = if (selected == 1) Color.White else Color(0XFF333333))
            }
        }
    }
    Spacer(modifier = Modifier.height(10.dp))
    if (!nearByLisy?.data.isNullOrEmpty()) {
        LazyRow(modifier = Modifier.fillMaxWidth()) {
            items(nearByLisy?.data?.size!!) { index ->
                RestaurantItem(restaurant = nearByLisy.data.get(index))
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

