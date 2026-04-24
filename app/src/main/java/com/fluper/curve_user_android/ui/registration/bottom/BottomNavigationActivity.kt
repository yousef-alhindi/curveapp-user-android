package com.fluper.curve_user_android.ui.registration.bottom

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Looper
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.OnBackPressedDispatcherOwner
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.GpsDialogBinding
import com.fluper.curve_user_android.ui.home.AccountScreenProfile
import com.fluper.curve_user_android.ui.home.DefaultPreview
import com.fluper.curve_user_android.ui.m4.ChatScreen
import com.fluper.curve_user_android.ui.m4.CheckChatActivity
import com.fluper.curve_user_android.ui.m4.EditAddressScreen
import com.fluper.curve_user_android.ui.m4.EditAddressScreenMigrate
import com.fluper.curve_user_android.ui.m4.NavigateMapTrackOrder
import com.fluper.curve_user_android.ui.m4.OrderDetailScreen
import com.fluper.curve_user_android.ui.m4.RateOrderScreen
import com.fluper.curve_user_android.ui.m4.SavedAddressLocationScreen
import com.fluper.curve_user_android.ui.m4.TrackOrder
import com.fluper.curve_user_android.ui.m5.PackageCartScreen
import com.fluper.curve_user_android.ui.m5.PackageDetailScreen
import com.fluper.curve_user_android.ui.m6.AdminPackageCartScreen
import com.fluper.curve_user_android.ui.m6.AdminViewAllRestaurants
import com.fluper.curve_user_android.ui.m6.MigratePackage
import com.fluper.curve_user_android.ui.m6.MyPackageScree
import com.fluper.curve_user_android.ui.m6.PackageDetailsViewOrder
import com.fluper.curve_user_android.ui.m6.PackageEditCalender
import com.fluper.curve_user_android.ui.m6.PackagePaymentScreen
import com.fluper.curve_user_android.ui.m6.PackageRateOrders
import com.fluper.curve_user_android.ui.m6.PackageRestaurantsRateOrders
import com.fluper.curve_user_android.ui.m6.PaymentMethodScreen
import com.fluper.curve_user_android.ui.m6.ViewPackageRateOrders
import com.fluper.curve_user_android.ui.m7.MyFavouritesScreen
import com.fluper.curve_user_android.ui.m8.GymCartScreen
import com.fluper.curve_user_android.ui.m8.GymDetailScreen
import com.fluper.curve_user_android.ui.m8.GymRateOrderScreen
import com.fluper.curve_user_android.ui.m8.SupplementsOrderDetailScreen
import com.fluper.curve_user_android.ui.m8.SupplementsRateOrderScreen
import com.fluper.curve_user_android.ui.recentsearch.SearchRestorentScreen
import com.fluper.curve_user_android.ui.registration.ui.login.ChangeLocationScreen
import com.fluper.curve_user_android.ui.registration.ui.login.ChangeLocationScreenMigrate
import com.fluper.curve_user_android.ui.registration.ui.login.MigrateLocationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.LatLng
import com.fluper.curve_user_android.util.getAddress
import com.fluper.curve_user_android.util.isGPSEnabled
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.systemBars
import androidx.compose.ui.unit.dp
import kotlin.math.max

class BottomNavigationActivity : ComponentActivity() {
    private var pressedTime: Long = 0
    private val viewModel: M1ViewModel by viewModels()
    private val foodViewModel: FoodPackageViewModel by viewModels()
    private val supplementsViewModel: SupplementsViewModel by viewModels()
    private val gymViewModel: GymViewModel by viewModels()
    var restaurantPackageId = ""
    var myLastLocation: LatLng? = null

    companion object {
        var lat = 0.0
        var lng = 0.0
    }

    fun setStatusBarColor() {
        window.statusBarColor = Color.Gray.toArgb()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
    }

    fun setStatusBarColorNormal() {
        window.statusBarColor = Color.White.toArgb()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(512, 512)
        SharedPreference.get(this).isAppInstalled = true
        setContent {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
            ) {
                UserProfileScreen()
            }
        }
        initControl()
        viewModel.progress.observe(this) {
            if (it) {
                CustomLoader.showLoader(this)
            } else {
                CustomLoader.hideLoader()
            }
        }

