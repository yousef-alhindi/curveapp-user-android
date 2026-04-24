package com.fluper.curve_user_android.ui.registration.ui.login

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.AutocompletePrediction
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.ApiInterface
import com.fluper.curve_user_android.util.RetrofitClient.placesService
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Locale

class MigrateLocationActivity : ComponentActivity(), OnMapReadyCallback {
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        setContent {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                window.insetsController?.setSystemBarsAppearance(
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
            } else {
                @Suppress("DEPRECATION") window.decorView.systemUiVisibility =
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            }

            window.statusBarColor = ContextCompat.getColor(this, R.color.hhhh)
            Box(modifier = Modifier
                    .fillMaxSize()
                    .zIndex(2f), contentAlignment = Alignment.Center) {
                Image(painter = painterResource(id = R.drawable.locationn),
                    contentDescription = "",
                    modifier = Modifier.size(50.dp))
            }

            val navController = rememberNavController()
            MyAppNav(context = this, navController = navController)
        }
    }

    override fun onMapReady(p0: GoogleMap) {

    }

    @Composable
    fun MyAppNav(context: Activity, navController: NavHostController
    ) {
        NavHost(navController = navController, startDestination = "full") {
            composable("full") {
                MapScreen(navController)
            }

        }
    }

    @Composable
    fun MapScreen(navController: NavHostController) {
        var myLatLng by remember { mutableStateOf(LatLng(0.0, 0.0)) }
        var currentLat by remember { mutableStateOf(LatLng(0.0, 0.0)) }
        var currentAddress by remember { mutableStateOf("") }
        var city by remember { mutableStateOf("") }

        val cameraPositionState = rememberCameraPositionState {
            position = CameraPosition.fromLatLngZoom((myLatLng), 10f)
        }

        LaunchedEffect(Unit) {
            if (ActivityCompat.checkSelfPermission(
                    this@MigrateLocationActivity,
                    Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    location?.let {
                        // Update current location and move camera
                        myLatLng = LatLng(it.latitude, it.longitude)
                        currentLat = LatLng(it.latitude, it.longitude)
                        cameraPositionState.position =
                            CameraPosition.fromLatLngZoom(currentLat, 18f)

                    }
                }
            }
        }


        LaunchedEffect(cameraPositionState.isMoving) {
            snapshotFlow { cameraPositionState.position.target }.collect { newPosition ->
                myLatLng = newPosition
                if (getAddressFromLatLngMigrate(
                        this@MigrateLocationActivity,
                        myLatLng.latitude,
                        myLatLng.longitude).toString().contains("city")) {
                    currentAddress = getAddressFromLatLngMigrate(
                        this@MigrateLocationActivity,
                        myLatLng.latitude,
                        myLatLng.longitude).split("city")[1]
                    city = getAddressFromLatLngMigrate(
                        this@MigrateLocationActivity,
                        myLatLng.latitude,
                        myLatLng.longitude).split("city")[0]
                }
                // Show a toast with the new position

            }
        }
        val context = LocalContext.current

        BackHandler {
            navController.popBackStack()
        }

        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .zIndex(2f)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .background(Color(0xFFF7F7F7))) {

                    Image(painter = painterResource(id = R.drawable.back_btn),
                        contentDescription = "",
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .clickable { this@MigrateLocationActivity.finish() }
                            .padding(start = 16.dp))

                    Text(
                        text = stringResource(R.string.location),
                        color = colorResource(id = R.color.text_black),
                        fontSize = 14.sp,
                        maxLines = 1,
                        textAlign = TextAlign.Center,
                        overflow = TextOverflow.Ellipsis,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                        modifier = Modifier
                            .align(Alignment.Center)

                            .fillMaxWidth()
                            .wrapContentHeight())
                }

                Box(modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF7F7F7))) {
                    PlacesAutocompleteTextFieldMigrate(placesService) { lat, lng ->
                        myLatLng = LatLng(lat, lng)
                        cameraPositionState.position = CameraPosition.fromLatLngZoom(myLatLng, 18f)
                    }
                }

                TabRowDefaults.Divider(
                    color = Color(0xFFF7F7F7), thickness = 1.dp, modifier = Modifier.fillMaxWidth())
            }
            GoogleMap(
                modifier = Modifier.matchParentSize(), cameraPositionState = cameraPositionState

            ) {

            }

            Box(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.align(Alignment.BottomCenter)) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Box(modifier = Modifier

                            .align(Alignment.CenterEnd)
                            .padding(end = 16.dp)
                            .clickable {
                                cameraPositionState.position =
                                    CameraPosition.fromLatLngZoom(currentLat, 18f)
                            }
                            .background(
                                color = Color.White, shape = RoundedCornerShape(10.dp))
                            .padding(15.dp)
                            .zIndex(2f)) {
                            Image(
                                painter = painterResource(id = R.drawable.navigation),
                                contentDescription = "")
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))

                    Card(modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White),
                        shape = RoundedCornerShape(20.dp),
                        elevation = 6.dp) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = stringResource(R.string.your_location),
                                fontSize = 16.sp,
                                color = Color.Black,
                                modifier = Modifier.padding(bottom = 4.dp),
                                fontFamily = FontFamily(Font((R.font.montserrat_bold))))

                            Row(verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()) {
                                Image(
                                    painter = painterResource(id = R.drawable.location_search_pin),
                                    contentDescription = "",
                                    modifier = Modifier.padding(end = 5.dp))
                                Text(
                                    text = city,
                                    fontSize = 14.sp,
                                    color = Color(0XFF333333),
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))

                                Spacer(modifier = Modifier.weight(1f))

                                /*Text(
                                    text = "Change",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    fontSize = 12.sp,
                                    modifier = Modifier
                                        .background(
                                            color = Color(0xffDAF3EA), shape = CircleShape)
                                        .padding(vertical = 12.dp, horizontal = 20.dp))*/
                            }
                            Text(
                                text = currentAddress,
                                fontSize = 12.sp,
                                color = Color(0XFF9D9D9D),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                modifier = Modifier.padding(bottom = 16.dp, top = 8.dp))


                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = {
                                    BottomNavigationActivity.lat = myLatLng.latitude
                                    BottomNavigationActivity.lng = myLatLng.longitude
                                    navController.navigate("edit_address")
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = Color(
                                        0xFF33BD8C))
                            ) {
                                Text(
                                    stringResource(R.string.confirm_location),
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                            }
                        }
                    }
                }
            }
        }
    }

    suspend fun getAddressFromLatLng(context: android.content.Context,
                                     latitude: Double,
                                     longitude: Double
    ): String {
        return withContext(Dispatchers.IO) {
            try {
                val geocoder = Geocoder(context, Locale.getDefault())
                val addresses: MutableList<Address>? =
                    geocoder.getFromLocation(latitude, longitude, 1)
                if (addresses?.isNotEmpty() == true) {
                    val address: Address = addresses[0]
                    val city = address.locality ?: ""
                    val addressLines =
                        (0..address.maxAddressLineIndex).map { address.getAddressLine(it) }
                    "$city city ${addressLines.joinToString(separator = "\n")}"
                } else {
                    context.getString(R.string.address_not_found)
                }
            } catch (e: Exception) {
                return@withContext ""
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlacesAutocompleteTextFieldMigrate(placesService: ApiInterface,
                                selectedLocation: (Double, Double) -> Unit
) {
    val apiKey = "AIzaSyDArJiWk0n8FTou8_czStx6cr9mTv0M28E"

    Column {
        var query by remember { mutableStateOf("") }
        var suggestions by remember { mutableStateOf<List<AutocompletePrediction>>(listOf()) }
        val coroutineScope = rememberCoroutineScope()
        androidx.compose.material3.TextField(value = query, onValueChange = {
            query = it
            // Added length check to reduce API hits
            coroutineScope.launch {
                try {
                    val response = placesService.autocompletePlaces(query, apiKey)
                    suggestions = response.predictions

                } catch (e: Exception) {
                    // Handle exceptions like network issues here
                    Log.e(
                        "AutocompleteError", "Failed to fetch places: ${e.localizedMessage}")
                }
            }

        }, leadingIcon = {
            androidx.compose.material3.Icon(
                Icons.Filled.Search, contentDescription = "Search Icon", tint = Color.Gray)
        },

            label = {
                androidx.compose.material3.Text(
                    stringResource(R.string.search_location),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)))
            }, placeholder = {
                androidx.compose.material3.Text(
                    "", fontSize = 12.sp, fontFamily = FontFamily(Font(R.font.montserrat_regular)))
            }, singleLine = true, modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFFF0F0F0), shape = RoundedCornerShape(8.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                cursorColor = Color.Black,
                focusedLeadingIconColor = Color.Gray,
                focusedTextColor = Color.Black,
                unfocusedPlaceholderColor = Color.Gray,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent

            ))
        var lat = 0.0
        var lng = 0.0
        AnimatedVisibility(visible = suggestions.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .background(Color(0XFFFFFFFF), shape = RoundedCornerShape(0.dp))
                    .fillMaxWidth()
                    .zIndex(2f)
                    .padding(vertical = 10.dp)) {

                LazyColumn {
                    items(suggestions) { suggestion ->
                        Spacer(modifier = Modifier.height(10.dp))

                        androidx.compose.material3.Text(suggestion.description,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            color = Color.Black,
                            fontSize = 14.sp,
                            modifier = Modifier
                                .padding(horizontal = 10.dp)
                                .clickable {
                                    query = suggestion.description
                                    var placeId = suggestion.place_id
                                    coroutineScope.launch {
                                        val response =
                                            placesService.getPlaceDetails(placeId, apiKey)
                                        lat = response.result?.geometry?.location?.lat ?: 0.0
                                        lng = response.result?.geometry?.location?.lng ?: 0.0

                                        /*  BottomNavigationActivity.lat = lat
                                        BottomNavigationActivity.lng = lng*/

                                        Log.d(
                                            "TAG",
                                            "PlacesAutocompleteTextField: location $lat, $lng, $query")
                                        suggestions = listOf()

                                        selectedLocation(lat, lng)
                                    }
                                })
                    }
                }
            }
        }
    }

}

