package com.fluper.curve_user_android.ui.m4

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.TabRowDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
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
import com.fluper.curve_user_android.response.DirectionsResponse
import com.fluper.curve_user_android.util.RetrofitClient.placesService
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun NavigateMapTrackOrder(activity: Activity,navHostController: NavHostController,viewModel: M1ViewModel) {

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        activity.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") activity.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    activity.window.statusBarColor = ContextCompat.getColor(activity, R.color.hhhh)

    val directionsResponse by viewModel.directionMapApiResponse.observeAsState()
    val navigateResponse by viewModel.navigateResponse.observeAsState()
    LaunchedEffect(key1 =Unit) {
       // viewModel.directionMapApi("28.5708,77.3211","28.4089,77.3178","AIzaSyB7d1vfxWa_ZYhWBFIZvQzFpSlq5aR9-E0")
        viewModel.directionMapApi("${viewModel.deliveryAddress.value.get(1)},${viewModel.deliveryAddress.value.get(0)}",
            "${viewModel.homeAddress.value.get(1)},${viewModel.homeAddress.value.get(0).toString()}",
            "AIzaSyBz-rTWg0OHg5Xb4OBdqn93G8kiVwfllWI")
    }

    LaunchedEffect(key1 = Unit) {
        viewModel.navigateApi(viewModel.orderByID.value.toString(),SharedPreference.get(activity).accessToken)
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))) {

        BackHandler {
            navHostController.popBackStack()
        }

        Column(modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)) {
            Column(modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color(0xFFF7F7F7)).padding(top = 40.dp)) {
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
                                navHostController.popBackStack()
                            })

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = "Track Order",
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

           val  origin = LatLng(37.4219983, -122.084)
          val   destination = LatLng(37.4274761, -122.169719)

            Column(
                modifier = Modifier
                    .background(color = Color.White)
                    .fillMaxWidth()
                    .height(500.dp)) {
                val cameraPositionState = rememberCameraPositionState()
                val permissionState = rememberMultiplePermissionsState(
                    permissions = listOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION))

                val bounds = LatLngBounds.Builder().include(origin).include(destination).build()
                val markerIcon = BitmapDescriptorFactory.fromBitmap(
                    BitmapFactory.decodeResource(
                        activity.resources,
                        R.drawable.detail_page_delivery_charge))
                val markerIconSecond = BitmapDescriptorFactory.fromBitmap(
                    BitmapFactory.decodeResource(
                        activity.resources,
                        R.drawable.locationn))

/*                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState,
                    onMapLoaded = {

                    }) {

                    directionsResponse?.let {
                        val path = mutableListOf<LatLng>()
                        for (step in it.routes?.get(0)?.legs?.get(0)?.steps!!) {
                            path.add(LatLng(step.start_location.lat, step.start_location.lng))
                            path.add(LatLng(step.end_location.lat, step.end_location.lng)) }
                        Polyline(points = path)
                        cameraPositionState.position = CameraPosition.fromLatLngZoom(path[0], 18f)
                    }
                }*/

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
                        val originalBitmapDes = BitmapFactory.decodeResource(activity.resources, R.drawable.delivery_charge)
                        val markerOrigin = BitmapDescriptorFactory.fromBitmap(originalBitmap.resize(100, 100))
                        val markerDestination = BitmapDescriptorFactory.fromBitmap(originalBitmapDes.resize(60, 60))

                        Marker(state = MarkerState(
                            position = origin),
                            title = "Origin", icon = markerOrigin)

                        Marker(state = MarkerState(
                                position = destination),
                            title = "Destination", icon = markerDestination)

                        cameraPositionState.position = CameraPosition.fromLatLngZoom(origin, 12f)
                    }
                }

            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color(0xFFF7F7F7),
                        shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                verticalArrangement = Arrangement.Center
            ) {
                // First Row: Order Information
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.order_delivering_by),
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color(0xFF051117),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                        )
                    )
                    Text(
                        text = stringResource(R.string.arriving_in_5_min),
                        style = TextStyle(
                            fontSize = 11.sp,
                            color = Color(0xFF051117),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp)
                        .background(color = Color.White), colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(4.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically) {

                        Image(painter = painterResource(id = R.drawable.place_holder),
                            contentDescription = null,
                            modifier = Modifier
                                .size(47.dp)
                                .background(color = Color.White, shape = RoundedCornerShape(12.dp)))

                        Spacer(modifier = Modifier.width(6.dp))

                        Column(modifier = Modifier.align(Alignment.CenterVertically),
                            verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = navigateResponse?.data?.deliveryBoyId?.name?:"",
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    color = Color(0xFF051117),
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                )
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.rating_star),
                                    contentDescription = null,
                                    modifier = Modifier.size(17.dp)
                                )
                                Text(
                                    text = "4.5",
                                    style = TextStyle(
                                        fontSize = 14.sp,
                                        color = Color(0xFF1D815D),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.weight(1f))

                        Image(
                            painter = painterResource(id = R.drawable.call_new),
                            contentDescription = null,
                            contentScale = ContentScale.FillBounds,
                            modifier = Modifier
                                .size(34.dp)
                                .clickable {

                                   val mobile = navigateResponse?.data?.deliveryBoyId?.mobileNumber
                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = Uri.parse("tel:$mobile")
                                    }
                                    activity.startActivity(intent)
                                }
                        )
                    }
                }
            }
        }
    }
}

fun Bitmap.resize(newWidth: Int, newHeight: Int): Bitmap {
    return Bitmap.createScaledBitmap(this, newWidth, newHeight, false)
}
