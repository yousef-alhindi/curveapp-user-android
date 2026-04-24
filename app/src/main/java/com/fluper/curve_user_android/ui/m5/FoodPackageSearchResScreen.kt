package com.fluper.curve_user_android.ui.m5

import android.app.Activity
import android.content.Context
import android.os.Build
import android.util.Log
import android.view.View
import androidx.compose.material3.Text
import androidx.compose.foundation.Image
import androidx.compose.material3.TextField
import android.view.WindowInsetsController
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

@Composable
fun SearchRestScreen(viewModel: FoodPackageViewModel,context: Activity,navController: NavHostController) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        context.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION")
        context.window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    context.window.statusBarColor = ContextCompat.getColor(context, R.color.white)

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)
        .padding(top = 40.dp)) {

        val data by viewModel.restaurantPackageListResponse.observeAsState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)) {

            var search by remember { mutableStateOf("") }
            var showSearch by remember { mutableStateOf(false) }
            val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                Image(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back Button",
                    modifier = Modifier
                        .padding(8.dp)
                        .size(18.dp)
                        .graphicsLayer {
                            scaleX = if (isRtl) -1f else 1f
                        }
                        .clickable {
                            backDispatcher?.onBackPressed()
                        }
                )


                Text(
                    text = "",
                    color = Color(0xFF333333),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                )
            }


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp),
                    value = search,
                    onValueChange = {
                        if(it.length>0){
                            showSearch=true
                        }else{
                            showSearch=false
                        }
                        search = it
                        SearchApi(viewModel, context, search)
                    },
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
                            fontSize = 10.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            color = Color(0XFFAEAEAE)
                        )
                    },
                    trailingIcon = {
                        if(showSearch) {
                            Image(
                                painter = painterResource(id = R.drawable.cross),
                                contentDescription = "cross",
                                modifier = Modifier
                                    .size(12.dp)
                                    .clickable {
                                        search = ""
                                        showSearch = false
                                    },
                                colorFilter = ColorFilter.tint(color = Color(0xFF33BD8C)))
                        }
                    },
                    leadingIcon = {
                        Image(
                            painter = painterResource(id = R.drawable.search),
                            contentDescription = "")
                    })
            }


            Log.d("TAG", "SearchRestScreen: OUtput $data")

                if(search.equals("")){
                  NoSearch()
                }else {
                    if (data?.data?.size == null) {
                       NoSearch()
                    } else {
                        repeat(data?.data?.size?:0) {it->
                            Box(modifier = Modifier.fillMaxSize()) {
                                if (data?.data?.get(it)?.restaurants?.isNotEmpty()==true) {
                                    LazyColumn(modifier = Modifier
                                        .padding(horizontal = 12.dp)
                                        .fillMaxSize()) {
                                        items(data?.data?.get(it)?.restaurants?.size?:0) { index ->
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(8.dp)
                                                    .clickable {
                                                        (context as OrderFoodActivity).restaurantPackageId =
                                                            data?.data!![it].restaurants?.get(index)?._id.toString()
                                                        navController.navigate("package_details")
                                                    }) {
                                                AsyncImage(
                                                    model =   data?.data!![it].restaurants?.get(index)?.addressDetails?.resLogo.toString(),
                                                    contentDescription = null,
                                                    contentScale = ContentScale.FillBounds,
                                                    modifier = Modifier
                                                        .size(60.dp)
                                                        .clip(CircleShape)
                                                        .background(Color.LightGray)
                                                )

                                                Spacer(modifier = Modifier.width(16.dp))
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        text = "",
                                                        fontWeight = FontWeight.Bold,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                        fontSize = 14.sp
                                                    )
                                                    Text(
                                                        text = "${data?.data!![it].restaurants?.get(index)?.resName}",
                                                        fontSize = 16.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                                        color = Color.Black
                                                    )
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    Text(
                                        text = stringResource(R.string.no_restaurant_package_found),
                                        fontSize = 16.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        color = Color.Gray,
                                        modifier = Modifier
                                            .align(Alignment.Center)
                                            .padding(16.dp)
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
fun NoSearch(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center) {
        Text(
            text = stringResource(R.string.no_restaurant_package_found),
            fontSize = 16.sp,
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            color = Color.Gray
        )
    }
}
fun SearchApi(viewModel: FoodPackageViewModel, context: Context, filter: String,) {
    if (NetworkUtil.isConnectionAvailable(context)) {
        viewModel.restaurantPackageListApi(BottomNavigationActivity.lng.toString(), BottomNavigationActivity.lat.toString(), filter,"","",SharedPreference.get(context).accessToken)
    }
}
