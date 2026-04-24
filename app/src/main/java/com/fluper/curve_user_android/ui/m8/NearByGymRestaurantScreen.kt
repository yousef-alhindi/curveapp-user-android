package com.fluper.curve_user_android.ui.m8

import android.app.Activity
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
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
import androidx.compose.material.TabRowDefaults.Divider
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.GymCategoryWiseResponse
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerInfoWindow
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun NearByGymRestaurantScreen(viewModel: GymViewModel, navHostController: NavHostController, context: Activity){
    val scroll = rememberScrollState()

    LaunchedEffect(key1 = Unit) {
        homeAllRestaurantApigf(viewModel,context)
    }
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        context.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION")
        context.window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    context.window.statusBarColor = ContextCompat.getColor(context, R.color.white)

    val dataAllRestaurants by viewModel.gymCategorywiseResponse.observeAsState()

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = colorResource(id = R.color.white))
        .padding(top = 40.dp)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFFFFF)),
            horizontalAlignment = Alignment.CenterHorizontally) {

            Row(modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(8.dp)
                .background(Color.White), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Image(painter = painterResource(id = R.drawable.back_btn),
                    contentDescription = "",
                    modifier = Modifier.clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true) {
                        navHostController.popBackStack()
                    })

                Text(text = dataAllRestaurants?.data?.categoryName?:"",
                    color = colorResource(id = R.color.text_black),
                    fontSize = 14.sp,
                    maxLines = 1,
                    textAlign = TextAlign.Start,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                Text(
                    text = "",
                    color = colorResource(id = R.color.text_black),
                    fontSize = 14.sp,
                    maxLines = 1,
                    textAlign = TextAlign.Start,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

            }
            Divider(
                color = colorResource(id = R.color.grayish),
                thickness = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 6.dp, shape = RectangleShape, clip = false
                    ))

            Column(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true
                    ) {

                    }) {
                    Text(
                        text = stringResource(R.string.nearby_gyms),
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        color = Color(0xFF333333))
                }

                Spacer(modifier = Modifier.height(12.dp))

                if(dataAllRestaurants?.data!=null) {
                    CustomLoader.hideLoader()
                    MapScreen(dataAllRestaurants,navHostController)
                }else{
                    CustomLoader.showLoader(context)
                }
            }
        }
    }
}

@Composable
fun MapScreens(dataAllRestaurants: GymCategoryWiseResponse?,navHostController: NavHostController) {
    Log.d("TAG", "MapScreenData: $dataAllRestaurants")

    dataAllRestaurants?.data?.gyms?.last()?.location?.coordinates?.get(1)
    val cameraPositionset = LatLng(dataAllRestaurants?.data?.gyms?.last()?.location?.coordinates?.get(1)?:28.4744,
        dataAllRestaurants?.data?.gyms?.last()?.location?.coordinates?.get(0)?:77.5040)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(cameraPositionset, 12f)
    }

    var uiSettings by remember {
        mutableStateOf(MapUiSettings(zoomControlsEnabled = true))
    }
    var properties by remember {
        mutableStateOf(MapProperties(mapType = MapType.NORMAL))
    }

    /*val restaurantLocations = listOf(RestaurantData("Restaurant A", LatLng(28.4744, 77.5040)),
        RestaurantData("Restaurant B", LatLng(28.6285, 77.3769)),
        RestaurantData("Restaurant C", LatLng( 28.5860, 77.3240)))*/


    GoogleMap(modifier = Modifier
        .background(color = Color.White, shape = RoundedCornerShape(12.dp))
        .padding(start = 8.dp, end = 8.dp, bottom = 8.dp)
        .fillMaxSize() ,
        cameraPositionState = cameraPositionState,
        properties = properties,
        uiSettings = uiSettings) {

        val context = LocalContext.current
        dataAllRestaurants?.data?.gyms?.forEach { restaurant ->
            Log.d("TAG", "MapScreen: Ratg ${restaurant}")
            MarkerInfoWindow(
                state = MarkerState(position = LatLng(restaurant?.location?.coordinates?.get(1)?:28.6143677,restaurant?.location?.coordinates?.get(0)?:77.38681369999999)),
                icon = BitmapDescriptorFactory.fromResource(R.drawable.marker_seco)) {//location_search_pin
                Column(modifier = Modifier
                    .width(270.dp)
                    .border(BorderStroke(1.dp, Color.White), RoundedCornerShape(10))
                    .clip(RoundedCornerShape(12))
                    .background(Color.White)
                    .clickable {
                        (context as OrderFoodActivity).restaurantPackageId =
                            restaurant?._id.toString()
                        (context as OrderFoodActivity).selectedIdSupplement =
                            restaurant?._id.toString()
                        (context as OrderFoodActivity).distance =
                            restaurant?.distanceInKm.toString() ?: "0"
                        navHostController.navigate("gym_details")
                    }
                    .padding(8.dp)) {
                    Column(modifier = Modifier
                        .padding(start = 8.dp)
                        .clickable {
                            (context as OrderFoodActivity).restaurantPackageId =
                                restaurant?._id.toString()
                            (context as OrderFoodActivity).selectedIdSupplement =
                                restaurant?._id.toString()
                            (context as OrderFoodActivity).distance =
                                restaurant?.distanceInKm.toString() ?: "0"
                            navHostController.navigate("gym_details")
                        }) {
                        Text(
                            text = restaurant?.name ?: "",
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            fontSize = 16.sp,
                            color = Color.Black,
                            modifier = Modifier.padding(end = 8.dp))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = restaurant?.addressDetails?.address ?: "",
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            fontSize = 12.sp,
                            color = Color(0xFF9D9D9D),
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }
                }

            }
        }
    }
}