@Composable
fun ChangeLocationScreenMigrate(context: Activity,navController: NavHostController,viewModel: M1ViewModel,bottom:String) {
    val context = LocalContext.current
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    BackHandler {
        navController.popBackStack()
    }

    Box(modifier = Modifier
        .fillMaxSize()
        .zIndex(2f), contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(id = R.drawable.locationn),
            contentDescription = "",
            modifier = Modifier.size(50.dp)
        )
    }

    val myLatLng = remember { mutableStateOf(LatLng(0.0, 0.0)) }
    val currentLat = remember { mutableStateOf(LatLng(0.0, 0.0)) }
    val currentAddress = remember { mutableStateOf("") }
    val city = remember { mutableStateOf("") }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(myLatLng.value, 10f)
    }

    val addressUpdate by viewModel.addressFrom

    if(addressUpdate.equals("new")){
        LaunchedEffect(Unit) {
            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    location?.let {
                        myLatLng.value = LatLng(it.latitude, it.longitude)
                        currentLat.value = LatLng(it.latitude, it.longitude)
                        cameraPositionState.position =
                            CameraPosition.fromLatLngZoom(currentLat.value, 18f)
                    }
                }
            }
        }
    }else{
        val myLocation = if (context is OrderFoodActivity) (context as OrderFoodActivity).myLastLocation else (context as BottomNavigationActivity).myLastLocation
        if (myLocation!=null){
            LaunchedEffect(Unit) {
                myLatLng.value =myLocation
                currentLat.value = myLatLng.value
                cameraPositionState.position =
                    CameraPosition.fromLatLngZoom(currentLat.value, 18f)
            }
        }
        else {
            LaunchedEffect(Unit) {
                if (ActivityCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                    fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                        location?.let {
                            myLatLng.value = LatLng(it.latitude, it.longitude)
                            currentLat.value = LatLng(it.latitude, it.longitude)
                            cameraPositionState.position =
                                CameraPosition.fromLatLngZoom(currentLat.value, 18f)
                        }
                    }
                }
            }
        }
    }

    LaunchedEffect(cameraPositionState.isMoving) {
        snapshotFlow { cameraPositionState.position.target }.collect { newPosition ->
            myLatLng.value = newPosition
            val addressString = getAddressFromLatLngMigrate(context, myLatLng.value.latitude, myLatLng.value.longitude)
            if (addressString.contains("city")) {
                currentAddress.value = addressString.split("city")[1]
                city.value = addressString.split("city")[0]
            }
        }
    }

    var dpValue: Dp?=null
    if(bottom.isNotEmpty()){
        dpValue=44.dp
    }else{
        dpValue=0.dp
    }

    Box(modifier = Modifier
        .fillMaxSize()
        .padding(top = dpValue)) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .zIndex(2f)) {
                TopAppBar(title = {
                    Text(
                        text = stringResource(R.string.location),
                        color = colorResource(id = R.color.text_black),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                }, navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.back_btn),
                            contentDescription = null)
                    }
                }, backgroundColor = Color(0xFFF7F7F7), elevation = 0.dp)

                PlacesAutocompleteTextFieldMigrate(placesService) { lat, lng ->
                    myLatLng.value = LatLng(lat, lng)
                    cameraPositionState.position =
                        CameraPosition.fromLatLngZoom(myLatLng.value, 18f)
                }
            }

            GoogleMap(
                modifier = Modifier.matchParentSize(), cameraPositionState = cameraPositionState)

            Column(modifier = Modifier.align(Alignment.BottomCenter)) {

                Box(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 16.dp)
                            .clickable {
                                cameraPositionState.position = CameraPosition.fromLatLngZoom(currentLat.value, 18f)
                            }
                            .background(
                                color = Color.White, shape = RoundedCornerShape(10.dp))
                            .padding(15.dp)
                            .zIndex(2f)) {
                        Image(
                            painter = painterResource(id = R.drawable.navigation),
                            contentDescription = ""
                        )
                    }
                }


                Card(modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    elevation = 6.dp) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = stringResource(R.string.your_location),
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()) {

                            Image(
                                painter = painterResource(id = R.drawable.location_search_pin),
                                contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = city.value,
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                            Spacer(modifier = Modifier.weight(1f))
                        }

                        Text(
                            text = currentAddress.value,
                            fontSize = 12.sp,
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            modifier = Modifier.padding(top = 8.dp))

                        Spacer(modifier = Modifier.height(8.dp))


                        Button(
                            onClick = {
                                if (context is OrderFoodActivity) (context as OrderFoodActivity).myLastLocation=myLatLng.value else (context as BottomNavigationActivity).myLastLocation=myLatLng.value
                                viewModel.savedAddress.value = currentAddress.value
                                SharedPreference.get(context).addressDetailsMigrate = currentAddress.value
                                SharedPreference.get(context).migrateLatitude = myLatLng.value.latitude.toString()
                                SharedPreference.get(context).migrateLLong = myLatLng.value.longitude.toString()
                                navController.navigate("edit_address_migrate")
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color(
                                    0xFF33BD8C))
                        ) {
                            Text(
                                stringResource(R.string.confirm_location),
                                color = Color.White,
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                        }
                    }
                }
            }
        }

}

suspend fun getAddressFromLatLngMigrate(context: android.content.Context, latitude: Double, longitude: Double): String {
    return withContext(Dispatchers.IO) {
        try {
            val geocoder = Geocoder(context, Locale.getDefault())
            val addresses: List<Address>? = geocoder.getFromLocation(latitude, longitude, 1)
            if (addresses?.isNotEmpty() == true) {
                val address = addresses[0]
                val city = address.locality ?: ""
                val addressLines = (0..address.maxAddressLineIndex).joinToString("\n") {
                    address.getAddressLine(it)
                }
                "$city city $addressLines"
            } else {
                context.getString(R.string.address_not_found)
            }
        } catch (e: Exception) {
            ""
        }
    }
}
