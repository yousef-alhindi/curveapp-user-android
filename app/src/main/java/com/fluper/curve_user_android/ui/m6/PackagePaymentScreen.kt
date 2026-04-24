package com.fluper.curve_user_android.ui.m6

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.LayoutOrderplacedBinding
import com.fluper.curve_user_android.request.AdminPackageOrderRequest
import com.fluper.curve_user_android.request.DeliveryFareRequest
import com.fluper.curve_user_android.request.GymCheckoutRequest
import com.fluper.curve_user_android.request.PackageOrderPlacedRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m4.DrawDashLine
import com.fluper.curve_user_android.ui.m4.resize
import com.fluper.curve_user_android.ui.m4.splitAddressFlexible
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

@Composable
fun PackagePaymentScreen(context: Activity, navController: NavHostController, viewModel: FoodPackageViewModel,orderViewModel: M1ViewModel,bottom:String) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        context.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    context.window.statusBarColor = ContextCompat.getColor(context, R.color.hhhh)
    var dpValue: Dp? = null
    if (bottom.isNotEmpty()) {
        dpValue = 44.dp
    } else {
        dpValue = 40.dp
    }

    val dataCheckout by viewModel.gymCartScreenResponse.observeAsState()
    val deliveryFareResponse by orderViewModel.deliveryFareResponse.observeAsState()

    if(dataCheckout?.data!=null){
        SharedPreference.get(context).restaurantAddressCoordinates = dataCheckout?.data?.gymId?.location?.coordinates as List<Double>
    }

    if (deliveryFareResponse != null) {
        orderViewModel.deliveryAmount.value = deliveryFareResponse?.data?.deliveryAmount.toString()
        orderViewModel.deliveryEstimatedTime.value = deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
        SharedPreference.get(context).deliveryAmount = deliveryFareResponse?.data?.deliveryAmount ?: 0
        SharedPreference.get(context).estimatedDeliveryTime = deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
    }

    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context)
        viewModel.gymCartScreenData(SharedPreference.get(context).accessToken, viewModel.packageId.value,BottomNavigationActivity.lat.toString(),
            BottomNavigationActivity.lng.toString())

        if(SharedPreference.get(context).homeAddressCoordinates.size>0) {
            CustomLoader.showLoader(context)
            val model = DeliveryFareRequest(
                SharedPreference.get(context).homeAddressCoordinates,
                SharedPreference.get(context).restaurantAddressCoordinates)
            orderViewModel.deliveryFareApi(SharedPreference.get(context).accessToken, model)
        }
    }

    Log.d("TAG", "PackagePaymentScreen:Address ${SharedPreference.get(context).homeAddressCoordinates}," +
            "${SharedPreference.get(context).restaurantAddressCoordinates}")

    val directionsResponse by orderViewModel.directionMapApiResponse.observeAsState()
    LaunchedEffect(key1 =Unit) {
        orderViewModel.directionMapApi("${SharedPreference.get(context).homeAddressCoordinates.get(1)},${SharedPreference.get(context).homeAddressCoordinates.get(0)}",
            "${SharedPreference.get(context).restaurantAddressCoordinates.get(1)},${SharedPreference.get(context).restaurantAddressCoordinates.get(0)}",
            "AIzaSyBz-rTWg0OHg5Xb4OBdqn93G8kiVwfllWI")
    }



    Log.d("TAG", "CheckoutScreen:Payment $directionsResponse")

    androidx.compose.material3.Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))
        .padding(top = dpValue)) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        var instruction by remember { mutableStateOf("") }
        val scroll = rememberScrollState()
        val createOrderPackageResponse by viewModel.packageOrderPlacedResponse.observeAsState()
        val admiinOrderPlacedResponse by viewModel.adminPackageOrderPlacedResponse.observeAsState()

        if(createOrderPackageResponse!=null){
            createOrderPackageResponse?.success=false
            orderViewModel.showBottomBar.value=true
            showDialogPackageOrderPlaced(context = context, navController,viewModel)
        }

        if(admiinOrderPlacedResponse!=null){
            admiinOrderPlacedResponse?.success= false
            orderViewModel.showBottomBar.value= true
            showDialogPackageOrderPlaced(context,navController,viewModel)
        }

        BackHandler {
            navController.popBackStack()
        }


        var totamAmountPay = 0

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)) {

            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color(0xFFF7F7F7)))
            {
                Row(
                    modifier = Modifier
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
                                navController?.popBackStack()
                            })

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 10.dp),
                        horizontalArrangement = Arrangement.Center) {
                        Text(text = stringResource(R.string.payment),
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
                if(viewModel.packagePaymentScreen.value.equals("gym")){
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

                        var isCameraMoved by remember { mutableStateOf(false) }

                        GoogleMap(
                            modifier = Modifier.fillMaxSize(),
                            cameraPositionState = cameraPositionState,
                            onMapLoaded = {
                                // Map loaded callback
                            }) {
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

                                val originalBitmap = BitmapFactory.decodeResource(context.resources, R.drawable.locationn)
                                val originalBitmapDes = BitmapFactory.decodeResource(context.resources, R.drawable.marker_seco)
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
                                        cameraPositionState.move(CameraUpdateFactory.newLatLngZoom(origin, 15f))
                                        isCameraMoved = true
                                    }
                                }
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

                            val address = context.intent?.getStringExtra("location")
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

                            val distance = haversine(SharedPreference.get(context).homeAddressCoordinates.get(1), SharedPreference.get(context).homeAddressCoordinates.get(0), SharedPreference.get(context).restaurantAddressCoordinates.get(1), SharedPreference.get(context).restaurantAddressCoordinates.get(0))
                            println("Straight-line Distance: ${"%.2f".format(distance)} km")
                            val totalDistance = "${"%.2f".format(distance)} km"

                            Text(text = "${SharedPreference.get(context).addressDetails} | $totalDistance",
                                color = Color(0xFF051117),
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                        }

                        Spacer(modifier = Modifier.weight(1f))

                        var addressChange: String
                        if(!SharedPreference.get(context).addressDetails.equals("")){
                            addressChange="Change Address"
                        }else{
                            addressChange="Select Address"
                        }
                        Text(text = addressChange,
                            color = Color(0xFF33BD8C),
                            style = TextStyle(
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                            modifier = Modifier.clickable {
                                orderViewModel.aaddressClick.value="gym"
                                dataCheckout?.data?.let { orderViewModel.rastuarantGymAddress(it) }
                                navController.navigate("saved_address")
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
                        if(!orderViewModel.deliveryEstimatedTime.value.equals("0")){
                            val estimatedTimeInMinutes = orderViewModel.deliveryEstimatedTime.value.toInt() + 10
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
                        if(orderViewModel.cartTypeDeliveryTakeaway.value==0){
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
                }

                Spacer(modifier = Modifier.height(20.dp))

                if(!viewModel.packagePaymentScreen.value.equals("admin")) {

                    Text(text = stringResource(R.string.promocode),
                        color = Color(0xFF333333),
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                    if (!viewModel.promoID.value.equals("")) {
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

                            if(viewModel.promoName.value.equals("")){
                                Text(
                                    text = stringResource(R.string.promocode_applied),
                                    color = Color(0xFF33BD8C),
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(start = 16.dp),
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                            }else {

                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = "${viewModel.promoName.value.toString()}",
                                        color = Color(0xFF333333),
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(start = 16.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                    )


                                    Text(
                                        text = stringResource(R.string.promocode_applied),
                                        color = Color(0xFF33BD8C),
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(start = 16.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                    )

                                }
                            }

                            Text(
                                text = stringResource(R.string.remove),
                                color = Color(0xFFEA4335),
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .clickable {
                                        viewModel.promoID.value = ""
                                        viewModel.promoName.value = ""
                                        viewModel.deliveryAmountPackage.value = "0"
                                    },
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                        }
                    } else {
                        Column(modifier = Modifier
                            .clickable {
                                if (viewModel.packagePaymentScreen.value.equals("gym")) {
                                    navController.navigate("gym_promocode_screen")
                                } else {
                                    navController.navigate("package_promocode_screen")
                                }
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
                }

                Text(
                    text = stringResource(R.string.bill_details),
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                Column(modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, start = 20.dp, end = 20.dp, bottom = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.Start) {

                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)) {

                        Text(text = stringResource(R.string.item_total), color = Color(0xFF9D9D9D), style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))
                        Text(text = "KD ${viewModel.totalAmountPackage.value}",
                            color = Color(0xFF051117),
                            style = TextStyle(fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }

                    if(viewModel.packagePaymentScreen.value.equals("gym")){

                    }else{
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
                                text = "- KD ${viewModel.deliveryAmountPackage.value}",
                                color = Color(0xFFEA4335),
                                style = TextStyle(
                                    fontSize = 13.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        }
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

                        if(viewModel.packagePaymentScreen.value.equals("admin")){
                            Text(
                                text = "KD ${SharedPreference.get(context).deliveryAdminAmountPackage}",
                                color = Color(0xFF051117),
                                style = TextStyle(
                                    fontSize = 13.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        }else if(viewModel.packagePaymentScreen.value.equals("gym")){
                            Text(
                                text = "KD ${SharedPreference.get(context).deliveryAdminAmountPackage}",
                                color = Color(0xFF051117),
                                style = TextStyle(
                                    fontSize = 13.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        }
                        else {
                            Text(
                                text = "KD ${SharedPreference.get(context).deliveryAmountPackage}",
                                color = Color(0xFF051117),
                                style = TextStyle(
                                    fontSize = 13.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        }
                    }

                   /* Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Loyalty Fee Point",
                            color = Color(0xFF9D9D9D),
                            style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "KD 0", color = Color(0xFF051117), style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }*/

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

                        Text(
                            text = stringResource(R.string.amount_to_pay), color = Color(0xFF9D9D9D), style = TextStyle(
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.weight(1f))

                        var itemTotal = viewModel.totalAmountPackage.value.toInt()

                        var deliveryFee =0
                        if(viewModel.packagePaymentScreen.value.equals("admin")){
                            deliveryFee = SharedPreference.get(context).deliveryAdminAmountPackage
                        }else {
                            deliveryFee = SharedPreference.get(context).deliveryAmountPackage
                        }
                        var discount =viewModel.deliveryAmountPackage.value.toInt()
                        totamAmountPay = (itemTotal.plus(deliveryFee)).minus(discount)

                        Text(
                            text = "KD $totamAmountPay",
                            color = Color(0xFF051117),
                            style = TextStyle(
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
                            .padding(horizontal = 8.dp)
                            .clickable {
                                navController.navigate("package_payment_method_screen")
                            },
                        verticalAlignment = Alignment.CenterVertically) {

                        Image(painter = painterResource(id = R.drawable.apple),
                            contentDescription = null,
                            modifier = Modifier
                                .size(32.dp)
                                .clickable { })

                        Text(text = stringResource(R.string.apply_pay),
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
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 16.dp,
                        bottom = WindowInsets.systemBars.asPaddingValues().calculateBottomPadding()
                    )
                    .align(Alignment.CenterHorizontally)) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                            Text(
                                text = stringResource(R.string.total_amount),
                                color = Color(0xFF9D9D9D),
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                modifier = Modifier,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "KD $totamAmountPay",
                                    color = Color(0xFF051117),
                                    fontSize = 16.sp,
                                    textAlign = TextAlign.Center,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                            }
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        val scope = rememberCoroutineScope()
                        androidx.compose.material3.Button(
                            onClick = {
                                orderViewModel.showBottomBar.value= true

                                val addressLable = SharedPreference.get(context).addresslabel
                                var addressId =1
                                if(addressLable.equals("Work")){
                                    addressId =1
                                }else if(addressLable.equals("Home")){
                                    addressId=2
                                }else{
                                    addressId=3
                                }

                                if(viewModel.packagePaymentScreen.value.equals("gym")){
                                    val model = GymCheckoutRequest(viewModel.totalAmountPackage.value,viewModel.deliveryAmountPackage.value,
                                        viewModel.packageCartID.value,"7KJRDG74TJ8G",CommonUtils.PAYMENTMETHOD.VISA.type,viewModel.promoID.value,viewModel.selectedDateLong.value)
                                    viewModel.gymCheckout(SharedPreference.get(context).accessToken,model)
                                }else if(!viewModel.packagePaymentScreen.value.equals("admin")){
                                    Log.d("TAG", "PackagePaymentScreen:Ad restuarnt")
                                    val model =PackageOrderPlacedRequest(SharedPreference.get(context).addressID,viewModel.weekMonthDuration.value,1,"",
                                        CommonUtils.PAYMENTMETHOD.VISA.type,viewModel.promoID.value,viewModel.packageCartID.value,viewModel.selectedDateLong.value.toLong(),
                                        viewModel.selectedTimeLong.value.toLong(),SharedPreference.get(context).userID,viewModel.restSuggestion.value)
                                    Log.d("TAG", "PackagePaymentScreen:Payment $model,${SharedPreference.get(context).accessToken}")
                                    viewModel.packageOrderPaced(SharedPreference.get(context).accessToken,model)

                                }
                                else{
                                    Log.d("TAG", "PackagePaymentScreen:Ad admin")
                                    val model  = AdminPackageOrderRequest(SharedPreference.get(context).addressID,viewModel.packageCartID.value,viewModel.weekMonthDuration.value,1,"",
                                        CommonUtils.PAYMENTMETHOD.VISA.type,viewModel.restaurantsAdmin,SharedPreference.get(context).userID)
                                    Log.d("TAG", "PackagePaymentScreen:Payment 2 $model,${SharedPreference.get(context).accessToken}")
                                    viewModel.adminPackageOrderPlaced(SharedPreference.get(context).accessToken,model)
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

fun showDialogPackageOrderPlaced(
    context: Context,
    navHostController: NavHostController,
    viewModel: FoodPackageViewModel
) {
    val binding = LayoutOrderplacedBinding.inflate(LayoutInflater.from(context))
    val mBuilder = AlertDialog.Builder(context).setView(binding.root).create()
    mBuilder.window?.setBackgroundDrawable(ColorDrawable(android.graphics.Color.TRANSPARENT))
    mBuilder.setCancelable(false)
    mBuilder.show()

    if(viewModel.packagePaymentScreen.value.equals("gym")){
        binding.thankYouBuddy.setText(context.getString(R.string.package_booked_successfully))
    }

    CoroutineScope(Dispatchers.Main).launch {
        delay(3000)
        mBuilder.dismiss()

        if(viewModel.packagePaymentScreen.value.equals("gym")){
            viewModel.selectedPackageScreen.value=1
            SharedPreference.get(context).selectedScreenPackage = "gym"
            val intent = Intent(context, BottomNavigationActivity::class.java).apply {
                putExtra("typeNavPackage", "package")
                putExtra("bottomshow","yes")
            }
            context.startActivity(intent)

        }else{
            val intent = Intent(context, BottomNavigationActivity::class.java).apply {
                putExtra("typeNavPackage", "package")
                putExtra("bottomshow","yes")
            }
            context.startActivity(intent)

        }
        (context as Activity).finishAffinity()
    }
}

fun haversine(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
    val R = 6371 // Radius of the Earth in kilometers
    val dLat = Math.toRadians(lat2 - lat1)
    val dLon = Math.toRadians(lon2 - lon1)

    val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
            sin(dLon / 2) * sin(dLon / 2)
    val c = 2 * atan2(sqrt(a), sqrt(1 - a))

    return R * c // Distance in km
}
