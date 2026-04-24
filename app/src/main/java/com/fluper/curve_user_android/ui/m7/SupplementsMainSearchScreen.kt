package com.fluper.curve_user_android.ui.m7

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
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.TextField
import androidx.compose.material3.Surface
import androidx.compose.material3.TextFieldDefaults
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
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

@Composable
fun SupplementsMainSearchScreen(viewModel: SupplementsViewModel,context: Activity,navController: NavHostController) {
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

        val data by viewModel.supplementPageResponse.observeAsState()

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
                        data?.data=null
                        if(it.length>0){
                            showSearch=true
                        }else{
                            showSearch=false
                        }
                        search = it

                        SearchApi(viewModel, context, search)
                      //  val data by viewModel.supplementPageResponse.observeAsState()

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
                            text = stringResource(R.string.search_supplement),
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
                                        viewModel.getSupplementSellerRestaurant(
                                            (context as OrderFoodActivity).catId,
                                            BottomNavigationActivity.lat.toString(),
                                            BottomNavigationActivity.lng.toString(),
                                            search = search
                                        )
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

            if(search.equals("")){
                  NoSearch()
                }else {
                    if (data?.data?.size == null) {
                       NoSearch()
                    } else {
                        repeat(data?.data?.size?:0) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Log.e(
                                    "sizeee",
                                    data?.data?.get(it)?.supplementSellers?.size.toString())

                                    if ((data?.data?.get(it)?.supplementSellers?.size ?: 0) > 0) {
                                        LazyColumn(
                                            modifier = Modifier
                                                .padding(horizontal = 12.dp)
                                                .fillMaxSize()) {
                                            try {
                                                items(
                                                    data?.data?.get(it)?.supplementSellers?.size
                                                        ?: 0) { index ->
                                                    Row(modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(8.dp)
                                                        .clickable {
                                                            (context as OrderFoodActivity).selectedIdSupplement =
                                                                data?.data?.get(it)?.supplementSellers?.get(
                                                                    index
                                                                )?._id.toString()
                                                            (context as OrderFoodActivity).distanceSupplement =
                                                                data?.data?.get(it)?.supplementSellers?.get(
                                                                    index
                                                                )?.distanceInKm.toString()
                                                                    ?: "0"
                                                            navController.navigate("supplements_detail_screen")
                                                        }) {

                                                        if (!data?.data?.get(it)?.supplementSellers?.get(
                                                                index)?.addressDetails?.supLogo.isNullOrEmpty()) {
                                                            AsyncImage(
                                                                model = data?.data?.get(it)?.supplementSellers?.get(
                                                                    index)?.addressDetails?.supLogo.toString(),
                                                                contentDescription = null,
                                                                contentScale = ContentScale.FillBounds,
                                                                modifier = Modifier
                                                                    .size(60.dp)
                                                                    .clip(CircleShape)
                                                                    .background(Color.LightGray))
                                                        } else {
                                                            AsyncImage(
                                                                model = R.drawable.supplement,
                                                                contentDescription = null,
                                                                contentScale = ContentScale.FillBounds,
                                                                modifier = Modifier
                                                                    .size(60.dp)
                                                                    .clip(CircleShape)
                                                                    .background(Color.LightGray))
                                                        }

                                                        Spacer(modifier = Modifier.width(16.dp))
                                                        Column(modifier = Modifier.weight(1f)) {
                                                            Text(
                                                                text = "",
                                                                fontWeight = FontWeight.Bold,
                                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                                fontSize = 14.sp)
                                                            Text(
                                                                text = "${
                                                                    data?.data?.get(it)?.supplementSellers?.get(
                                                                        index)?.name
                                                                }",
                                                                fontSize = 16.sp,
                                                                fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                                                color = Color.Black)
                                                        }
                                                    }
                                                }
                                            } catch (e: Exception) {
                                            }
                                        }
                                    }else {
                                        Text(
                                            text = stringResource(R.string.no_supplements_products),
                                            fontSize = 16.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                            color = Color.Gray,
                                            modifier = Modifier
                                                .align(Alignment.Center)
                                                .padding(16.dp))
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
            text = stringResource(R.string.no_supplements_products),
            fontSize = 16.sp,
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            color = Color.Gray
        )
    }
}

fun SearchApi(viewModel: SupplementsViewModel, context: Context, filter: String,) {
    if (NetworkUtil.isConnectionAvailable(context)) {
        viewModel.getSupplementSellerRestaurant(SharedPreference.get(context).accessToken,
            BottomNavigationActivity.lat.toString(),
            BottomNavigationActivity.lng.toString(),
            filter)
    }
}
