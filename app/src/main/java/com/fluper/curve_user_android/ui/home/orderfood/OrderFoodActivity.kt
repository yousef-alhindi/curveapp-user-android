package com.fluper.curve_user_android.ui.home.orderfood

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import androidx.core.app.ActivityCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.GpsDialogBinding
import com.fluper.curve_user_android.ui.m10.GroceryDetailAddTOCartScreen
import com.fluper.curve_user_android.ui.m10.GroceryDetailScreen
import com.fluper.curve_user_android.ui.m10.GroceryMainSearchScreen
import com.fluper.curve_user_android.ui.m10.GroceryRestaurantDisplayScreen
import com.fluper.curve_user_android.ui.m3.CartScreen
import com.fluper.curve_user_android.ui.m3.DetailsScreen
import com.fluper.curve_user_android.ui.m3.FoodHeaderScreen
import com.fluper.curve_user_android.ui.m3.ItemsAddedListScreen
import com.fluper.curve_user_android.ui.m3.SearchScreen
import com.fluper.curve_user_android.ui.m4.ApplyPromocodeScreen
import com.fluper.curve_user_android.ui.m4.CheckoutScreen
import com.fluper.curve_user_android.ui.m4.EditAddressScreen
import com.fluper.curve_user_android.ui.m4.SavedAddressLocationScreen
import com.fluper.curve_user_android.ui.m4.ScheduleOrderScreen
import com.fluper.curve_user_android.ui.m5.AdminPackageDetailScreen
import com.fluper.curve_user_android.ui.m5.AdminPackageItemsAddedScreen
import com.fluper.curve_user_android.ui.m5.AdminPackageOfferRestaurantScreen
import com.fluper.curve_user_android.ui.m5.AdminPackageRestaurantScreen
import com.fluper.curve_user_android.ui.m5.PackageCartScreen
import com.fluper.curve_user_android.ui.m5.PackageDetailScreen
import com.fluper.curve_user_android.ui.m5.PackageItemsAddedScreen
import com.fluper.curve_user_android.ui.m5.PhysicalInformationScreen
import com.fluper.curve_user_android.ui.m5.RestaurantCategoryViewAllList
import com.fluper.curve_user_android.ui.m5.SearchRestScreen
import com.fluper.curve_user_android.ui.m5.SurveyFirstStepScreen
import com.fluper.curve_user_android.ui.m5.SurveyFivethStepScreen
import com.fluper.curve_user_android.ui.m5.SurveyFourthStepSurveyScreen
import com.fluper.curve_user_android.ui.m5.SurveySecondStepScreen
import com.fluper.curve_user_android.ui.m5.SurveyThirdStepScreen
import com.fluper.curve_user_android.ui.m6.AdminPackageCartScreen
import com.fluper.curve_user_android.ui.m6.PackageApplyPromocodeScreen
import com.fluper.curve_user_android.ui.m6.PackagePaymentScreen
import com.fluper.curve_user_android.ui.m6.PaymentMethodScreen
import com.fluper.curve_user_android.ui.m7.SupplementBundleDetailScreen
import com.fluper.curve_user_android.ui.m7.SupplementProductDetailScreen
import com.fluper.curve_user_android.ui.m7.SupplementsCartScreen
import com.fluper.curve_user_android.ui.m7.SupplementsDetailScreen
import com.fluper.curve_user_android.ui.m7.SupplementsItemsAddedListScreen
import com.fluper.curve_user_android.ui.m7.SupplementsMainSearchScreen
import com.fluper.curve_user_android.ui.m7.SupplementsRestaurantDisplayScreen
import com.fluper.curve_user_android.ui.m8.GroceryScreen
import com.fluper.curve_user_android.ui.m8.GymApplyPromocodeScreen
import com.fluper.curve_user_android.ui.m8.GymCartScreen
import com.fluper.curve_user_android.ui.m8.GymDetailScreen
import com.fluper.curve_user_android.ui.m8.GymMainSearchScreen
import com.fluper.curve_user_android.ui.m8.GymPackageItemsAddedScreen
import com.fluper.curve_user_android.ui.m8.GymRestaurantDisplayScreen
import com.fluper.curve_user_android.ui.m8.NearByGymRestaurantScreen
import com.fluper.curve_user_android.ui.m8.SupplementsCheckoutScreen
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.ChangeLocationScreen
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.fluper.curve_user_android.util.isGPSEnabled
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.android.gms.maps.model.LatLng
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection


