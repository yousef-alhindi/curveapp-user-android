package com.fluper.curve_user_android.ui.m3

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.UserProfileResponse
import com.fluper.curve_user_android.ui.home.orderfood.greenStatusBarApp
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel

class WishlistScreen : ComponentActivity() {
    private val viewModel: M1ViewModel by viewModels()
    private var response: UserProfileResponse? = null
    var mImageType = 1
    private var selectedTimeStamp = 0L

    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                 window.insetsController?.setSystemBarsAppearance(
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
            } else {
                @Suppress("DEPRECATION")
                window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            }

            // Optional: Change the status bar color
            window.statusBarColor = ContextCompat.getColor(this, R.color.hhhh)
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color.White)) {
                WishlistScreen1(this)
            }
        }
    }

    @Composable
    fun WishlistScreen1(context:Activity) {
        LaunchedEffect(key1 = Unit) {
            CustomLoader.showLoader(context as Activity)
            viewModel.getWishListApi(SharedPreference.get(context).accessToken)
        }
        val data by viewModel.getWishListResponse.observeAsState()
        val cartResponse by viewModel.addWishlistResponse.observeAsState()
        if (cartResponse?.success == true) {
            viewModel.getWishListApi(SharedPreference.get(context).accessToken)
            cartResponse?.success=false
        }


        Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color.White)
            ) {
                // Header
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color(0xFFF7F7F7))) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Image(
                            painter = painterResource(id = R.drawable.back),
                            contentDescription = "Back Button",
                            modifier = Modifier
                                .size(18.dp)
                                .clickable {
                                    onBackPressed()
                                })

                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.favorites),
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                            )
                        }
                    }
                }

                Divider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp)
                        .background(color = Color.White)
                )

            Spacer(modifier = Modifier.height(15.dp))
                    if (data?.data.isNullOrEmpty()) {
                       // item {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = stringResource(R.string.no_restaurant_found),
                                    color = Color.Gray,
                                    fontSize = 16.sp,
                                    textAlign = TextAlign.Center,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                )
                            }
                      //  }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 2000.dp)
                        ) {
                        data?.data?.let { list ->
                        items(list.size) { item ->
                            val itemData = list[item]
                            Column(
                                    modifier = Modifier
                                        .fillMaxWidth() // Adjust width to fill available space
                                        .padding(16.dp) // Add padding for separation between items
                                        .background(
                                            Color.White,
                                            RoundedCornerShape(12.dp)
                                        ) // Optional: Background and shape
                                        .clickable {

                                        }
                            ) {
                                    Box(modifier = Modifier.height(145.dp)) {
                                        AsyncImage(
                                            model = if (itemData.addressDetails?.resLogo.isNullOrEmpty()) R.drawable.bg_rectangle else itemData.addressDetails?.resLogo,
                                            contentDescription = "",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .clip(
                                                    RoundedCornerShape(
                                                        topStart = 12.dp,
                                                        topEnd = 12.dp
                                                    )
                                                )
                                                .background(color = Color(0xFFD5D0D0))
                                                .height(149.dp)
                                        )

                                        Row(
                                            horizontalArrangement = Arrangement.Center,
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .padding(10.dp)
                                                .background(
                                                    Color.Red.copy(alpha = 0.3f),
                                                    shape = RoundedCornerShape(25.dp)
                                                )
                                                .padding(
                                                    top = 7.dp,
                                                    start = 10.dp,
                                                    end = 10.dp,
                                                    bottom = 7.dp
                                                )
                                                .align(Alignment.TopStart)
                                        ) {
                                            Text(
                                                text = stringResource(R.string.exclusive),
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                color = Color.White
                                            )
                                        }

                                        val icon = if (itemData.isWishlist == true) {
                                            painterResource(id = R.drawable.faavourite_active)
                                        } else {
                                            painterResource(id = R.drawable.faavourite_inactive)
                                        }

                                        Image(painter = icon,
                                            contentDescription = "",
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(10.dp)
                                                .background(
                                                    shape = CircleShape,
                                                    color = Color.White.copy(alpha = 0.2f))
                                                .padding(5.dp)
                                                .clickable {
                                                    viewModel.addRemoveWishListApi(itemData._id.toString(),SharedPreference.get(context).accessToken)
                                                }
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(5.dp))

                                    Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                                        //  if (restaurant.resName.toString().isNotEmpty()){
                                        Text(
                                            text = "${itemData.resName}",
                                            color = Color(0xFF000000),
                                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                            fontSize = 14.sp
                                        )
                                        Spacer(modifier = Modifier.height(5.dp))
                                        // }

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(top = 5.dp)
                                        ) {
                                            Image(
                                                painter = painterResource(id = R.drawable.rating_star),
                                                contentDescription = "",
                                                modifier = Modifier.size(12.dp)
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
                                                    .padding(horizontal = 8.dp))

                                            Text(
                                                text = "3.9 kms",
                                                color = Color(0xFF333333),
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }

                                Divider(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(color = Color(0xFFF6F6F6))
                                        .padding(start = 16.dp, end = 16.dp)
                                )

                            }
                        }

                        }
                }
            }
        }
}