        viewModel.mError.observe(this) {
            showToast(it)
            if (it.equals(getString(R.string.session_expired_please_login_again))) {
                startActivity(Intent(this, NumberLoginActivity::class.java))
                finish()
            }
        }
    }

    private fun initControl() {
        if (NetworkUtil.isConnectionAvailable(this)) {
            viewModel.hitBannerAPI(SharedPreference.get(this).accessToken)
            viewModel.progress.value = true
        }
    }

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    @Preview(showBackground = true)
    @Composable
    fun UserProfileScreen(boolean: Boolean? = true) {
        val items = listOf(
            NavigationItem.Home,
            NavigationItem.Package,
            /* NavigationItem.Search,*/
            NavigationItem.Orders,
            NavigationItem.Account
        )

        val navController = rememberNavController()

        Scaffold(bottomBar = {
            Log.d("TAG", "UserProfileScreen: ${SharedPreference.get(this).userID}")
            if (viewModel.showBottomBar.value) {
                BottomNavigationBar(items, navController)
            }
        })
        {
            NavigationHost(navController)
        }

    }

    @Composable
    fun BottomNavigationBar(items: List<NavigationItem>, navController: NavHostController) {
        Column {
            BottomNavigation(backgroundColor = Color.White, contentColor = Color.Black) {
                val currentRoute = currentRoute(navController)
                items.forEach { item ->
                    BottomNavigationItem(
                        modifier = Modifier.padding(bottom = max( WindowInsets.systemBars .asPaddingValues() .calculateBottomPadding(), 16.dp )),
                        icon = {
                            Image(
                                painter = painterResource(id = if (currentRoute == item.route) item.selectedIcon else item.icon),
                                contentDescription = stringResource(id = item.titleRes),
                            )
                        },
                        label = {
                            Text(
                                stringResource(id = item.titleRes),
                                fontSize = 10.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                color = if (currentRoute == item.route) Color(0XFF33BD8C) else Color(
                                    0XFF9D9D9D
                                )
                            )
                        },
                        selected = currentRoute == item.route,
                        onClick = {
                            if (currentRoute != item.route) {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId)
                                    launchSingleTop = true
                                }
                            }
                        },
                        alwaysShowLabel = true,
                        selectedContentColor = Color(0XFF33BD8C),//MaterialTheme.colorScheme.primary,
                        unselectedContentColor = Color(0XFF9D9D9D)// Color.Gray
                    )
                }
            }
        }
    }

    @Composable
    fun NavigationHost(navController: NavHostController) {
//        else if(intent.hasExtra("typeNavPackage")) NavigationItem.Package.route
        Log.d(
            "TAG",
            "NavigationHost:SelectedItem ${intent.hasExtra("typeNav")},${intent.hasExtra("typeNavPackage")}"
        )
        val startDestination = when {
            intent.hasExtra("typeNav") -> NavigationItem.Orders.route
            intent.hasExtra("typeNavPackage") -> NavigationItem.Package.route
            else -> NavigationItem.Home.route
        }

        NavHost(navController, startDestination = startDestination) {
            composable(NavigationItem.Home.route) {
                viewModel.showBottomBar.value = true
                window.setFlags(512, 512)
                val extras = intent.extras
                val value = extras?.getString("key")
                if (lat != 0.0) {

                    if (extras != null && !intent.hasExtra("typeNav")) {
                        DefaultPreview(
                            foodViewModel,
                            viewModel,
                            this@BottomNavigationActivity,
                            getAddress(
                                lat ?: 0.0,
                                lng ?: 0.0,
                                this@BottomNavigationActivity
                            ).toString(),
                            LatLng(lat, lng)
                        )

                    } else if (extras != null && !intent.hasExtra("typeNavPackage")) {

                        DefaultPreview(
                            foodViewModel,
                            viewModel,
                            this@BottomNavigationActivity,
                            getAddress(
                                lat ?: 0.0, lng ?: 0.0, this@BottomNavigationActivity
                            ).toString(),
                            LatLng(lat, lng)
                        )

                    } else {
                        DefaultPreview(
                            foodViewModel,
                            viewModel,
                            this@BottomNavigationActivity,
                            getAddress(
                                lat ?: 0.0, lng ?: 0.0, this@BottomNavigationActivity
                            ).toString(),
                            LatLng(lat, lng)
                        )
                    }
                } else {
                    var location by remember { mutableStateOf("") }
                    requestLocationUpdates() {
                        location = it
                    }

                    DefaultPreview(
                        foodViewModel,
                        viewModel,
                        this@BottomNavigationActivity,
                        location,
                        LatLng(lat, lng)
                    )

                }
            }
            composable(NavigationItem.Package.route) {
                window.setFlags(0, 0)
                if (!SharedPreference.get(this@BottomNavigationActivity).isLogin) {
                    val intent =
                        Intent(this@BottomNavigationActivity, NumberLoginActivity::class.java)
                    startActivity(intent)
                    finish()
                }

                if (SharedPreference.get(this@BottomNavigationActivity).selectedScreenPackage.equals(
                        "gym"
                    )
                ) {
                    foodViewModel.selectedPackageScreen.value = 1
                }
                MyPackageScree(foodViewModel, navController, viewModel, gymViewModel)
            }
            /* composable(NavigationItem.Search.route) {
                 viewModel.showBottomBar.value = true
                 setStatusBarColorNormal()
                 SearchRestorentScreen(
                     this@BottomNavigationActivity, R.drawable.back_btn)
             }*/
            composable(NavigationItem.Orders.route) {
                window.setFlags(0, 0)
                if (SharedPreference.get(this@BottomNavigationActivity).isLogin) {
                    TrackOrder(viewModel, navController)
                } else {
                    val intent =
                        Intent(this@BottomNavigationActivity, NumberLoginActivity::class.java)
                    startActivity(intent)
                    finish()

                }
            }

            composable("gym_details") {
                viewModel.showBottomBar.value = false
                GymDetailScreen(
                    this@BottomNavigationActivity,
                    navController,
                    foodViewModel,
                    gymViewModel
                )
            }

            composable("package_edit_calendar") {
                PackageEditCalender(navController, foodViewModel)
            }

            composable("migrate_package") {
                viewModel.showBottomBar.value = false
                MigratePackage(navController, foodViewModel, viewModel)
            }

            composable("package_view_orders_details") {
                viewModel.showBottomBar.value = false
                PackageDetailsViewOrder(navController, foodViewModel, viewModel)
            }

            composable("package_cart_screen") {
                viewModel.showBottomBar.value = false
                PackageCartScreen(
                    this@BottomNavigationActivity,
                    navController,
                    foodViewModel,
                    viewModel,
                    "bottom"
                )
            }

            composable("package_details") {
                PackageDetailScreen(
                    this@BottomNavigationActivity,
                    navController,
                    foodViewModel,
                    viewModel
                )
            }

            composable("admin_package_cart_screen") {
                viewModel.showBottomBar.value = false
                AdminPackageCartScreen(
                    this@BottomNavigationActivity,
                    navController,
                    foodViewModel,
                    viewModel, "bottom"
                )
            }

            composable("package_payment_screen") {
                viewModel.showBottomBar.value = false
                PackagePaymentScreen(
                    this@BottomNavigationActivity,
                    navController,
                    foodViewModel,
                    viewModel, "bottom"
                )
            }
            composable("package_payment_method_screen") {
                viewModel.showBottomBar.value = false
                PaymentMethodScreen(this@BottomNavigationActivity, navController, foodViewModel)
            }

            composable("order_details") {
                viewModel.showBottomBar.value = true
                window.setFlags(0, 0)
                OrderDetailScreen(navController, viewModel)
            }

            composable("supplements_order_details") {
                viewModel.showBottomBar.value = true
                window.setFlags(0, 0)
                SupplementsOrderDetailScreen(navController, viewModel)
            }

            composable("gym_rate_order") {
                viewModel.showBottomBar.value = false
                setStatusBarColor()
                GymRateOrderScreen(
                    navController,
                    viewModel,
                    this@BottomNavigationActivity,
                    gymViewModel
                )
            }

            composable("gym_cart_screen") {
                viewModel.showBottomBar.value = false
                GymCartScreen(
                    this@BottomNavigationActivity,
                    navController,
                    foodViewModel,
                    viewModel,
                    "bottom"
                )
            }


            composable("chat_screen") {
                viewModel.showBottomBar.value = false
                ChatScreen(activity = this@BottomNavigationActivity, navController, viewModel)
            }

            composable("track_order_map") {
                NavigateMapTrackOrder(
                    activity = this@BottomNavigationActivity, navController, viewModel
                )
            }

            composable("rate_order") {
                viewModel.showBottomBar.value = false
                setStatusBarColor()
                RateOrderScreen(navController, viewModel, this@BottomNavigationActivity)
            }

            composable("supplement_rate_orders") {
                viewModel.showBottomBar.value = false
                setStatusBarColor()
                SupplementsRateOrderScreen(navController, viewModel, this@BottomNavigationActivity)
            }

            composable("package_rate_orders") {
                viewModel.showBottomBar.value = false
                setStatusBarColor()
                PackageRateOrders(
                    navController,
                    foodViewModel,
                    this@BottomNavigationActivity,
                    viewModel
                )
            }

            composable("package_restaurants_rate_orders") {
                viewModel.showBottomBar.value = false
                setStatusBarColor()
                PackageRestaurantsRateOrders(
                    navController,
                    foodViewModel,
                    this@BottomNavigationActivity,
                    viewModel
                )
            }

            composable("location") {
                ChangeLocationScreen(
                    this@BottomNavigationActivity,
                    navController,
                    viewModel,
                    "bottom"
                )
            }


            composable("location_migrate") {
                ChangeLocationScreenMigrate(
                    this@BottomNavigationActivity,
                    navController,
                    viewModel,
                    "bottom"
                )
            }
            composable("saved_address") {
                viewModel.showBottomBar.value = false
                SavedAddressLocationScreen(
                    this@BottomNavigationActivity,
                    navController,
                    viewModel,
                    foodViewModel,
                    supplementsViewModel,
                    "bottom"
                )
            }
            composable("edit_address") {
                viewModel.showBottomBar.value = false
                EditAddressScreen(this@BottomNavigationActivity, navController, viewModel, "bottom")
            }

            composable("edit_address_migrate") {
                viewModel.showBottomBar.value = false
                EditAddressScreenMigrate(
                    this@BottomNavigationActivity,
                    navController,
                    viewModel,
                    "bottom"
                )
            }

            composable("admin_viewall_restaurant") {
                viewModel.showBottomBar.value = false
                AdminViewAllRestaurants(foodViewModel, navController)
            }

            composable("view_rate_orders") {
                viewModel.showBottomBar.value = false
                ViewPackageRateOrders(
                    navController = navController,
                    foodViewModel = foodViewModel,
                    context = this@BottomNavigationActivity
                )
            }
            composable(NavigationItem.Account.route) {
                viewModel.showBottomBar.value = true
                setStatusBarColorNormal()
                AccountScreenProfile(viewModel, navController)
            }

            composable("favourites_screen") {
                viewModel.showBottomBar.value = false
                MyFavouritesScreen(
                    foodPackageViewModel = foodViewModel, navController = navController,
                    viewModel = viewModel,
                    supplementsViewModel = supplementsViewModel, gymViewModel
                )
            }
        }
        val lifecycleOwner = LocalLifecycleOwner.current
        val onBackPressedDispatcherOwner = lifecycleOwner as? OnBackPressedDispatcherOwner

        val backCallback = remember {
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    exitluncher()
                }
            }
        }

        DisposableEffect(onBackPressedDispatcherOwner) {
            onBackPressedDispatcherOwner?.onBackPressedDispatcher?.addCallback(
                lifecycleOwner, backCallback
            )

            onDispose {
                backCallback.remove()
            }
        }
    }

    @Composable
    fun currentRoute(navController: NavHostController): String? {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        return navBackStackEntry?.destination?.route
    }
    enum class NavigationItem(
        val route: String,
        val icon: Int,
        val titleRes: Int,
        val selectedIcon: Int
    ) {
        Home(
            "home",
            R.drawable.btm_bar_home_inactive,
            R.string.home,
            R.drawable.btm_bar_home_active
        ),
        Package(
            "package",
            R.drawable.btm_bar_package_inactive,
            R.string.package_,
            R.drawable.btm_bar_package_active
        ),
        Orders(
            "orders",
            R.drawable.btm_bar_my_order_inactive,
            R.string.orders,
            R.drawable.btm_bar_my_order_active
        ),
        Account(
            "account",
            R.drawable.btm_bar_account_inactive,
            R.string.account,
            R.drawable.btm_bar_account_active
        )
    }

    @Composable
    fun requestLocationUpdates(onFetch: (String) -> Unit) {
        val context = LocalContext.current
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
        val locationRequest = LocationRequest.create().apply {
            interval = 10000 // 10 seconds
            fastestInterval = 5000 // 5 seconds
            priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        }
        val locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                super.onLocationResult(locationResult)
                val location = locationResult.lastLocation
                val address = getAddress(
                    location?.latitude ?: 0.0,
                    location?.longitude ?: 0.0,
                    context as Activity
                ).toString()
                onFetch(address)
                viewModel.lat.value = location?.latitude ?: 0.0
                viewModel.lng.value = location?.longitude ?: 0.0
                if (lat == 0.0) {
                    lat = location?.latitude ?: 0.0
                    lng = location?.longitude ?: 0.0
                }
                Log.d("TAG", "Location updated: ${location?.latitude}, ${location?.longitude}")
            }
        }

        if (isGPSEnabled(context)) {
            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    context as Activity,
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ),
                    111
                )
            } else {
                // Request location updates
                fusedLocationClient.requestLocationUpdates(
                    locationRequest,
                    locationCallback,
                    Looper.getMainLooper()
                )
            }
        } else {
            showGPSDialog(context)
        }
    }

    private fun exitluncher() {
        if (System.currentTimeMillis() - pressedTime > 2000) {
            showToast("Press again to exit the app")
            pressedTime = System.currentTimeMillis()
            return
        } else moveTaskToBack(true)
    }

    fun showBottom() {
        viewModel.showBottomBar.value = true
    }
}


fun showGPSDialog(context: Context?) {
    val binding = GpsDialogBinding.inflate(LayoutInflater.from(context))
    val mBuilder = AlertDialog.Builder(context).setView(binding.root).create()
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