class OrderFoodActivity : ComponentActivity() {
    private var selectedType = 1
    var lat = 0.0
    var lng = 0.0
    var seleectedTab = "0"
    private var location: String? = ""
    private val model: M1ViewModel by viewModels()
    private val foodPackageViewModel: FoodPackageViewModel by viewModels()
    private val supplementsViewModel: SupplementsViewModel by viewModels()
    private val gymViewModel: GymViewModel by viewModels()
    var selectedId = ""
    var selectedIdSupplement = ""
    var supplementCartId = ""
    var distance = ""
    var distanceSupplement = ""
    var catId = ""
    var restIDCategories = ""
    var supplementIDCategories = ""
    var myLastLocation: LatLng? = null
    var restaurantPackageId = ""
    var supplementPackageId = ""

    companion object {
        var FILTERSURVEY = false
        var calories = ""
        var goalKey = ""
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(512, 512)

        //this code is for hiding default bottom button
        /* val controller = WindowInsetsControllerCompat(window, window.decorView)
         controller.hide(WindowInsetsCompat.Type.navigationBars()) */

        initView()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
        setContent {
            Surface(modifier = Modifier.fillMaxSize()) {
                MyAppNav(
                    context = this, viewModel = model,
                    foodpackageViewmodel = foodPackageViewModel,
                    supplementsViewModel = supplementsViewModel,
                    gymViewModel = gymViewModel
                )
            }
        }
        observer()
    }

    fun setStatusBar() {
        window.setFlags(512, 512)
        recreate()
    }

    @Composable
    fun horizontalSpacer(value: Int) {
        Spacer(modifier = Modifier.width(value.dp))
    }

    @Composable
    fun imageView(image: Int, modifier1: Modifier = Modifier) {
        Image(
            painter = painterResource(id = image),
            contentDescription = null,
            modifier = modifier1
        )
    }


    private fun observer() {
        model.responseRestaurantByNear.observe(this) {}
        model.mError.observe(this) {
            showToast(it)
        }
    }

    private fun initView() {
        if (intent.getStringExtra("lat").toString() != "null") {
            lat = intent.getStringExtra("lat")?.toDouble() ?: 0.0
            lng = intent.getStringExtra("lng")?.toDouble() ?: 0.0
        }
        location = intent.getStringExtra("location")
        seleectedTab = intent.getStringExtra("selectedTab") ?: "0"
    }

    @Preview(showSystemUi = true)
    @Composable
    private fun TabLayoutPreview() {
        Column {
            CustomTopAppBar()
            CustomTabs()
        }
    }

