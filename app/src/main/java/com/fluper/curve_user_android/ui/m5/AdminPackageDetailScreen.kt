package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun AdminPackageDetailScreen(context: Activity,
                             navHostController: NavHostController,
                             viewModel: FoodPackageViewModel) {
    val scope = rememberCoroutineScope()
    val scroll = rememberScrollState()
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    val adminPackageMenuResponse by viewModel.adminPackMenuResponse.observeAsState()
    LaunchedEffect(Unit) {
        if (NetworkUtil.isConnectionAvailable(context)) {
            CustomLoader.showLoader(context)
            viewModel.adminPackMenu(viewModel.adminRestaurantPackageId.value,viewModel.adminPackageId?.value?:"",SharedPreference.get(context).accessToken)
        }
    }


    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White).padding(top = 40.dp)) {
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

            Text(text = "Detail",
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

        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxWidth()) {
                AsyncImage(model = if(viewModel.adminImage.value.toString().isNullOrEmpty()) R.drawable.image_restaurant else viewModel.adminImage.value,
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .height(179.dp)
                        .fillMaxWidth()
                        .background(color = Color(0xFFD5D0D0)))


                var icon by remember { mutableStateOf(viewModel.adminWishlist.value) }
                if (viewModel.adminWishlist.value == true){
                    icon=true
                } else{
                    icon=false
                }

                Image(painter = painterResource(if (icon == true) R.drawable.faavourite_active else R.drawable.faavourite_inactive),
                    contentDescription = "",
                    modifier = Modifier.align(Alignment.TopEnd)
                        .padding(18.dp)
                        .background(shape = CircleShape, color = Color(0xFFF5F5F5))
                        .padding(5.dp)
                        .clickable {
                            CustomLoader.showLoader(context as Activity)
                            viewModel.addRemoveWishListApi(viewModel.adminRestaurantPackageId.value,
                                SharedPreference.get(context).accessToken)
                            if (icon == true) {
                                icon = false
                            } else {
                                icon = true
                            }
                            viewModel.adminWishlist.value= icon
                        })
            }
            Spacer(modifier = Modifier.height(13.dp))
            Row(modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)) {


                Text(text = "${viewModel?.adminName?.value.toString()?:""}",
                    color = Color(0xFF000000),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Start,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    Icons.Default.Star,
                    tint = Color(0xFF1D815D),
                    contentDescription = null,
                    modifier = Modifier.size(14.dp))

                Text(
                    text = "4.3",
                    color = Color(0xFF1D815D),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Start,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))


                Text(
                    text = "|",
                    color = Color(0xFFDAC6C6),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Start,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                Text(
                    text = "10k+ Ratings",
                    color = Color(0xFF333333),
                    fontSize = 10.sp,
                    textAlign = TextAlign.Start,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))
            }

            Spacer(modifier = Modifier.width(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true) {},
                horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.location_search_pin),
                    contentDescription = null,
                    modifier = Modifier.size(10.dp))
                Text(
                    text = "${viewModel.adminLocation.value.toString()?:""}",
                    color = Color(0xFF333333),
                    fontSize = 10.sp,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.weight(1f),
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                Text(text = "  |  ",
                    color = Color(0xFF333333),
                    fontSize = 10.sp,
                    textAlign = TextAlign.Start,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                Text(
                    text = "${viewModel.adminDistance.value} kms",
                    color = Color(0xFF333333),
                    fontSize = 10.sp,
                    textAlign = TextAlign.Start,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
            }
            val items = listOf(
                Pair("Breakfast Items", listOf(
                    ChildItem("Chicken soup", "Lorem ipsum dolghh sit amet, adip.. More"),
                    ChildItem("Egg and Toast", "A delicious jgghjghghhhhhbr toast.. More")
                )),
                Pair("Lunch Items", listOf(
                    ChildItem("Grilled Chicken", "A healthy grilled chicken meal.. More"),
                    ChildItem("Caesar Salad", "A fresh Caesar salad with dressing.. More")
                )),
                Pair("Dinner Items", listOf(
                    ChildItem("Grilled Chicken", "A healthy grilled chicken meal.. More"),
                    ChildItem("Caesar Salad", "A fresh Caesar salad with dressing.. More")
                )),
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 400.dp)
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding()
                ) {
                    items(adminPackageMenuResponse?.data?.restaurants?.categories?.size ?: 0) { index ->

                        val packageData = adminPackageMenuResponse?.data?.restaurants?.categories?.get(index)
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(35.dp)
                                    .background(color = Color(0xFFF6F6F6))
                            ) {
                                Text(
                                    text = packageData?.category ?: "",
                                    color = Color(0xFF000000),
                                    fontSize = 16.sp,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                    modifier = Modifier.padding(start = 16.dp, top = 8.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                                packageData?.totalItems?.forEach { item ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp, horizontal = 16.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(
                                            verticalArrangement = Arrangement.spacedBy(8.dp),
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text(
                                                text = item.itemName ?: "",
                                                color = Color(0xFF000000),
                                                fontSize = 12.sp,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                modifier = Modifier.padding(start = 16.dp)
                                            )

                                            val moreStartIndex = item.description.indexOf("More")
                                            val moreLength = "More".length

                                            Text(
                                                text = buildAnnotatedString {
                                                    append(item.description)
                                                    if (moreStartIndex != -1) {
                                                        addStyle(
                                                            style = SpanStyle(color = Color(0xFF333333)),
                                                            start = moreStartIndex,
                                                            end = moreStartIndex + moreLength
                                                        )
                                                    }
                                                    addStyle(
                                                        style = SpanStyle(color = Color(0xFF9D9D9D)),
                                                        start = 0,
                                                        end = moreStartIndex.takeIf { it != -1 } ?: item.description.length
                                                    )
                                                },
                                                fontSize = 10.sp,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                                modifier = Modifier.padding(start = 16.dp),
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis)
                                        }

                                        AsyncImage(
                                            model = if (item.image.isNullOrEmpty()) R.drawable.image_restaurant else item.image,
                                            contentDescription = null,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .width(60.dp)
                                                .height(62.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(color = Color(0xFFD5D0D0))
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(3.dp))
                                    Divider(
                                        thickness = 1.dp,
                                        modifier = Modifier.fillMaxWidth(),
                                        color = Color(0xFFF6F6F6)
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                }
                            }

                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}