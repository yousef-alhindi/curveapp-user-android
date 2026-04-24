package com.fluper.curve_user_android.ui.m10

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.TabRowDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.AnimatedShimmer
import com.fluper.curve_user_android.ui.home.LocationSearchActivity
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

@Composable
fun GroceryDetailAddTOCartScreen(context: Activity, navController: NavHostController, foodpackageViewmodel: FoodPackageViewModel, gymViewModel: GymViewModel,model: M1ViewModel) {
    val scrollState = rememberScrollState()
    val selectedItemId = remember { mutableStateOf<String?>(null) }
    var statusColor by remember { mutableStateOf(Color.Transparent) }
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    val scrollOffset = with(LocalDensity.current) { 220.dp.toPx() }
    if (scrollState.value > scrollOffset) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            context.window.insetsController?.setSystemBarsAppearance(
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
        } else {
            @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
    } else {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            context.window.insetsController?.setSystemBarsAppearance(
                0,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
        } else {
            @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility = 0
        }
    }

    val isLoading = false
    if (isLoading) {
        Column {
            repeat(7) {
                AnimatedShimmer()
            }
        }
    }else{
        Box(modifier = Modifier
            .zIndex(2f)
            .padding(bottom = 10.dp)
            .fillMaxWidth()
            .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent))
        {
            Row(verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(top = 50.dp, start = 16.dp, bottom = 8.dp)
                    .align(Alignment.TopStart)) {
                Row(
                    modifier = Modifier
                        .clickable {
                            val intent = Intent(context, LocationSearchActivity::class.java)
                            context.startActivity(intent)
                        }
                        .align(Alignment.Top), verticalAlignment = Alignment.CenterVertically) {

                    val isWhiteColor = model.color.value == "#ffffff"
                    val isScrollLessThan870 = scrollState.value < 870

                    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                    Image(
                        painter = painterResource(id = R.drawable.back),
                        contentDescription = "Back Icon",
                        modifier = Modifier
                            .size(14.dp)
                            .graphicsLayer {
                                scaleX = if (isRtl) -1f else 1f
                            }
                            .clickable {
                                backDispatcher?.onBackPressed()
                            },
                        colorFilter = if (isWhiteColor) {
                            null
                        } else {
                            ColorFilter.tint(
                                if (isScrollLessThan870) Color.White else Color.Black
                            )
                        }
                    )


                    Text(text = stringResource(id = R.string.detail),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = if (model.color.value == "#ffffff") {
                            Color.Black
                        } else {
                            if (scrollState.value < scrollOffset && (5 ?: 0) > 0) Color.White else Color.Black
                        },
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 150.dp))
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Scrollable content inside a Column with weight(1f) to take available space
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Box {
                        PreviewImageSliderWithDotsOverlayBanner(model, context) {
                            statusColor = it
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))

                    Box(
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .clip(shape = RoundedCornerShape(16.dp))
                            .background(
                                color = Color(0xFFECECEC),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.sourced_locally),
                            textAlign = TextAlign.Center,
                            color = Color.Black,
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular))
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Lady Finger", color = Color.Black,
                        modifier = Modifier.padding(start = 16.dp),
                        fontSize = 16.sp, fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                    )

                    Text(
                        text = stringResource(R.string.lorem_ipsum_dolor_sit_amet_consetetur_sadipscing_elitr_sed_diam_nonumy_eirmod_tempor_invidunt_ut_labore_et_dolore_magna_aliquyam_erat_sed_diam_voluptua),
                        color = Color(0xFF9D9D9D),
                        modifier = Modifier.padding(start = 16.dp, top = 8.dp),
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular))
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .background(
                                color = Color(0xFFEEEEEE),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .padding(8.dp),
                    )
                    {

                        Text(
                            text = stringResource(R.string.country_of_origin),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 10.dp, top = 8.dp),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Kuwait",
                            color = Color(0xFF333333),
                            fontSize = 12.sp,
                            modifier = Modifier.padding(start = 10.dp, top = 8.dp),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                        )
                    }

                    Text(
                        text = stringResource(R.string.quantity), color = Color.Black,
                        modifier = Modifier.padding(start = 16.dp, top = 10.dp),
                        fontSize = 16.sp, fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                    )

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                    ) {
                        items(2) { index ->
//                        val stockItem = selectedProduct?.stock?.get(index)
//                        val isChecked = selectedItemId.value == stockItem?._id

                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                                    .background(
                                        color = Color(0XFFE1E1E1).copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                if (2 ?: 0 > 0) {
                                    AsyncImage(
                                        model = R.drawable.grocery,
                                        contentDescription = "",
                                        modifier = Modifier
                                            .size(35.dp)
                                            .clip(RoundedCornerShape(6.dp)),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    AsyncImage(
                                        model = R.drawable.supplement,
                                        contentDescription = "",
                                        modifier = Modifier
                                            .size(35.dp)
                                            .clip(RoundedCornerShape(6.dp)),
                                        contentScale = ContentScale.Crop
                                    )
                                }

                                Column(modifier = Modifier.padding(start = 12.dp)) {
                                    Box(modifier = Modifier.fillMaxWidth()) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Column(
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = "Lady",
                                                    color = Color(0XFF051117),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                    fontSize = 12.sp
                                                )
                                                Row(verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                                    Text(text = stringResource(R.string.kg_,"20".toString()),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                        color = Color(0XFF616161))

                                                    Text(text = "|",
                                                        color = Color(0xFFDAC6C6),
                                                        fontSize = 12.sp,
                                                        textAlign = TextAlign.Start,
                                                        style = TextStyle(
                                                            fontFamily = FontFamily(
                                                                Font(R.font.montserrat_medium)
                                                            )))

                                                    Text(
                                                        text = stringResource(R.string.kd_,"200".toString()),
                                                        style = TextStyle(
                                                            color = Color(0XFF616161),
                                                            fontSize = 12.sp,
                                                            fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                                        ),
                                                        modifier = Modifier
                                                    )

                                                    Box(contentAlignment = Alignment.Center) {
                                                        Text(
                                                            text = stringResource(R.string.kd_,"400".toString()),
                                                            style = TextStyle(
                                                                color = Color(0xFF999999),
                                                                fontSize = 8.sp,
                                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                                            ),
                                                            modifier = Modifier
                                                        )
                                                        Canvas(modifier = Modifier.matchParentSize()) {
                                                            val textWidth = size.width
                                                            val textHeight = size.height
                                                            drawLine(
                                                                color = Color(0xFF999999),
                                                                start = Offset(0f, textHeight / 2),
                                                                end = Offset(
                                                                    textWidth,
                                                                    textHeight / 2
                                                                ),
                                                                strokeWidth = 1.dp.toPx()
                                                            )
                                                        }
                                                    }

                                                }
                                            }
                                        }

                                        Box(modifier = Modifier.align(Alignment.CenterEnd)) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.Center,
                                                modifier = Modifier
                                                    .border(
                                                        width = 0.5.dp,
                                                        color = Color(0xFFF5F5F5),
                                                        shape = RoundedCornerShape(8.dp)
                                                    )
                                                    .height(28.dp)
                                            ) {

                                                androidx.compose.material3.Checkbox(
                                                    checked = true,//isChecked,
                                                    onCheckedChange = { isCheckedNew ->
                                                        /* if (isCheckedNew) {
                                                        selectedItemId.value = stockItem?._id
                                                    } else {
                                                        selectedItemId.value = null
                                                    }*/
                                                    },
                                                    colors = CheckboxDefaults.colors(
                                                        checkedColor = Color(0xFF33BD8C),
                                                        uncheckedColor = Color(
                                                            0XFF9B9E9F
                                                        ),
                                                        checkmarkColor = Color.White
                                                    )
                                                )
                                            }

                                        }
                                    }
                                }
                            }
                        }
                    }

                }
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TabRowDefaults.Divider(
                        color = Color(0xFFF6F6F6),
                        thickness = 3.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(elevation = 6.dp, shape = RectangleShape, clip = false))

                    if(1==0  || false==true) {
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFFFFFF))
                            .padding(start = 4.dp, top = 16.dp, bottom = 16.dp, end = 4.dp)
                            .align(Alignment.CenterHorizontally)) {
                            Button(
                                onClick = {
                                    /*if(selectedIndex.value>-1) {
                                        supplementsViewModel.showAddItem.value=false
                                        val modelData = SupplementAddToCartRequest(supplementsViewModel.deliveryOption, suppProductDetailData?.data?._id ?: "", 1, suppProductDetailData?.data?.stock?.get(selectedIndex.value)?._id ?: "", 1,"","supplement")
                                        supplementsViewModel.supplementAddToCart(
                                            SharedPreference.get(context).accessToken, modelData)
                                    }else{
                                        showToastC(context,"Please select stock quantity")
                                    }*/
                                },
                                colors = ButtonDefaults.buttonColors(colorResource(id = R.color.green)),
                                shape = CircleShape,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .padding(horizontal = 16.dp)) {

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = stringResource(R.string.add_item),
                                        color = Color.White,
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    )
                                }
                            }
                        }
                    }else {
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFFFFFF))
                            .padding(start = 4.dp, top = 16.dp, bottom = 16.dp, end = 4.dp)
                            .align(Alignment.CenterHorizontally))
                        {
                            Button(
                                onClick = {
                                    /* (context as OrderFoodActivity).supplementCartId =selectedCartResponse?.data?._id.toString()
                                     (context as OrderFoodActivity).selectedIdSupplement= selectedId.toString()
                                     navController.navigate("supplements_cart_screen")*/
                                },
                                colors = ButtonDefaults.buttonColors(colorResource(id = R.color.green)),
                                shape = CircleShape,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .padding(horizontal = 16.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text= stringResource(id = R.string.items_kd,"3".toString(),"1000".toString()),
                                        color = Color.White,
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        modifier = Modifier.padding(start = 12.dp))

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(end = 12.dp)) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.view_cart),
                                            contentDescription = "Cart Icon",
                                            tint = Color.White,
                                            modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        // Text "View Cart"
                                        Text(
                                            text = stringResource(id = R.string.view_cart),
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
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