@Composable
fun MapScreen(dataAllRestaurants: GymCategoryWiseResponse?,navHostController: NavHostController) {
    var selectedRestaurant by remember { mutableStateOf<GymCategoryWiseResponse.Data.Gym?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        // Google Map
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(LatLng(28.6143677, 77.38681369999999), 12f)
            }
        ) {
            dataAllRestaurants?.data?.gyms?.forEach { restaurant ->
                val lat = restaurant?.location?.coordinates?.get(1) ?: 28.6143677
                val lng = restaurant?.location?.coordinates?.get(0) ?: 77.38681369999999

                Marker(
                    state = MarkerState(position = LatLng(lat, lng)),
                    icon = BitmapDescriptorFactory.fromResource(R.drawable.marker_seco),
                    onClick = {
                        selectedRestaurant = restaurant
                        true
                    }
                )
            }
        }
        val context = LocalContext.current

        // 🛠 Clickable Info Box - Displayed ABOVE the Map
        selectedRestaurant?.let { restaurant ->
           /* Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x80000000)) // Semi-transparent background
                    .clickable { selectedRestaurant = null } // Dismiss on outside click
            ) {*/
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .width(270.dp)
                        .border(BorderStroke(1.dp, Color.White), RoundedCornerShape(10))
                        .clip(RoundedCornerShape(12))
                        .background(Color.White)
                        .clickable {
                            (context as OrderFoodActivity).apply {
                                restaurantPackageId = restaurant._id.toString()
                                selectedIdSupplement = restaurant._id.toString()
                                distance = restaurant.distanceInKm.toString() ?: "0"
                            }
                            navHostController.navigate("gym_details")
                        }
                        .padding(12.dp)
                ) {
                    Text(
                        text = restaurant.name ?: "",
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 16.sp,
                        color = Color.Black,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = restaurant.addressDetails?.address ?: "",
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 12.sp,
                        color = Color(0xFF9D9D9D),
                        modifier = Modifier.padding(end = 8.dp)
                    )
              //  }
            }
        }
    }
}


fun homeAllRestaurantApigf(viewModel: GymViewModel, context: Context) {
    if (viewModel.checkInternetConnection()) {
        viewModel.gymCategoryWise(SharedPreference.get(context).accessToken, (context as OrderFoodActivity).supplementIDCategories,BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString(),"")
    }
}