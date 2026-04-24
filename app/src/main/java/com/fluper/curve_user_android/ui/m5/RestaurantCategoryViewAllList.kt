package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel

@Composable
fun RestaurantCategoryViewAllList(context:Activity,viewModel: FoodPackageViewModel,navHostController: NavHostController){

Surface(modifier = Modifier
    .fillMaxSize()
    .background(color = colorResource(id = R.color.white))) {
        TopSectionRas(viewModel, navHostController,context)
    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun TopSectionRas(viewModel: FoodPackageViewModel, navHostController: NavHostController,context:Activity) {
    val scroll = rememberScrollState()
    var showLotti by remember { mutableStateOf(true) }

    val categoryViseData  by viewModel.restaurantPackageCategoryResponse.observeAsState()

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        viewModel.restaurantPackageCategoryApi((context as OrderFoodActivity).restIDCategories,BottomNavigationActivity.lat.toString(),
            BottomNavigationActivity.lng.toString(),"",SharedPreference.get(context).accessToken)
    }

    Box(modifier = Modifier
        .fillMaxWidth()
        .height(50.dp)
        .background(colorResource(id = R.color.white))
        .padding(top = 40.dp),
        contentAlignment = Alignment.CenterStart) {
        val context = LocalContext.current
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFFFFF)),

            horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(8.dp)
                    .background(Color.White)
                ,
                verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.back_btn),
                    contentDescription = "",
                    modifier = Modifier.clickable(interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true) {
                        navHostController.popBackStack()
                    })
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.restaurant),
                    color = colorResource(id = R.color.text_black),
                    fontSize = 14.sp,
                    maxLines = 1,
                    textAlign = TextAlign.Start,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                Spacer(modifier = Modifier.weight(1f))

                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(top = 12.dp, end = 12.dp),
                    contentAlignment = Alignment.TopEnd
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.notification_1),
                        contentDescription = "",
                        modifier = Modifier
                            .clickable {
                            })
                }
            }
            Divider(color = colorResource(id = R.color.grayish),
                thickness = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 6.dp, shape = RectangleShape, clip = false
                    ))

            Column(modifier = Modifier.fillMaxSize()) {
                SearchSectionRas(viewModel, context){it->
                    if (it.length>0){
                        showLotti=false
                    }
                    else{
                        showLotti=true
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                if(!categoryViseData?.data?.restaurants.isNullOrEmpty()){
                    LazyColumn(modifier = Modifier
                        .fillMaxWidth()
                        .padding())
                    {
                        items(categoryViseData?.data?.restaurants?.size?:0) { index ->
                            val categoryData = categoryViseData?.data?.restaurants?.get(index)
                            Column(modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp, start = 16.dp, end = 16.dp)
                                .clickable {
                                    (context as OrderFoodActivity).restaurantPackageId =
                                        categoryData?._id.toString()
                                    navHostController.navigate("package_details")
                                }) {

                                Column(modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 5.dp)) {
                                    Box(modifier = Modifier
                                        .fillMaxWidth()
                                        .height(145.dp)) {

                                        AsyncImage(model = if(categoryData?.addressDetails?.resLogo.isNullOrEmpty()) R.drawable.image_restaurant else categoryData?.addressDetails?.resLogo,
                                            contentDescription = "",
                                            contentScale = ContentScale.FillBounds,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(
                                                    RoundedCornerShape(
                                                        topStart = 12.dp, topEnd = 12.dp
                                                    )
                                                )
                                                .background(color = Color(0xFFD5D0D0))
                                                .height(135.dp))

                                        Row(horizontalArrangement = Arrangement.Center,
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .padding(20.dp)
                                                .background(
                                                    Color.White, shape = RoundedCornerShape(12.dp)
                                                )
                                                .padding(7.dp)
                                                .align(Alignment.BottomEnd)) {
                                            Image(
                                                painter = painterResource(id = R.drawable.delivery_charge),
                                                contentDescription = "")

                                            Spacer(modifier = Modifier.width(5.dp))
                                            Text(
                                                text = "KD ${categoryData?.deliveryAmount?:0}",
                                                fontSize = 10.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                color = Color(0xFF333333))
                                        }

                                        var icon by remember { mutableStateOf(categoryData?.isWishlist) }
                                        if (categoryData?.isWishlist == true){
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
                                            Text(text = stringResource(R.string.buy_1_get_1_off),
                                                modifier = Modifier.padding(8.dp),
                                                fontSize = 8.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                color = Color(0XFFFFFFFF))
                                        }

                                        if (SharedPreference.get(context).isLogin) {
                                            Image(painter = painterResource(if (icon == true) R.drawable.faavourite_active else R.drawable.faavourite_inactive),
                                                contentDescription = "",
                                                modifier = Modifier
                                                    .align(Alignment.TopEnd)
                                                    .padding(10.dp)
                                                    .background(
                                                        shape = CircleShape,
                                                        color = Color(0xFFF5F5F5)
                                                    )
                                                    .padding(5.dp)
                                                    .clickable {
                                                        CustomLoader.showLoader(context as Activity)
                                                        viewModel.addRemoveWishListApi(
                                                            categoryData?._id.toString(),
                                                            SharedPreference.get(context).accessToken
                                                        )
                                                    })
                                        }
                                    }

                                    Column(modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp)) {
                                        Row(modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween) {
                                            Text(
                                                text = categoryData?.resName?:"",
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

                                                VerticalDivider(
                                                    thickness = 0.5.dp,
                                                    color = Color(0xFF707070),
                                                    modifier = Modifier
                                                        .height(12.dp)
                                                        .padding(horizontal = 8.dp))
                                                Text(
                                                    text = "${String.format("%.2f", categoryData?.distanceInKm?.toDouble())}  kms",
                                                    color = Color(0xFF333333),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                    fontSize = 12.sp)
                                            }
                                        }

                                        val resCategoryNames = categoryData?.resCategory?.map { it.cuisineName }?.joinToString("  |  ")

                                        Text(
                                            modifier = Modifier.padding(top = 4.dp),
                                            text = if (resCategoryNames.toString() != "null") "$resCategoryNames" else "",
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                            color = Color(0xFF8F8F8F))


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
                }else{
                    Box(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center) {
                            if (showLotti) {
                                LottieAnimationView(
                                    assetName = "loading_animation.json")
                                Spacer(modifier = Modifier.height(16.dp))

                                Text(
                                    text = stringResource(R.string.loading_data),
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    fontSize = 14.sp,
                                    color = colorResource(id = R.color.gray_9D9D9D),
                                    textAlign = TextAlign.Center)
                            }
                            else{
                                Text(
                                    text = stringResource(R.string.no_restaurant_found),
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    fontSize = 14.sp, modifier = Modifier.fillMaxSize(),
                                    color = colorResource(id = R.color.gray_9D9D9D),
                                    textAlign = TextAlign.Center)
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
fun SearchSectionRas(viewModel: FoodPackageViewModel, context: Context, searchData:(String)->Unit) {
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
                    if(it.length>0){
                        showSearch=true
                    }else{
                        showSearch=false
                    }
                    search = it
                    searchData(search)
                    viewModel.restaurantPackageCategoryApi((context as OrderFoodActivity).restIDCategories,BottomNavigationActivity.lat.toString(),
                        BottomNavigationActivity.lng.toString(),search,SharedPreference.get(context).accessToken)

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
                    focusedIndicatorColor = Color.Transparent),
                shape = RoundedCornerShape(8.dp),
                placeholder = {
                    Text(text = stringResource(R.string.search_restaurant_food),
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0xFFAEAEAE))
                },

                trailingIcon = {
                    if(showSearch) {
                        Image(painter = painterResource(id = R.drawable.cross), contentDescription = "cross",
                            modifier = Modifier
                                .size(12.dp)
                                .clickable {
                                    showSearch = false
                                    search = ""
                                },
                            colorFilter = ColorFilter.tint(color = Color(0xFF33BD8C)))
                    }
                },
                leadingIcon = {
                    Image(painter = painterResource(id = R.drawable.search), contentDescription = "Search Icon") })
            Box(modifier = Modifier
                .size(60.dp)
                .background(colorResource(id = R.color.gray_f8), shape = RoundedCornerShape(8.dp))
                .clickable {},
                contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(id = R.drawable.filter),
                    contentDescription = "Filter Icon")
            }
        }
    }
}
