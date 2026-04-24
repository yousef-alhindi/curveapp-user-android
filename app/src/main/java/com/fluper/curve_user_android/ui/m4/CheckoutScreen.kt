package com.fluper.curve_user_android.ui.m4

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
import com.fluper.curve_user_android.request.CreateOrderRequest
import com.fluper.curve_user_android.request.DeliveryFareRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.dialog.CommonUtils.convertToISO
import com.fluper.curve_user_android.ui.dialog.CommonUtils.formatDateWords
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m6.haversine
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun CheckoutScreen(activity: Activity,
                   viewModel: M1ViewModel,
                   navHostController: NavHostController) {

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        activity.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") activity.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    activity.window.statusBarColor = ContextCompat.getColor(activity, R.color.hhhh)
    val dataCheckout by viewModel.responseGetCartByRes.observeAsState()
    val createOrderResponse by viewModel.createOrderResponse.observeAsState()
    val deliveryFareResponse by viewModel.deliveryFareResponse.observeAsState()

    if(createOrderResponse?.success==true){
        createOrderResponse?.success =false
        viewModel.showBottomBar.value=true
        showDialogOrderPlaced(context = activity, navHostController)
    }

    if(dataCheckout?.data!=null){
        SharedPreference.get(activity).restaurantAddressCoordinates = dataCheckout?.data?.restaurant?.location?.coordinates as List<Double>
    }

    Log.d("TAG", "PackagePaymentScreen:Address ${SharedPreference.get(activity).homeAddressCoordinates}," +
            "${SharedPreference.get(activity).restaurantAddressCoordinates}")

    val directionsResponse by viewModel.directionMapApiResponse.observeAsState()
    LaunchedEffect(key1 =Unit) {
        viewModel.directionMapApi("${SharedPreference.get(activity).homeAddressCoordinates.get(1)},${SharedPreference.get(activity).homeAddressCoordinates.get(0)}",
            "${SharedPreference.get(activity).restaurantAddressCoordinates.get(1)},${SharedPreference.get(activity).restaurantAddressCoordinates.get(0)}",
            "AIzaSyBz-rTWg0OHg5Xb4OBdqn93G8kiVwfllWI")
    }
    Log.d("TAG", "CheckoutScreen:Payment $directionsResponse")

    LaunchedEffect(key1 = Unit) {
        viewModel.getCartByRes(SharedPreference.get(activity).accessToken, (activity as OrderFoodActivity).selectedId)

        if(SharedPreference.get(activity).homeAddressCoordinates.size>0) {
            CustomLoader.showLoader(activity)
            val model = DeliveryFareRequest(
                SharedPreference.get(activity).homeAddressCoordinates,
                SharedPreference.get(activity).restaurantAddressCoordinates)
            viewModel.deliveryFareApi(SharedPreference.get(activity).accessToken, model)
        }
    }

    if (deliveryFareResponse != null) {
        viewModel.deliveryAmount.value = deliveryFareResponse?.data?.deliveryAmount.toString()
        viewModel.deliveryEstimatedTime.value =
            deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
        SharedPreference.get(activity).deliveryAmount = deliveryFareResponse?.data?.deliveryAmount ?: 0
        SharedPreference.get(activity).estimatedDeliveryTime = deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
    }

    Log.d("TAG", "PackageCartScreen:Coo Orders ${SharedPreference.get(activity).restaurantAddressCoordinates}")

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)
        .padding(top = 40.dp, ))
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
                    .padding(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 10.dp),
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
                            text = stringResource(R.string.checkout),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            Column(modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scroll)
                .weight(1f))
            {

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

                    /*val markers = listOf(LatLng((activity as OrderFoodActivity).lat, (activity as OrderFoodActivity).lng),
                        LatLng(BottomNavigationActivity.lat ?: 0.0, BottomNavigationActivity.lng ?: 0.0))*/

                    /*GoogleMap(modifier = Modifier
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
                    }*/
                    var isCameraMoved by remember { mutableStateOf(false) }
                    GoogleMap(
                        modifier = Modifier.fillMaxSize(),
                        cameraPositionState = cameraPositionState,
                        onMapLoaded = {
                            // Map loaded callback
                        }
                    ) {
                        directionsResponse?.let {
                            val path = mutableListOf<LatLng>()
                            val origin = LatLng(it.routes?.get(0)?.legs?.get(0)?.start_location?.lat ?: 0.0,
                                it.routes?.get(0)?.legs?.get(0)?.start_location?.lng ?: 0.0)
                            val destination = LatLng(it.routes?.get(0)?.legs?.get(0)?.end_location?.lat ?: 0.0,
                                it.routes?.get(0)?.legs?.get(0)?.end_location?.lng ?: 0.0)

                            for (step in it.routes?.get(0)?.legs?.get(0)?.steps!!) {
                                path.add(LatLng(step.start_location.lat, step.start_location.lng))
                                path.add(LatLng(step.end_location.lat, step.end_location.lng))
                            }

                            Polyline(points = path, color = Color(0xFF33BD8C), width = 10f)

                            val originalBitmap = BitmapFactory.decodeResource(activity.resources, R.drawable.locationn)
                            val originalBitmapDes = BitmapFactory.decodeResource(activity.resources, R.drawable.marker_seco)
                            val markerOrigin = BitmapDescriptorFactory.fromBitmap(originalBitmap.resize(100, 100))
                            val markerDestination = BitmapDescriptorFactory.fromBitmap(originalBitmapDes.resize(60, 60))

                            Marker(state = MarkerState(
                                position = origin),
                                title = "Origin", icon = markerOrigin)

                            Marker(state = MarkerState(
                                position = destination),
                                title = "Destination", icon = markerDestination)

                            LaunchedEffect(origin) {
                                if (!isCameraMoved) {
                                    cameraPositionState.move(CameraUpdateFactory.newLatLngZoom(origin, 12f))
                                    isCameraMoved = true
                                }
                            }

                           // cameraPositionState.position = CameraPosition.fromLatLngZoom(origin, 12f)
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .padding(
                            start = 20.dp, end = 20.dp, top = 10.dp, bottom = 10.dp
                        )
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.location_checkout),
                        contentDescription = null,
                        modifier = Modifier.size(30.dp))
                    Column(
                        modifier = Modifier.width(130.dp),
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

                        val distance = haversine(SharedPreference.get(activity).homeAddressCoordinates.get(1), SharedPreference.get(activity).homeAddressCoordinates.get(0), SharedPreference.get(activity).restaurantAddressCoordinates.get(1), SharedPreference.get(activity).restaurantAddressCoordinates.get(0))
                        println("Straight-line Distance: ${"%.2f".format(distance)} km")
                        val totalDistance = "${"%.2f".format(distance)} km"

                     //   if (selectedAddress?.address != null) {
                            Text(text = "${SharedPreference.get(activity).addressDetails} | $totalDistance",
                                color = Color(0xFF051117),
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                           /* Text(
                                text = "${selectedAddress?.houseNo ?: ""},${selectedAddress?.buildingName ?: ""}",
                                color = Color(0xFF051117),
                                style = TextStyle(
                                    color = Color(0xFF051117),
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))*/
                      //  }

                      /*  Text(
                            text = "${selectedAddress?.landmarkName ?: ""}",
                            color = Color(0xFF9D9D9D),
                            style = TextStyle(
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)
                                )))*/
                    }

                    var addressChange="Select Address"
                    if(!SharedPreference.get(activity).addressDetails.equals("")){
                        addressChange="Change Address"
                    }else{
                        addressChange="Select Address"
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = addressChange,
                        color = Color(0xFF33BD8C),
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                        modifier = Modifier.clickable {
                            dataCheckout?.data?.let { viewModel.rastuarantAddress(it) }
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
                    if(!viewModel.deliveryEstimatedTime.value.equals("0")){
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

                androidx.compose.material.Divider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(color = Color(0xFFF6F6F6)))
                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier
                        .padding(start = 18.dp, end = 18.dp)
                        .fillMaxWidth()
                        .height(79.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .height(79.dp)
                            .background(
                                color = Color.White, shape = RoundedCornerShape(8.dp)
                            )
                            .border(
                                .5.dp, Color(0xFFE1E1E1), RoundedCornerShape(8.dp)
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            modifier = Modifier.padding(top = 16.dp),
                            text = stringResource(R.string.standard),
                            color = Color(0xFF333333),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "20-30 min",
                            color = Color(0xFF9D9D9D),
                            fontSize = 13.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            textAlign = TextAlign.Center)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column(modifier = Modifier
                        .weight(1f)
                        .height(79.dp)
                        .background(
                            color = Color.White, shape = RoundedCornerShape(8.dp)
                        )
                        .border(
                            .5.dp, Color(0xFFE1E1E1), RoundedCornerShape(8.dp)
                        )
                        .clickable {
                            navHostController.navigate("schedule_screen")
                        }, horizontalAlignment = Alignment.CenterHorizontally) {

                        Text(
                            modifier = Modifier.padding(top = 16.dp),
                            text = stringResource(R.string.schedule),
                            color = Color(0xFF333333),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center)
                        Spacer(modifier = Modifier.height(4.dp))
                        var dateSelect = viewModel.text.value.ifBlank { "Select a time" }
                        var timeSelect = viewModel.scheduleTime.value.ifBlank { "" }

                        var dateChangedc = ""
                        if (!dateSelect.equals("Select a time")) {
                            dateChangedc = formatDateWords(dateSelect)
                        } else {
                            dateChangedc = "Select a time"
                        }

                        var timeData = ""
                        if (!timeSelect.equals("")) {
                            timeData = "| $timeSelect"
                        }

                        Text(
                            text = "$dateChangedc $timeData",
                            color = Color(0xFF9D9D9D),
                            fontSize = 13.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            textAlign = TextAlign.Center)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = stringResource(R.string.promocode),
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
                            navHostController.navigate("promocode_screen")
                        }
                        .fillMaxWidth()
                        .padding(start = 10.dp, end = 10.dp, top = 10.dp, bottom = 10.dp)) {

                        Box(
                            modifier = Modifier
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
                                            text = stringResource(R.string.apply_promocode),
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
                            text = "KD ${dataCheckout?.data?.amount}",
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

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = stringResource(R.string.loyalty_fee_point),
                            color = Color(0xFF9D9D9D),
                            style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "KD 0", color = Color(0xFF051117), style = TextStyle(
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

                        val amount = dataCheckout?.data?.amount?:0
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
                            text = stringResource(R.string.apply_pay),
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
                    .padding(start = 16.dp, end = 16.dp,
                        bottom =    max(
                            WindowInsets.systemBars
                                .asPaddingValues()
                                .calculateBottomPadding(),
                            16.dp
                        ), top = 16.dp
                    )
                    .align(Alignment.CenterHorizontally)) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically, ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                            Text(text = stringResource(R.string.total_amount),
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
                                    modifier = Modifier.size(14.dp))*/ }
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        val scope = rememberCoroutineScope()
                        androidx.compose.material3.Button(
                            onClick = {
                                if(SharedPreference.get(activity).addressID.equals("")){
                                    showToastC(activity,
                                        activity.getString(R.string.please_add_address))
                                }else{
                                    val date = viewModel.text.value.toString()
                                    val time = viewModel.scheduleTime.value.toString()
                                    var scheduledDate =""
                                    if(date.equals("")){
                                       scheduledDate=""
                                    }else{
                                        scheduledDate= convertToISO("$date $time").toString()
                                    }

                                    val model = CreateOrderRequest(SharedPreference.get(activity).addressID,viewModel.cartInstrcution.value,viewModel.cartTypeDeliveryTakeaway.value,
                                      "" ,CommonUtils.PAYMENTMETHOD.VISA.type,viewModel.promoID.value,dataCheckout?.data?._id,scheduledDate,SharedPreference.get(activity).userID)
                                    viewModel.createOrderApi(SharedPreference.get(activity).accessToken,model)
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
fun DrawDashLine() {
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
        showToastC(context, context.getString(R.string.please_select_address))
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


