package com.fluper.curve_user_android.ui.m8

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import android.widget.TextView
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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.LayoutOrderplacedBinding
import com.fluper.curve_user_android.request.CreateOrderSupplementsRequest
import com.fluper.curve_user_android.request.DeliveryFareSupplementsRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SupplementsCheckoutScreen(activity: Activity,
                   viewModel: M1ViewModel,
                   navHostController: NavHostController,supplementsViewModel: SupplementsViewModel) {

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        activity.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") activity.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    activity.window.statusBarColor = ContextCompat.getColor(activity, R.color.hhhh)
    val dataCheckout by supplementsViewModel.supplementCartScreenResponse.observeAsState()
    val deliveryFareResponse by supplementsViewModel.deliveryFareSupplementsResponse.observeAsState()
    val createOrderResponse by viewModel.createOrderResponse.observeAsState()

    if(createOrderResponse?.success==true){
        viewModel.selectedTabPlacedOrder.value=0
        viewModel.selectedTabPlacedOrder.value=0
        createOrderResponse?.success =false
        viewModel.showBottomBar.value=true
        showDialogOrderPlaced(context = activity, navHostController)
    }

    if(dataCheckout?.data!=null){
        SharedPreference.get(activity).restaurantAddressCoordinates = dataCheckout?.data?.supplementSeller?.location?.coordinates as List<Double>
    }

    LaunchedEffect(key1 = Unit) {
        supplementsViewModel.supplementCartScreen(SharedPreference.get(activity).accessToken,(activity as OrderFoodActivity).supplementCartId)

        if(SharedPreference.get(activity).homeAddressCoordinates.size>0) {
            CustomLoader.showLoader(activity)
            val model = DeliveryFareSupplementsRequest(SharedPreference.get(activity).homeAddressCoordinates, SharedPreference.get(activity).restaurantAddressCoordinates)
            supplementsViewModel.deliveryFareSupplementsApi(SharedPreference.get(activity).accessToken, model)
        }
    }

    if (deliveryFareResponse != null) {
        viewModel.deliveryAmount.value = deliveryFareResponse?.data?.deliveryAmount.toString()
        viewModel.deliveryEstimatedTime.value = deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
        SharedPreference.get(activity).deliveryAmount = deliveryFareResponse?.data?.deliveryAmount ?: 0
        SharedPreference.get(activity).estimatedDeliveryTime = deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
    }

    Log.d("TAG", "PackageCartScreen:Coo Orders ${SharedPreference.get(activity).restaurantAddressCoordinates}")

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))
        .padding(top = 40.dp))
    {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        var instruction by remember { mutableStateOf("") }
        val scroll = rememberScrollState()
        val selectedAddress by viewModel.selectedAddress

        var totamAmountPay=0

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)) {

            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color(0xFFF7F7F7))) {
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {

                    Image(painter = painterResource(id = R.drawable.back),
                        contentDescription = "Back Button",
                        modifier = Modifier
                            .size(18.dp)
                            .clickable {
                                backDispatcher?.onBackPressed()
                            })

                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp),
                        horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = stringResource(id = R.string.checkout),
                            color = Color(0xFF333333),
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            Column(modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scroll)
                .weight(1f)) {

                Box(
                    modifier = Modifier
                        .padding(
                            start = 20.dp, end = 20.dp, top = 10.dp, bottom = 10.dp
                        )
                        .fillMaxWidth()
                        .height(117.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Gray)) {
                    val cameraPositionState = rememberCameraPositionState {
                        position = com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(
                            LatLng(BottomNavigationActivity.lat, BottomNavigationActivity.lng), 15f)
                    }

                    val markers = listOf(LatLng((activity as OrderFoodActivity).lat, (activity as OrderFoodActivity).lng),
                        LatLng(BottomNavigationActivity.lat ?: 0.0, BottomNavigationActivity.lng ?: 0.0))

                    GoogleMap(modifier = Modifier
                        .fillMaxWidth()
                        .height(117.dp),
                        cameraPositionState = cameraPositionState,
                        properties = MapProperties(isMyLocationEnabled = false)) {

                        val markerIcon = BitmapDescriptorFactory.fromBitmap(
                            BitmapFactory.decodeResource(
                                activity.resources, R.drawable.store))

                        markers.forEach { positions ->
                            Marker(
                                state = MarkerState(
                                    position = LatLng(
                                        positions.latitude, positions.longitude)),
                                icon = markerIcon)
                        }
                    }
                }

                Row(modifier = Modifier
                    .padding(
                        start = 20.dp, end = 20.dp, top = 10.dp, bottom = 10.dp
                    )
                    .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Image(painter = painterResource(id = R.drawable.location_checkout),
                        contentDescription = null,
                        modifier = Modifier.size(30.dp))
                    Column(modifier = Modifier.width(130.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.Start) {

                        val address = activity.intent?.getStringExtra("location")
                        val result = splitAddressFlexible(address ?: "sector 63,noida")

                        var partFirst: String = ""
                        var partSecond: String = ""
                        result?.let { (part1, part2) ->
                            partFirst = part1
                            partSecond = part2
                        } ?: run {
                            partFirst = ""
                            partSecond = ""
                        }
                        Text(text = "${SharedPreference.get(activity).addressDetails}",
                            color = Color(0xFF051117), style = TextStyle(fontSize = 12.sp, fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                    }

                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = if(SharedPreference.get(activity).addressDetails.equals(""))"Select Address" else "Change Address",
                        color = Color(0xFF33BD8C),
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                        modifier = Modifier.clickable {
                            viewModel.aaddressClick.value = "supplements"
                            dataCheckout?.data?.let { supplementsViewModel.rastuarantAddress(it) }
                            navHostController.navigate("saved_address")
                        })

                }
                DrawDashLine()

                Row(modifier = Modifier
                    .padding(top = 6.dp, start = 20.dp, end = 20.dp, bottom = 10.dp)
                    .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                    var estimatedTime =""

                    /*val tmm = SharedPreference.get(activity).estimatedDeliveryTime.toInt()
                    Log.d("TAG", "CheckoutScreen:EstimatedTime ${tmm}")*/
                    if(!viewModel.deliveryEstimatedTime.value.equals("0") && !viewModel.deliveryEstimatedTime.value.equals("null")){
                        val estimatedTimeInMinutes = viewModel.deliveryEstimatedTime.value.toInt() + 10
                        estimatedTime = if (estimatedTimeInMinutes >= 60) {
                            val hours = estimatedTimeInMinutes / 60
                            val minutes = estimatedTimeInMinutes % 60
                            if (minutes > 0) "$hours hr $minutes min" else "$hours hr"
                        } else {
                            "$estimatedTimeInMinutes min"
                        }
                    }else{
                        estimatedTime ="0 min"
                    }

                    Log.d("TAG", "CheckoutScreen: $estimatedTime")
                    Image(painter = painterResource(id = R.drawable.delivery_time), contentDescription = null,
                        modifier = Modifier.size(30.dp))

                    var type ="Delivery Time"
                    if(viewModel.cartTypeDeliveryTakeaway.value==0){
                        type="Takeaway Time"
                    }else{
                        type="Delivery Time"
                    }

                    Text(text = type, color = Color(0xFF051117), style = TextStyle(
                            color = Color(0xFF051117),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                    Spacer(modifier = Modifier.weight(1f))
                    Text(text =estimatedTime, color = Color(0xFF051117), style = TextStyle(
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                }

                androidx.compose.material.Divider(modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(color = Color(0xFFF6F6F6)))
                Spacer(modifier = Modifier.height(20.dp))
                Text(text = stringResource(R.string.promocode),
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))


                if (!viewModel.promoName.value.equals("")) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .padding(start = 16.dp, end = 16.dp, top = 10.dp)
                            .background(
                                color = Color(0xFFF6F6F6), shape = RoundedCornerShape(8.dp)
                            ),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "${viewModel.promoName.value.toString()}",
                                color = Color(0xFF333333),
                                fontSize = 12.sp,
                                modifier = Modifier.padding(start = 16.dp),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                            Text(
                                text = stringResource(R.string.promocode_applied),
                                color = Color(0xFF33BD8C),
                                fontSize = 12.sp,
                                modifier = Modifier.padding(start = 16.dp),
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                        }

                        Text(
                            text = stringResource(R.string.remove),
                            color = Color(0xFFEA4335),
                            modifier = Modifier
                                .padding(end = 16.dp)
                                .clickable {
                                    viewModel.promoID.value = ""
                                    viewModel.promoName.value = ""
                                    viewModel.deliveryDiscount.value = "0"
                                },
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                    }
                } else {
                    Column(modifier = Modifier
                        .clickable {
                            viewModel.fromWherePromoClick.value = "supplements"
                            navHostController.navigate("promocode_screen")
                        }
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, top = 10.dp, bottom = 10.dp)) {

                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 1.dp,
                                shape = RoundedCornerShape(40.dp),
                                color = Color(0xFFE1E1E1)
                            )
                            .background(
                                Color(0xFFFFFFFF), shape = RoundedCornerShape(8.dp)
                            )) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically) {
                                TextField(
                                    value = instruction,
                                    enabled = false,
                                    onValueChange = {
                                        instruction = it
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
                                            text =stringResource(R.string.apply_promocode),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                            color = Color(0xFF9D9D9D))
                                    },
                                    trailingIcon = {
                                        Text(text = stringResource(id = R.string.apply),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                            color = Color(0xFF333333),
                                            modifier = Modifier
                                                .clickable { }
                                                .padding(horizontal = 12.dp))
                                    },
                                    colors = TextFieldDefaults.colors(
                                        disabledContainerColor = Color.Transparent,
                                        disabledTextColor = Color.Transparent,
                                        focusedContainerColor = Color.Transparent,
                                        unfocusedContainerColor = Color.Transparent,
                                        focusedIndicatorColor = Color.Transparent,
                                        disabledIndicatorColor = Color.Transparent,
                                        unfocusedIndicatorColor = Color.Transparent))
                            }
                        }
                    }
                }

                androidx.compose.material.Divider(
                    modifier = Modifier
                        .padding(top = 10.dp, bottom = 10.dp)
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(color = Color(0xFFF6F6F6)))

                Text(
                    text = stringResource(R.string.bill_details),
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp, start = 20.dp, end = 20.dp, bottom = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.Start) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)) {

                        Text(
                            text = stringResource(R.string.item_total), color = Color(0xFF9D9D9D), style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = stringResource(id = R.string.kd_,dataCheckout?.data?.totalAmount.toString()),
                            color = Color(0xFF051117),
                            style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = stringResource(R.string.discount), color = Color(0xFF9D9D9D), style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "- KD ${viewModel.deliveryDiscount.value}",
                            color = Color(0xFFEA4335),
                            style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)) {

                        Text(
                            text = stringResource(R.string.delivery_fee), color = Color(0xFF9D9D9D), style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))
                        Text(text = "KD ${SharedPreference.get(activity).deliveryAmount}",
                            color = Color(0xFF051117),
                            style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }

                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(text = "Loyalty Point Applied",
                            color = Color(0xFF9D9D9D),
                            style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = stringResource(id = R.string.kd_, "0"), color = Color(0xFF051117), style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }

                    androidx.compose.material.Divider(
                        modifier = Modifier
                            .padding(top = 10.dp, bottom = 10.dp)
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(color = Color(0xFFF6F6F6)))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)) {

                        val amount = dataCheckout?.data?.totalAmount?:0
                        val deleiberyAmount = SharedPreference.get(activity).deliveryAmount//viewModel.deliveryAmount.value.toInt()
                        val deliveryDiscount = viewModel.deliveryDiscount.value.toInt()?:0

                        val totalPay = amount.plus(deleiberyAmount)
                         totamAmountPay =totalPay.minus(deliveryDiscount)

                        Text(text = stringResource(R.string.amount_to_pay), color = Color(0xFF9D9D9D), style = TextStyle(
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))
                        Text(text = "KD $totamAmountPay", color = Color(0xFF051117), style = TextStyle(
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }

                androidx.compose.material.Divider(
                    modifier = Modifier
                        .padding(top = 10.dp, bottom = 10.dp)
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(color = Color(0xFFF6F6F6)))

                Text(
                    text = stringResource(R.string.payment_methods),
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                Box(
                    modifier = Modifier
                        .padding(
                            start = 20.dp, end = 20.dp, top = 8.dp, bottom = 8.dp
                        )
                        .fillMaxWidth()
                        .height(56.dp)
                        .background(
                            color = colorResource(id = R.color.white_gray),
                            shape = RoundedCornerShape(10.dp)
                        )
                        .graphicsLayer(alpha = 1f)) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 8.dp),
                        verticalAlignment = Alignment.CenterVertically) {

                        Image(painter = painterResource(id = R.drawable.apple),
                            contentDescription = null,
                            modifier = Modifier
                                .size(32.dp)
                                .clickable { })

                        Text(
                            text = "Apply pay",
                            style = TextStyle(
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                color = colorResource(
                                    id = R.color.text_black)),
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 16.dp))

                        Text(
                            text = stringResource(R.string.change),
                            color = Color(0xFF333333),
                            fontSize = 12.sp,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            androidx.compose.material.Divider(
                color = Color(0xFFF6F6F6),
                thickness = 3.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 6.dp, shape = RectangleShape, clip = false
                    ))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFFFFF))
                    .padding(16.dp, top = 16.dp, end = 16.dp, bottom =     max(
                        WindowInsets.systemBars
                            .asPaddingValues()
                            .calculateBottomPadding(),
                        16.dp
                    ))
                    .align(Alignment.CenterHorizontally)) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()) {
                   /* Text(
                        text = "You save extra 1 KD",
                        color = Color(0xFF33BD8C),
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))*/

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically, ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                            Text(text = stringResource(id = R.string.total_amount),
                                color = Color(0xFF9D9D9D),
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(modifier = Modifier,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Text(text = "KD $totamAmountPay",
                                    color = Color(0xFF051117),
                                    fontSize = 16.sp,
                                    textAlign = TextAlign.Center,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                /*Image(painter = painterResource(id = R.drawable.i),
                                    contentDescription = "eye_icon",
                                    modifier = Modifier.size(14.dp)) */}
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        val scope = rememberCoroutineScope()
                        androidx.compose.material3.Button(
                            onClick = {
                                if(SharedPreference.get(activity).addressID.equals("")){
                                    showToastC(activity,"Please add address")
                                }else{
                                    val model = CreateOrderSupplementsRequest(SharedPreference.get(activity).addressID,viewModel.cartInstrcution.value,"",
                                        CommonUtils.PAYMENTMETHOD.VISA.type,viewModel.promoID.value,dataCheckout?.data?._id,supplementsViewModel.deliveryOption.toString(),SharedPreference.get(activity).userID)
                                    viewModel.createOrderSupplementsApi(SharedPreference.get(activity).accessToken,model)
                                    Log.d("TAG", "CheckoutScreen: $model")
                                }
                            },
                            modifier = Modifier
                                .width(160.dp)
                                .height(50.dp),
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = Color(0XFF33BD8C))) {

                            Text(text = stringResource(R.string.pay),
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                fontSize = 16.sp,
                                color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

fun splitAddressFlexible(address: String): Pair<String, String>? {
    return try {
        // Split the address by commas
        val addressParts = address.split(",").map { it.trim() }

        // Ensure that the address contains at least 3 parts
        if (addressParts.size >= 3) {
            // Part 1: Contains elements 0 and 1
            val part1 = addressParts.subList(0, 3).joinToString(", ")

            // Part 2: Contains elements from index 2 onwards
            val part2 = addressParts.subList(3, addressParts.size).joinToString(", ")

            Pair(part1, part2)
        } else {
            // If the address doesn't contain enough parts, return null
            null
        }
    } catch (e: Exception) {
        // Handle any unexpected exceptions to avoid crashes
        e.printStackTrace()
        null
    }
}

@Composable
private fun DrawDashLine() {
    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 10f), 0f)
    Canvas(
        Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp)) {
        drawLine(
            color = Color(0xFFF6F6F6),
            strokeWidth = 5f,
            start = Offset(20f, 0f),
            end = Offset(size.width - 20, 0f),
            pathEffect = pathEffect)
    }
}

fun validation(context: Activity, address: String): Boolean {
    if (address.isEmpty()) {
        showToastC(context, "Please select address")
        return false
    }
    return true

}

fun showDialogOrderPlaced(context: Context, navHostController: NavHostController) {
    val binding = LayoutOrderplacedBinding.inflate(LayoutInflater.from(context))
    val mBuilder = AlertDialog.Builder(context).setView(binding.root).create()
    mBuilder.window?.setBackgroundDrawable(ColorDrawable(android.graphics.Color.TRANSPARENT))
    mBuilder.setCancelable(false)
    mBuilder.show()

    val text = mBuilder.findViewById<TextView>(R.id.thank_you_buddy)
    text.setText(context.getString(R.string.supplement_order_placed_successfully))

    CoroutineScope(Dispatchers.Main).launch {
        delay(3000)
        mBuilder.dismiss()
        val intent = Intent(context, BottomNavigationActivity::class.java).apply {
            putExtra("typeNav", "order")
            putExtra("bottomshow","yes")
        }
        context.startActivity(intent)
        (context as Activity).finishAffinity()
    }
}


