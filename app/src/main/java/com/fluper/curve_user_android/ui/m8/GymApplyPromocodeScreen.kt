package com.fluper.curve_user_android.ui.m8

import android.app.Activity
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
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
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.GymPromocodeRequest
import com.fluper.curve_user_android.response.AppliedPromocodeRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun GymApplyPromocodeScreen(viewModel: M1ViewModel, context: Activity, navHostController: NavHostController,
                                foodPackageViewModel: FoodPackageViewModel) {

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        context.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    context.window.statusBarColor = ContextCompat.getColor(context, R.color.hhhh)

    val packageId = if (context is OrderFoodActivity) (context as OrderFoodActivity).restaurantPackageId
    else if(context is BottomNavigationActivity) (context as BottomNavigationActivity).restaurantPackageId
    else (context as RastaurantBannerOfferScreenGym).restaurantPackageId

    val promocodeList by foodPackageViewModel.getGymPromocodeListResponse.observeAsState()
    LaunchedEffect(key1 = Unit) {
        foodPackageViewModel.gymPromocodeList(packageId,"",SharedPreference.get(context).accessToken)

    }

    val appliedPromod by foodPackageViewModel.gymAppliedResponse.observeAsState()
    if (appliedPromod?.success == true) {
        appliedPromod?.success = false
        foodPackageViewModel.deliveryAmountPackage.value = appliedPromod?.data?.discount.toString()
        navHostController.popBackStack()
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF6F6F6))
        .padding(top = 40.dp)) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        var promocode by remember { mutableStateOf("") }

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)) {

            Column(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .background(color = Color(0xFFF6F6F6)),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {

                    Image(painter = painterResource(id = R.drawable.back),
                        contentDescription = "Back Button",
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .size(18.dp)
                            .clickable {
                                backDispatcher?.onBackPressed()
                            })

                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp),
                        horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = stringResource(R.string.apply_promocode),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(end = 8.dp),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }

                Column(modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 10.dp)) {
                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            shape = RoundedCornerShape(40.dp),
                            color = Color(0xFFE1E1E1)
                        )) {

                        Row(modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically) {
                            TextField(
                                value = promocode,
                                onValueChange = {
                                    promocode = it
                                },
                                modifier = Modifier.weight(1f),
                                singleLine = true,
                                textStyle = TextStyle(
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    color = Color.Black),
                                shape = RoundedCornerShape(8.dp),
                                placeholder = {
                                    Text(
                                        text = stringResource(R.string.enter_promocode),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color(0xFF9D9D9D))
                                },
                                trailingIcon = {
                                    Text(text = stringResource(R.string.apply),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        color = Color(0xFF333333),
                                        modifier = Modifier
                                            .clickable {
                                                val matchingPromo = promocodeList?.data?.find {
                                                    it?.name?.equals(
                                                        promocode, ignoreCase = true
                                                    ) == true
                                                }
                                                if (matchingPromo != null) {
                                                    val promoId =
                                                        matchingPromo?._id ?: ""
                                                    foodPackageViewModel.promoName.value =
                                                        matchingPromo?.promoCode.toString()
                                                    foodPackageViewModel.promoID.value =
                                                        matchingPromo?._id.toString()
                                                    val rastuatntId = packageId

                                                    val model = GymPromocodeRequest(
                                                        foodPackageViewModel.packageCartID.value,
                                                        foodPackageViewModel.promoName.value
                                                    )

                                                    CustomLoader.showLoader(context)
                                                    foodPackageViewModel.appliedPromocodeGym(
                                                        SharedPreference.get(context).accessToken,
                                                        model
                                                    )
                                                } else {
                                                    showToastC(
                                                        context,
                                                        context.getString(R.string.promocode_doesn_t_match)
                                                    )
                                                }
                                            }
                                            .padding(horizontal = 12.dp))
                                },
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent))
                        }
                    }
                }
            }

            Text(
                text = stringResource(R.string.available_coupons),
                modifier = Modifier.padding(start = 24.dp, top = 24.dp),
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                color = Color(0xFF333333))

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center) {
                if (promocodeList?.data.isNullOrEmpty()) {
                    Text(
                        text = stringResource(R.string.no_promocode_available),
                        fontSize = 14.sp,
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(2000.dp)
                            .padding(horizontal = 12.dp),
                        contentPadding = PaddingValues(vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {

                        items(promocodeList?.data?.size ?: 0) { coupon ->
                            val promo = promocodeList?.data?.get(coupon)
                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 128.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFF8F8F8))
                                .border(
                                    1.dp, color = Color(0xFFE1E1E1),
                                    shape = RoundedCornerShape(8.dp)
                                )) {

                                var valueDisplay:String=""
                                if(promocodeList?.data?.get(coupon)?.percentDiscountValue!=0){
                                    valueDisplay = stringResource(R.string.get_off, promocodeList?.data?.get(coupon)?.percentDiscountValue?:0)
                                }else if(promocodeList?.data?.get(coupon)?.flatDiscountValue!=0){
                                    valueDisplay= stringResource(R.string.get_flat_off, promocodeList?.data?.get(coupon)?.flatDiscountValue?:0)
                                }else if(promocodeList?.data?.get(coupon)?.bogoValues?.buy!=0){
                                    valueDisplay= stringResource(R.string.buy_get_off, promocodeList?.data?.get(coupon)?.bogoValues?.buy.toString(), promocodeList?.data?.get(coupon)?.bogoValues?.get.toString())
                                }

                                Box(modifier = Modifier
                                    .width(34.dp)
                                    .fillMaxHeight()
                                    .background(
                                        color = Color.Black, shape = RoundedCornerShape(
                                            topStart = 8.dp, bottomStart = 8.dp
                                        )
                                    )) {
                                    Column(
                                        modifier = Modifier.align(Alignment.Center),
                                        horizontalAlignment = Alignment.CenterHorizontally) {
                                        valueDisplay.forEach { char ->
                                            Text(
                                                text = char.toString(),
                                                fontSize = 9.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color.White
                                            )
                                        }
                                    }
                                }

                                /*Box(
                                    modifier = Modifier
                                        .width(200.dp) // Adjust width for horizontal text
                                        .height(30.dp) // Control height
                                        .background(
                                            color = Color.Black, shape = RoundedCornerShape(
                                                topStart = 8.dp, bottomStart = 8.dp
                                            )
                                        )
                                        .rotate(-90f)
                                ) {
                                    Text(
                                        text = valueDisplay.map { it.toString() }.joinToString(""),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        color = Color.White,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .wrapContentHeight(Alignment.CenterVertically)
                                            .wrapContentWidth(Alignment.CenterHorizontally)
                                    )
                                }*/


                                Spacer(modifier = Modifier.width(8.dp))

                                Column(modifier = Modifier
                                    .weight(1f)
                                    .padding(top = 10.dp)) {
                                    Text(
                                        text = promo?.promoCode ?: "",
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                        color = Color(0xFF333333))
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(R.string.valid_till, CommonUtils.formatTimestampToDateMMMString(promo?.endDate?.toLong() ?: 1727634600000)),
                                        fontSize = 12.sp,
                                        color = Color(0xFF616161),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        modifier = Modifier.padding(top = 4.dp, bottom = 4.dp))

                                    Spacer(modifier = Modifier.height(8.dp))
                                    Divider(
                                        Modifier
                                            .fillMaxWidth()
                                            .height(1.dp)
                                            .background(color = Color.LightGray.copy(alpha = 0.5f)))
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = promo?.termAndCondition ?: "",
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(bottom = 8.dp),
                                        color = Color(0xFF9D9D9D),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                }

                                Text(text = stringResource(id = R.string.apply),
                                    fontSize = 14.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    color = Color(0xFF333333),
                                    modifier = Modifier
                                        .padding(end = 16.dp, top = 10.dp)
                                        .clickable {
                                            foodPackageViewModel.promoName.value =
                                                promo?.promoCode.toString()
                                            foodPackageViewModel.promoID.value =
                                                promo?._id.toString()
                                            val rastuatntId =
                                                packageId
                                            val model = GymPromocodeRequest(
                                                foodPackageViewModel.packageCartID.value,
                                                promo?.promoCode.toString()
                                            )

                                            CustomLoader.showLoader(context)
                                            foodPackageViewModel.appliedPromocodeGym(
                                                SharedPreference.get(context).accessToken,
                                                model
                                            )
                                        }
                                        .padding(horizontal = 8.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}