    @Composable
    fun CustomTopAppBar() {
        requestLocationUpdates() {
            model.lat.value = it.latitude
            model.lng.value = it.longitude

        }
        TopAppBar(
            backgroundColor = Color.White,
            elevation = 4.dp
        ) {
            val navController = rememberNavController()
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                imageView(
                    image = R.drawable.back_btn,
                    modifier1 = Modifier
                        .graphicsLayer {
                            scaleX = if (isRtl) -1f else 1f
                        }
                        .clickable {
                            val intent = Intent(
                                this@OrderFoodActivity,
                                BottomNavigationActivity::class.java
                            ).apply {
                                putExtra("bottomshow", "yes")
                            }
                            startActivity(intent)
                        }
                )

                imageView(image = R.drawable.location_search_pin)
                LocationDropdown()
                Spacer(modifier = Modifier.weight(1f))

                Image(
                    painter = painterResource(id = R.drawable.cart),
                    contentDescription = null,
                    modifier = Modifier.clickable {
                        navController.navigate("items_added_list")
                    }
                )
                horizontalSpacer(16)
                imageView(
                    image = R.drawable.notification_1,
                    modifier1 = Modifier.clickable {
                        //   onBackPressed()
                        finish()
                    })
                horizontalSpacer(10)

            }
        }
    }

    @Composable
    fun LocationDropdown() {
        var expanded by remember { mutableStateOf(false) }
        val locations = listOf("XYZ Street, Dubai", "ABC Road, Dubai", "MNO Lane, Dubai")
        var selectedIndex by remember { mutableStateOf(0) }

        Box(
            modifier = Modifier.clickable {
                expanded = !expanded
            },
            contentAlignment = Alignment.Center
        )
        {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if ((intent.getStringExtra("location")?.length ?: 0) > 25) "${
                        intent.getStringExtra("location")?.substring(0, 25)
                    }... " else intent.getStringExtra("location") ?: "",
                    modifier = Modifier
                        .background(Color.Transparent)
                        .padding(8.dp),
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )
                Image(
                    painter = painterResource(id = R.drawable.dropdown),
                    contentDescription = "",
                    modifier = Modifier.padding(start = 5.dp)
                )
            }

            /* DropdownMenu(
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
             }*/
        }
    }


    @Composable
    fun lineView(modifier1: Modifier, thickness: Dp) {
        Divider(
            color = Color.LightGray,
            thickness = thickness,
            modifier = modifier1.fillMaxWidth()
        )
    }

    @Composable
    fun CustomTabs() {
        val context = LocalContext.current
        var selectedTabIndex by remember { mutableStateOf(seleectedTab.toInt()) }
        val tabTitles = listOf(
            stringResource(R.string.order_food),
            stringResource(R.string.supplements),
            stringResource(R.string.gym_package),
            stringResource(R.string.food_package),
            stringResource(R.string.supplements),

        )
        var selectedPos by remember { mutableStateOf(seleectedTab.toInt()) }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 10.dp)
        ) {

            LazyRow(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                items(tabTitles.size) { pos ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = tabTitles[pos],
                            modifier = Modifier
                                .padding(vertical = 15.dp)
                                .clickable {
                                    selectedPos = pos
                                    selectedType = pos
                                },
                            color = if (selectedPos == pos) Color(0XFF333333) else Color(0XFF333333).copy(
                                alpha = 0.3f
                            ),

                            fontFamily = FontFamily(Font(R.font.montserrat_medium))
                        )
                        if (selectedPos == pos) {
                            HorizontalDivider(
                                modifier = Modifier.width(93.dp), thickness = 2.dp,
                                color = Color(0XFF33BD8C)
                            )
                        }
                    }
                }
            }
            lineView(modifier1 = Modifier.align(Alignment.BottomCenter), 1.dp)
        }
        val navController = rememberNavController()
        // Content below tabs
        when (selectedTabIndex) {
            0 -> OrderFoodScreenDuplicate1(context = this, navController = navController)
//            0 -> MyAppNav(model, this, navController = navController)
            1 -> Text(stringResource(R.string.content_for_supplements))
            2 -> Text(stringResource(R.string.content_for_gym_package))
            3 -> Text(stringResource(R.string.content_for_gym_package))
        }
    }

    override fun onResume() {
        super.onResume()
        if (model.selectedTypeValue.value == 1) {
            if (NetworkUtil.isConnectionAvailable(this)) {
                /*   model.httpGetNearByRes(
                       SharedPreference.get(this).accessToken,
                       RequestNearBy(
                           BottomNavigationActivity.lat, BottomNavigationActivity.lng))*/

                model.httpGetResByType(
                    SharedPreference.get(this).accessToken,
                    null,
                    BottomNavigationActivity.lat.toString(),
                    BottomNavigationActivity.lng.toString(),
                    "1"

                )
            }
        }
    }


    @Composable
    fun MyAppNav(
        viewModel: M1ViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
        foodpackageViewmodel: FoodPackageViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
        supplementsViewModel: SupplementsViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
        gymViewModel: GymViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
        context: Activity
    ) {
        val navController = rememberNavController()
        Log.d("TAG", "onCreate: Check")
        NavHost(navController = navController, startDestination = "food_screen") {
            composable("food_screen") {
                FoodHeaderScreen(
                    viewModel,
                    context,
                    location,
                    navController,
                    seleectedTab,
                    foodpackageViewmodel,
                    supplementsViewModel,
                    gymViewModel
                )
            }
            composable("detail_food_screen") {
                DetailsScreen(context = context, navController = navController)
            }
            composable("rest_screen") {
                RestaurantDisplayScreen(
                    context = context,
                    navHostController = navController
                )
            }
            composable("items_added_list") {
                ItemsAddedListScreen(
                    viewModel,
                    context,
                    navController
                )
            }
            composable("cart_screen") { CartScreen(viewModel, context, navController) }
            composable("search_screen") { SearchScreen(viewModel, context, navController) }
            composable("checkout_screen") { CheckoutScreen(context, viewModel, navController) }
            composable("promocode_screen") {
                ApplyPromocodeScreen(
                    viewModel,
                    context,
                    navController,
                    supplementsViewModel
                )
            }
            composable("saved_address") {
                SavedAddressLocationScreen(
                    context,
                    navController,
                    viewModel,
                    foodPackageViewModel,
                    supplementsViewModel,
                    ""
                )
            }
            composable("edit_address") { EditAddressScreen(context, navController, viewModel, "") }
            composable("schedule_screen") { ScheduleOrderScreen(context, navController, viewModel) }
            composable("location") { ChangeLocationScreen(context, navController, viewModel, "") }
            composable("package_details") {
                PackageDetailScreen(
                    context,
                    navController,
                    foodpackageViewmodel,
                    viewModel
                )
            }
            composable("admin_package_items_added") {
                PackageItemsAddedScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("package_items_added") {
                AdminPackageItemsAddedScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("package_cart_screen") {
                PackageCartScreen(
                    context,
                    navController,
                    foodpackageViewmodel,
                    viewModel,
                    ""
                )
            }
            composable("admin_package_cart_screen") {
                AdminPackageCartScreen(
                    context,
                    navController,
                    foodpackageViewmodel,
                    viewModel,
                    ""
                )
            }
            composable("package_payment_screen") {
                PackagePaymentScreen(
                    context,
                    navController,
                    foodpackageViewmodel,
                    viewModel,
                    ""
                )
            }
            composable("package_payment_method_screen") {
                PaymentMethodScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("admin_package_restuarnt_screen") {
                AdminPackageRestaurantScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("admin_package_offer_restuarnt_screen") {
                AdminPackageOfferRestaurantScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("admin_package_detail_screen") {
                AdminPackageDetailScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("physical_information_screen") { PhysicalInformationScreen() }
            composable("survey_first_screen") {
                SurveyFirstStepScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("survey_second_screen") {
                SurveySecondStepScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("survey_third_screen") {
                SurveyThirdStepScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("survey_fourth_screen") {
                SurveyFourthStepSurveyScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("survey_fivth_screen") {
                SurveyFivethStepScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("restaurant_package_category") {
                RestaurantCategoryViewAllList(
                    context,
                    foodPackageViewModel,
                    navController
                )
            }
            composable("search_rest_screen") {
                SearchRestScreen(
                    foodPackageViewModel,
                    context,
                    navController
                )
            }
            composable("package_promocode_screen") {
                PackageApplyPromocodeScreen(
                    viewModel,
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }

            //supplements
            composable("supplements_detail_screen") {
                SupplementsDetailScreen(
                    supplementsViewModel,
                    navController,
                    context
                )
            }
            composable("supplements_items_added_list_screen") {
                SupplementsItemsAddedListScreen(
                    supplementsViewModel,
                    context,
                    navController
                )
            }
            composable("supplements_main_search_screen") {
                SupplementsMainSearchScreen(
                    supplementsViewModel,
                    context,
                    navController
                )
            }
            composable("gym_main_search_screen") {
                GymMainSearchScreen(
                    gymViewModel,
                    context,
                    navController
                )
            }
            composable("supplements_rest_screen") {
                SupplementsRestaurantDisplayScreen(
                    supplementsViewModel,
                    context = context,
                    navHostController = navController
                )
            }
            composable("supplements_cart_screen") {
                SupplementsCartScreen(
                    supplementsViewModel,
                    context,
                    navController,
                    viewModel
                )
            }
            composable("supplement_supplement_bundle_detail_screen") {
                SupplementBundleDetailScreen(
                    context,
                    navController,
                    supplementsViewModel
                )
            }
            composable("supplement_product_detail_screen") {
                SupplementProductDetailScreen(
                    context,
                    navController,
                    supplementsViewModel
                )
            }
            composable("supplements_checkout_screen") {
                SupplementsCheckoutScreen(
                    context,
                    viewModel,
                    navController,
                    supplementsViewModel
                )
            }

            //gym


            composable("gym_details") {
                GymDetailScreen(
                    context,
                    navController,
                    foodpackageViewmodel,
                    gymViewModel
                )
            }
            composable("gym_rest_screen") {
                GymRestaurantDisplayScreen(
                    gymViewModel,
                    context = context,
                    navHostController = navController
                )
            }
            composable("gym_nearby_gym") {
                NearByGymRestaurantScreen(
                    viewModel = gymViewModel,
                    navHostController = navController,
                    context = context
                )
            }

            composable("gym_cart_screen") {
                GymCartScreen(
                    context,
                    navController,
                    foodpackageViewmodel,
                    viewModel,
                    ""
                )
            }
            composable("gym_items_added") {
                GymPackageItemsAddedScreen(
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }
            composable("gym_promocode_screen") {
                GymApplyPromocodeScreen(
                    viewModel,
                    context,
                    navController,
                    foodpackageViewmodel
                )
            }

            //grocery
            composable("grocery_rest_screen") {
                GroceryRestaurantDisplayScreen(
                    supplementsViewModel,
                    context = context,
                    navHostController = navController
                )
            }
            composable("grocery_main_search_screen") {
                GroceryMainSearchScreen(
                    supplementsViewModel,
                    context,
                    navController
                )
            }
            composable("grocery_details") {
                GroceryDetailScreen(
                    context,
                    navController,
                    foodpackageViewmodel,
                    gymViewModel
                )
            }
            composable("grocery_add_cart") {
                GroceryScreen(context, navController, foodpackageViewmodel, gymViewModel)
            }
            composable("grocery_detail_add_cart_screen") {
                GroceryDetailAddTOCartScreen(
                    context,
                    navController, foodpackageViewmodel, gymViewModel, viewModel
                )
            }


        }
    }

    @Composable
    fun requestLocationUpdates(onFetch: (com.google.android.gms.maps.model.LatLng) -> Unit) {
        if (isGPSEnabled(this)) {
            val fusedLocationClient: FusedLocationProviderClient =
                LocationServices.getFusedLocationProviderClient(
                    LocalContext.current
                )
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ),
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
            showGPSDialog(this)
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
            startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))

        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        //finish()
    }

}