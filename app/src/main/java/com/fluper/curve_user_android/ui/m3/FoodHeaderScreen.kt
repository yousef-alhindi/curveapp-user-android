package com.fluper.curve_user_android.ui.m3

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.drawable.ColorDrawable
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.Divider
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.GpsDialogBinding
import com.fluper.curve_user_android.ui.home.LocationSearchActivity
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodScreenDuplicate1
import com.fluper.curve_user_android.ui.m10.GroceryMainScreen
import com.fluper.curve_user_android.ui.m5.FoodPackageMainScreens
import com.fluper.curve_user_android.ui.m7.SupplementMainScreen1
import com.fluper.curve_user_android.ui.m7.SupplementsMainScreen
import com.fluper.curve_user_android.ui.m8.GymPackageMainScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.getAddress
import com.fluper.curve_user_android.util.isGPSEnabled
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun FoodHeaderScreen(viewModel: M1ViewModel,context: Activity,location:String?,navController: NavHostController,selectedTab:String,
                     foodPackageViewModel: FoodPackageViewModel,supplementsViewModel: SupplementsViewModel,gymViewModel: GymViewModel) {
    Column(modifier = Modifier
        .background(color = Color.White)
        .padding(top = 50.dp)) {
        CustomTopAppBar(viewModel,context,location,navController,foodPackageViewModel,selectedTab,supplementsViewModel,gymViewModel)
        CustomTabs(viewModel,navController,selectedTab,foodPackageViewModel,supplementsViewModel,gymViewModel)
    }
}

@Composable
fun CustomTopAppBar(model: M1ViewModel,context: Context,location: String?,navController: NavHostController,foodPackageViewModel: FoodPackageViewModel,selectedTab:String,supplementsViewModel: SupplementsViewModel,gymViewModel: GymViewModel) {
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val cartData by model.getCartData.observeAsState()
    LaunchedEffect(key1 = Unit) {
        model.getCartData(SharedPreference.get(context).accessToken)
    }
    requestLocationUpdates(context) {
        model.lat.value = it.latitude
        model.lng.value = it.longitude
    }



    TopAppBar(
        modifier = Modifier,
        backgroundColor = Color.White,
        elevation = 4.dp) {
        Row(modifier = Modifier
            .fillMaxHeight()
            .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically)
        {
            imageView(image = R.drawable.back_btn,
                modifier1 = Modifier.clickable { foodPackageViewModel.caloricIntake.value=""
                    foodPackageViewModel.goalKey.value=""
                    backDispatcher?.onBackPressed()
                })
            imageView(image = R.drawable.location_search_pin)
            LocationDropdown(location,context)
            Spacer(modifier = Modifier.weight(1f))

            if(cartData?.data?.size?:0>0){
                imageView(
                    image = R.drawable.cart_with_dot,
                    modifier1 = Modifier.clickable {
                        val tab =foodPackageViewModel.selectedTabIndexValue.value
                        Log.d("TAG", "CustomTopAppBar Tab:$tab")
                        if(SharedPreference.get(context).isLogin) {
                            if(selectedTab.equals("3")){
                                if(tab.equals(0)) {
                                    foodPackageViewModel.typeFrom.value="package"
                                    navController.navigate("package_items_added")
                                }else{
                                    navController.navigate("admin_package_items_added")
                                }
                            }else if(selectedTab.equals("2")){
                                foodPackageViewModel.typeFrom.value="gym"
                                navController.navigate("gym_items_added")
                            }
                            else if(selectedTab.equals("1")){
                                Log.d("TAG", "CustomTopAppBar:supplements")
                                navController.navigate("supplements_items_added_list_screen")
                            }
                            else {
                                navController.navigate("items_added_list")
                            }
                         //   navController.navigate("items_added_list")
                        }else{
                            showToastC(context,"Please Login")
                        }
                    })
            }else{
                imageView(
                    image = R.drawable.cart,
                    modifier1 = Modifier.clickable {
                        if(SharedPreference.get(context).isLogin) {
                            navController.navigate("items_added_list")
                        }else{
                            showToastC(context,"Please Login")
                        }
                    })
            }
            horizontalSpacer(16)
            imageView(
                image = R.drawable.notification_1,
                modifier1 = Modifier.clickable { backDispatcher?.onBackPressed() })
            horizontalSpacer(10)

        }
    }
}

@Composable
fun imageView(image: Int, modifier1: Modifier = Modifier) {
    Image(
        painter = painterResource(id = image),
        contentDescription = null,
        modifier = modifier1
    )
}

@Composable
fun horizontalSpacer(value: Int) {
    Spacer(modifier = Modifier.width(value.dp))
}

