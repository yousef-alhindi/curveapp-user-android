package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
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
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.AdminPackageAddToCartRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.dottedLine
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel

@SuppressLint("SuspiciousIndentation")
@Composable
fun AdminPackageOfferRestaurantScreen(context: Activity,
                                 navHostController: NavHostController,
                                 viewModel: FoodPackageViewModel) {

    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val adminPackageListData by viewModel.adminPackagesListResponse.observeAsState()
    Log.d("TAG", "AdminPackage Selected:${viewModel.adminFilterIndex.value}")

    LaunchedEffect(Unit) {
        if (NetworkUtil.isConnectionAvailable(context)) {
            CustomLoader.showLoader(context as Activity)
            viewModel.adminPackagesListApi(BottomNavigationActivity.lng.toString(), BottomNavigationActivity.lat.toString(), "", viewModel.adminFilterIndex.value.toString(), viewModel.adminPackageOfferId.value.toString(),
                SharedPreference.get(context).accessToken)
        }
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)
        .padding(top = 40.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween) {
            Box(modifier = Modifier
                .clickable {
                    backDispatcher?.onBackPressed()
                }
                .padding()) {
                Image(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back Button",
                    modifier = Modifier.size(18.dp))
            }

            Text(
                text = stringResource(R.string.admin_packages),
                color = Color(0xFF333333),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

            Text(
                text = "",
                color = Color(0xFF333333),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

        }

        Divider(modifier = Modifier
            .fillMaxWidth()
            .height(1.dp), color = Color.White)


        Column(modifier = Modifier
            .padding(8.dp)
            .fillMaxSize()) {

            LazyColumn(modifier = Modifier
                .fillMaxWidth()
                .padding(end = 0.dp)) {
                items(adminPackageListData?.data?.size ?: 0) { index ->
                    val adminPackageList = adminPackageListData?.data?.get(index)
                    Column(modifier = Modifier
                        .padding(
                            start = 16.dp,
                            top = 10.dp,
                            end = 16.dp,
                            bottom = 16.dp
                        )
                        .background(Color.White, RoundedCornerShape(12.dp))
                        .clickable {
                            viewModel.adminPackageId.value = adminPackageList?._id.toString()
                            viewModel.adminPackageUpto.value = adminPackageList?.upTo.toString()
                            navHostController.navigate("admin_package_restuarnt_screen")
                        }) {
                        Box(modifier = Modifier.height(155.dp)) {
                            var durationName = ""
                            if (adminPackageList?.duration?.equals(CommonUtils.DURATION.WEEKLY.type) == true) {
                                durationName = "Weekly"
                            } else {
                                durationName = "Monthly"
                            }
                            AsyncImage(
                                model = if (!adminPackageList?.image.isNullOrEmpty()) adminPackageList?.image else R.drawable.image_restaurant,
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
                                    .height(135.dp))

                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .background(
                                        color = Color.White,
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .padding(12.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.cart),
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp))
                                    Text(
                                        text = "${adminPackageList?.totalRestaurants?.toString() ?: "0"}",
                                        fontSize = 12.sp,
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))

                                    Text(
                                        text = "  |  ",
                                        fontSize = 12.sp,
                                        color = Color(0xFFE1E1E1),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))

                                    Image(
                                        painter = painterResource(id = R.drawable.cart),
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp))

                                    Text(
                                        text = durationName,
                                        fontSize = 12.sp,
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))

                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Column(modifier = Modifier.padding(vertical = 6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(
                                    text = adminPackageList?.name ?: "",
                                    color = Color(0xFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    fontSize = 14.sp)

                                androidx.compose.material3.Text(
                                    text = "KD ${adminPackageList?.price}",
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    color = Color(0xFF333333))
                            }
                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = adminPackageList?.description ?: "",
                                color = Color(0xFF9D9D9D),
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                            Spacer(modifier = Modifier.height(6.dp))

                            dottedLine()
                            Spacer(modifier = Modifier.height(6.dp))

                            Row {
                                Text(text = "T & C",
                                    color = Color(0xFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    fontSize = 11.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(text = adminPackageList?.termAndCondition ?: "",
                                    color = Color(0xFF9D9D9D),
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    fontSize = 12.sp)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Divider(thickness = 1.dp, color = Color(0xFFE1E1E1), modifier = Modifier.fillMaxWidth())
                            Spacer(modifier = Modifier.height(6.dp))

                        }
                    }
                }
            }
        }
    }
}