@Composable
fun LocationDropdown(location: String?, context: Context) {
    var expanded by remember { mutableStateOf(false) }
    val locations = listOf("XYZ Street, Dubai", "ABC Road, Dubai", "MNO Lane, Dubai")
    var selectedIndex by remember { mutableStateOf(0) }

    val locationAddress =getAddress(BottomNavigationActivity.lat ?: 0.0, BottomNavigationActivity.lng ?: 0.0, context as Activity).toString()

    Box(modifier = Modifier.clickable {
            val intent = Intent(context, LocationSearchActivity::class.java)
            context.startActivity(intent) },
        contentAlignment = Alignment.Center)
    {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = if ((locationAddress?.length ?: 0) > 18) "${
                    locationAddress?.substring(0, 18)
                }... " else locationAddress ?: "",
                modifier = Modifier
                    .background(Color.Transparent)
                    .padding(8.dp),
                color = Color.Black,
                textAlign = TextAlign.Center)
            Image(painter = painterResource(id = R.drawable.dropdown),
                contentDescription = "",
                modifier = Modifier.padding(start = 5.dp))
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            locations.forEachIndexed { index, location ->
                DropdownMenuItem(onClick = {
                    selectedIndex = index
                    expanded = false
                }) {
                    Text(text = location)
                }
            }
        }
    }
}

@Composable
fun requestLocationUpdates(context: Context,onFetch: (com.google.android.gms.maps.model.LatLng) -> Unit) {
    if (isGPSEnabled(context)) {
        val fusedLocationClient: FusedLocationProviderClient =
            LocationServices.getFusedLocationProviderClient(LocalContext.current)
        if (ActivityCompat.checkSelfPermission(context,
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                context as Activity,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION),
                111
            )
        }
        fusedLocationClient.lastLocation
            .addOnSuccessListener { location: android.location.Location? ->
                onFetch(
                    com.google.android.gms.maps.model.LatLng(
                        location?.latitude ?: 0.0,
                        location?.longitude ?: 0.0
                    )
                )

                // Got last known location. In some rare situations this can be null.
                // You can use location here
            }

        // Set up location updates
        // Use fusedLocationClient.requestLocationUpdates() to continuously get location updates
    } else {
        showGPSDialog(context)
    }
}

fun showGPSDialog(context: Context?) {
    val binding = GpsDialogBinding.inflate(LayoutInflater.from(context))
    val mBuilder = AlertDialog.Builder(context)
        .setView(binding.root)
        .create()
    mBuilder.window?.setBackgroundDrawable(ColorDrawable(android.graphics.Color.TRANSPARENT))
    mBuilder.setCancelable(false)
    mBuilder.show()
    binding.mCancel.setOnClickListener {
        mBuilder.dismiss()
    }
    binding.mSetting.setOnClickListener {
        mBuilder.dismiss()
        context?.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
    }
}


@Composable
fun CustomTabs(
    viewModel: M1ViewModel,
    navController: NavHostController,
    selectedTab: String,
    foodPackageViewModel: FoodPackageViewModel,
    supplementsViewModel: SupplementsViewModel,
    gymViewModel: GymViewModel) {
    val context = LocalContext.current
    val tabTitles = listOf(
        stringResource(R.string.order_food),
        stringResource(R.string.supplements),
        stringResource(R.string.gym_package),
        stringResource(R.string.food_package),
    )

    var selectedPos by remember { mutableStateOf(selectedTab.toInt().coerceIn(0, tabTitles.lastIndex)) }
    val listState = rememberLazyListState()

    LaunchedEffect(selectedPos) {
        listState.animateScrollToItem(selectedPos.coerceIn(0, tabTitles.lastIndex))
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 10.dp)
    ) {
        LazyRow(
            state = listState,
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(tabTitles.size) { pos ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = tabTitles[pos],
                        modifier = Modifier
                            .padding(vertical = 15.dp)
                            .clickable {
                                selectedPos = pos.coerceIn(0, tabTitles.lastIndex)
                                viewModel.selectedTypeValue.value = selectedPos
                            },
                        color = if (selectedPos == pos) Color(0XFF333333) else Color(0XFF333333).copy(
                            alpha = 0.3f
                        ),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                    )
                    if (selectedPos == pos) {
                        HorizontalDivider(
                            modifier = Modifier.width(93.dp),
                            thickness = 2.dp,
                            color = Color(0XFF33BD8C)
                        )
                    }
                }
            }
        }
        lineView(modifier1 = Modifier.align(Alignment.BottomCenter), 1.dp)
    }

    // Content below tabs
    when (selectedPos) {
        0 -> OrderFoodScreenDuplicate1(viewModel, context as Activity, navController)
        1 -> SupplementMainScreen1(supplementsViewModel, navController)
        2 -> GymPackageMainScreen(gymViewModel, navController)
        3 -> FoodPackageMainScreens(foodPackageViewModel, navController)
        4 -> GroceryMainScreen(viewModel = gymViewModel, navHostController = navController)
    }
}



@Composable
fun IsHomeScreenInBackStack1(navController: NavController): Boolean {
    return navController.backQueue.any { it.destination.route == "food_screen" }
}

@Composable
fun lineView(modifier1: Modifier, thickness: Dp) {
    Divider(
        color = Color.LightGray,
        thickness = thickness,
        modifier = modifier1.fillMaxWidth()
    )
}


