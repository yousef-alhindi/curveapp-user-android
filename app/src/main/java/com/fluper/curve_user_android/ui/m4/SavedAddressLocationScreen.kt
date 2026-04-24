package com.fluper.curve_user_android.ui.m4

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.os.Build
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.appcompat.widget.AppCompatButton
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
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
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.DeleteAddressRequest
import com.fluper.curve_user_android.request.DeliveryFareRequest
import com.fluper.curve_user_android.request.DeliveryFareSupplementsRequest
import com.fluper.curve_user_android.request.GetAdminDeliveryFareRequest
import com.fluper.curve_user_android.request.GetDeliveryDarePackageRequest
import com.fluper.curve_user_android.response.GetUsersAddressResponse
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.gson.Gson
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

@Composable
fun SavedAddressLocationScreen(
    activity: Activity,
    navHostController: NavHostController,
    viewModel: M1ViewModel,
    foodPackageViewModel: FoodPackageViewModel,
    supplementsViewModel: SupplementsViewModel,
    bottom: String
) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        activity.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
        )
    } else {
        @Suppress("DEPRECATION") activity.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    activity.window.statusBarColor = ContextCompat.getColor(activity, R.color.hhhh)

    val data by viewModel.getUsersAddressResponse.observeAsState()
    val deleteResponse by viewModel.deleteAddressResponse.observeAsState()
    if (deleteResponse?.message?.contains("Address deleted") == true) {
        getUserAddressapi(activity, viewModel)
    }

    LaunchedEffect(key1 = Unit) {
        getUserAddressapi(activity, viewModel)
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFF7F7F7))
            .padding(top = 40.dp)
    ) {

        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        val rastaurantAddress by viewModel.rastuarantAddress
        val rastaurantAddressSupplements by supplementsViewModel.rastuarantAddress
        val rastaurantAddressGym by viewModel.rastuarantGymAddress
        val rastuarantAddressPackage by viewModel.rastuarantAddressPackage
        val rastuarntAdminAddressPackage by viewModel.rastuarantAddressAdminPackage
        val deliveryFareResponse by viewModel.deliveryFareResponse.observeAsState()
        val deliveryFareSupplementsResponse by supplementsViewModel.deliveryFareSupplementsResponse.observeAsState()
        val deliveryFarePackageResponse by foodPackageViewModel.getDeliveryFarePackageResponse.observeAsState()
        val deliveryAdminFarePackageResponse by foodPackageViewModel.getAdminDeliveruFareResponse.observeAsState()

        var status by remember { mutableStateOf(false) }
        status = IsHomeScreenInBackStack(navController = navHostController)

        var statusSupp by remember { mutableStateOf(false) }
        statusSupp = IsHomeScreenInBackStackSupplemen(navController = navHostController)

        var statusT by remember { mutableStateOf(false) }
        statusT = IsHomeScreenBottom(navController = navHostController)

        var statusMigrate by remember { mutableStateOf(false) }
        statusMigrate = IsHomeScreenBottomMigrate(navController = navHostController)

        var statusGym by remember { mutableStateOf(false) }
        statusGym = IsHomeScreenBottomGym(navController = navHostController)

        BackHandler {
            if (status) {
                navHostController.popBackStack("checkout_screen", false)
            } else if (statusSupp) {
                navHostController.popBackStack("supplements_checkout_screen", false)
            } else {
                viewModel.showBottomBar.value = true
                if (statusT) {
                    navHostController.popBackStack("account", false)
                } else if (statusMigrate) {
                    navHostController.popBackStack("migrate_package", false)
                } else if (statusGym) {
                    navHostController.popBackStack("package_payment_screen", false)
                } else {
                    navHostController.popBackStack("package_cart_screen", false)
                }
                //   navHostController.popBackStack()
            }
        }


        var dpValue: Dp? = null
        if (bottom.isNotEmpty()) {
            dpValue = 44.dp
        } else {
            dpValue = 0.dp
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
        ) {

            Column(
                modifier = Modifier
//                    .padding(top = dpValue)
                    .fillMaxWidth()
                    .background(color = Color(0xFFF7F7F7))
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                    Image(
                        painter = painterResource(id = R.drawable.back),
                        contentDescription = "Back Button",
                        modifier = Modifier
                            .size(18.dp)
                            .graphicsLayer {
                                scaleX = if (isRtl) -1f else 1f
                            }
                            .clickable {
                                backDispatcher?.onBackPressed()
                            }
                    )


                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = stringResource(R.string.saved_addresses),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )
            {
                item {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.saved_addresses),
                            fontSize = 14.sp,
                            color = Color(0xFF333333),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Image(
                            painter = painterResource(id = R.drawable.add_address),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.add_new_addresses),
                            fontSize = 12.sp,
                            modifier = Modifier
                                .padding(4.dp)
                                .clickable {
                                    viewModel.updateAddress("new")
                                    navHostController.navigate("location")
                                },
                            color = Color(0xFF33BD8C),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                        )
                    }
                }


                if (data?.data.isNullOrEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(top = 250.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = stringResource(R.string.no_address_found),
                                fontSize = 14.sp,
                                color = Color.Gray,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                            )
                        }
                    }
                } else {
                    if ((data?.data?.size ?: 0) > 0) {
                        val addresses = data?.data ?: emptyList()

                        items(addresses.size) { item ->
                            val address = addresses[item]
                            var addressLable: String = ""
                            if (address.addressLabel == 1) {
                                addressLable = "Home"
                            } else if (address.addressLabel == 2) {
                                addressLable = "Work"
                            } else if (address.addressLabel == 3) {
                                addressLable = address.remark
                            }

                            Box(
                                modifier = Modifier

                                    .padding(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 8.dp)
                                    .fillMaxWidth()
                                    .height(90.dp)
                                    .background(
                                        color = colorResource(id = R.color.white_gray),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .graphicsLayer(alpha = 1f)) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(shape = RoundedCornerShape(10.dp))
                                        .clickable {
                                            var addressLable = ""
                                            if (address.addressLabel == 1) {
                                                addressLable = "Work"
                                            } else if (address.addressLabel == 2) {
                                                addressLable = "Home"
                                            } else {
                                                addressLable = "Other"
                                            }
                                            SharedPreference.get(activity).addressDetails =
                                                address.address.toString() ?: ""
                                            SharedPreference.get(activity).addressID =
                                                address._id.toString() ?: ""
                                            SharedPreference.get(activity).addresslabel =
                                                addressLable ?: ""

                                            activity.intent.putExtra(
                                                "location",
                                                address.address.toString()
                                            )
                                            viewModel.selectAddress(address)

                                            SharedPreference.get(activity).homeAddressCoordinates =
                                                address.location.coordinates

                                            if (viewModel.aaddressClick.value.equals("order")) {
                                                CustomLoader.showLoader(activity)
                                                val model = DeliveryFareRequest(
                                                    address.location.coordinates,
                                                    rastaurantAddress?.restaurant?.location?.coordinates
                                                )
                                                viewModel.deliveryFareApi(
                                                    SharedPreference.get(activity).accessToken,
                                                    model
                                                )

                                                if (deliveryFareResponse != null) {
                                                    viewModel.deliveryAmount.value =
                                                        deliveryFareResponse?.data?.deliveryAmount.toString()
                                                    viewModel.deliveryEstimatedTime.value =
                                                        deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
                                                    SharedPreference.get(activity).deliveryAmount =
                                                        deliveryFareResponse?.data?.deliveryAmount ?: 0
                                                    SharedPreference.get(activity).estimatedDeliveryTime =
                                                        deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
                                                    navHostController.popBackStack(
                                                        "checkout_screen",
                                                        false
                                                    )
                                                }
                                            } else if (viewModel.aaddressClick.value.equals("package")) {
                                                CustomLoader.showLoader(activity)
                                                val model = GetDeliveryDarePackageRequest(
                                                    address.location.coordinates,
                                                    rastuarantAddressPackage?.packageId?.durations?.get(
                                                        0
                                                    )?.duration
                                                        ?: 1,
                                                    rastuarantAddressPackage?.restId?.location?.coordinates
                                                        ?: emptyList()
                                                )
                                                foodPackageViewModel.getDeliveryFarePackage(
                                                    SharedPreference.get(
                                                        activity
                                                    ).accessToken, model
                                                )
                                                if (deliveryFarePackageResponse != null) {
                                                    foodPackageViewModel.deliveryAmountPackage.value =
                                                        deliveryFarePackageResponse?.data?.deliveryAmount.toString()
                                                    SharedPreference.get(activity).deliveryAmountPackage =
                                                        deliveryFarePackageResponse?.data?.deliveryAmount
                                                            ?: 0
                                                    navHostController.popBackStack(
                                                        "package_cart_screen",
                                                        false
                                                    )
                                                }
                                            } else if (viewModel.aaddressClick.value.equals("migrate")) {
                                                SharedPreference.get(activity).addressDetailsMigrate =
                                                    address.address.toString() ?: ""
                                                SharedPreference.get(activity).addressIDMigrate =
                                                    address._id.toString() ?: ""
                                                SharedPreference.get(activity).addresslabelMigrate =
                                                    addressLable ?: ""
                                                navHostController.popBackStack("migrate_package", false)
                                            } else if (viewModel.aaddressClick.value.equals("supplements")) {
                                                println("Supplements----")
                                                CustomLoader.showLoader(activity)
                                                val model = DeliveryFareSupplementsRequest(
                                                    address.location.coordinates,
                                                    rastaurantAddressSupplements?.supplementSeller?.location?.coordinates
                                                )
                                                supplementsViewModel.deliveryFareSupplementsApi(
                                                    SharedPreference.get(
                                                        activity
                                                    ).accessToken, model
                                                )
                                                if (deliveryFareSupplementsResponse != null) {
                                                    viewModel.deliveryAmount.value =
                                                        deliveryFareSupplementsResponse?.data?.deliveryAmount.toString()
                                                    viewModel.deliveryEstimatedTime.value =
                                                        deliveryFareSupplementsResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
                                                    SharedPreference.get(activity).deliveryAmount =
                                                        deliveryFareSupplementsResponse?.data?.deliveryAmount
                                                            ?: 0
                                                    SharedPreference.get(activity).estimatedDeliveryTime =
                                                        deliveryFareSupplementsResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
                                                }
                                                navHostController.popBackStack(
                                                    "supplements_checkout_screen",
                                                    false
                                                )
                                            } else if (viewModel.aaddressClick.value.equals("gym")) {
                                                CustomLoader.showLoader(activity)
                                                val model = DeliveryFareRequest(
                                                    address.location.coordinates,
                                                    rastaurantAddressGym?.gymId?.location?.coordinates
                                                )
                                                viewModel.deliveryFareApi(
                                                    SharedPreference.get(activity).accessToken,
                                                    model
                                                )

                                                if (deliveryFareResponse != null) {
                                                    viewModel.deliveryAmount.value =
                                                        deliveryFareResponse?.data?.deliveryAmount.toString()
                                                    viewModel.deliveryEstimatedTime.value =
                                                        deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
                                                    SharedPreference.get(activity).deliveryAmount =
                                                        deliveryFareResponse?.data?.deliveryAmount ?: 0
                                                    SharedPreference.get(activity).estimatedDeliveryTime =
                                                        deliveryFareResponse?.data?.estimatedDeliveryTimeInMintutes.toString()
                                                    navHostController.popBackStack(
                                                        "package_payment_screen",
                                                        false
                                                    )
                                                }
                                            } else {
                                                CustomLoader.showLoader(activity)
                                                val model = GetAdminDeliveryFareRequest(
                                                    address.location.coordinates,
                                                    rastuarntAdminAddressPackage?.packageId?.duration
                                                        ?: 1,
                                                    foodPackageViewModel.restaurantIds
                                                )
                                                foodPackageViewModel.getAdminDeliveryFare(
                                                    SharedPreference.get(
                                                        activity
                                                    ).accessToken, model
                                                )

                                                if (deliveryAdminFarePackageResponse != null) {
                                                    foodPackageViewModel.deliveryAdminAmountPackage.value =
                                                        deliveryAdminFarePackageResponse?.data?.deliveryAmount.toString()
                                                    SharedPreference.get(activity).deliveryAdminAmountPackage =
                                                        deliveryAdminFarePackageResponse?.data?.deliveryAmount
                                                            ?: 0
                                                }
                                                navHostController.popBackStack(
                                                    "admin_package_cart_screen",
                                                    false
                                                )
                                            }
                                        }
                                        .padding(horizontal = 8.dp)

                                    ,
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {

                                    Image(
                                        painter = painterResource(id = R.drawable.saved_address_location),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .size(32.dp)
                                    )

                                    Column(
                                        verticalArrangement = Arrangement.spacedBy(4.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(start = 16.dp, bottom = 4.dp)
                                    ) {
                                        Text(
                                            text = addressLable,
                                            style = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = colorResource(id = R.color.text_black)
                                            ),
                                            modifier = Modifier.fillMaxWidth()
                                        )

                                        if (!address.houseNo.equals("")) {
                                            Text(
                                                text = "${address.houseNo},${address.buildingName},${address.landmarkName}",
                                                color = Color(0xFF9D9D9D),
                                                style = TextStyle(
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                                ),
                                                modifier = Modifier.fillMaxWidth()
                                            )
                                        }

                                        Text(
                                            text = "${address.address}",
                                            color = Color(0xFF9D9D9D),
                                            style = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                            ),
                                            modifier = Modifier.fillMaxWidth()
                                        )

                                    }

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = painterResource(id = R.drawable.edit),
                                            contentDescription = "edit",
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(shape = RoundedCornerShape(50.dp))
                                                .clickable {
                                                    viewModel.selectedAddressId.value = address._id
                                                    viewModel.updateAddress("edit")
                                                    navHostController.navigate("edit_address")
                                                })

                                        Image(
                                            painter = painterResource(id = R.drawable.delete_ic),
                                            contentDescription = "delete",
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(shape = RoundedCornerShape(50.dp))
                                                .clickable {
                                                    showDialogDeleteAddress(
                                                        activity, viewModel, address._id
                                                    )/*val model = DeleteAddressRequest(address._id)
                                                CustomLoader.showLoader(activity)
                                                viewModel.deleteUsersAddress(
                                                    SharedPreference.get(
                                                        activity).accessToken, model)*/
                                                })
                                    }
                                }
                            }
                        }
                    }
                }

            }
        }
    }
}

fun getUserAddressapi(activity: Activity, viewModel: M1ViewModel) {
    if (NetworkUtil.isConnectionAvailable(activity)) {
        CustomLoader.showLoader(activity)
        viewModel.getUsersAddress(SharedPreference.get(activity).accessToken)
    }
}

@Composable
fun IsHomeScreenInBackStack(navController: NavController): Boolean {
    return navController.backQueue.any { it.destination.route == "checkout_screen" }
}

@Composable
fun IsHomeScreenInBackStackSupplemen(navController: NavController): Boolean {
    return navController.backQueue.any { it.destination.route == "supplements_checkout_screen" }
}

fun IsHomeScreenBottom(navController: NavController): Boolean {
    return navController.backQueue.any { it.destination.route == "account" }
}


fun IsHomeScreenBottomMigrate(navController: NavController): Boolean {
    return navController.backQueue.any { it.destination.route == "migrate_package" }
}

fun IsHomeScreenBottomGym(navController: NavController): Boolean {
    return navController.backQueue.any { it.destination.route == "gym" }
}


@SuppressLint("MissingInflatedId")
fun showDialogDeleteAddress(context: Context, viewModel: M1ViewModel, addressId: String) {
    val dialog = android.app.AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.logout_delete, null)

    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
        setCancelable(false)

        val btnCancel = v.findViewById<AppCompatButton>(R.id.cancel)
        val btnAccept = v.findViewById<AppCompatButton>(R.id.accept)
        val heading = v.findViewById<TextView>(R.id.timeoutHeading)
        val image = v.findViewById<ImageView>(R.id.textView3)
        image.setImageDrawable(context.getDrawable(R.drawable.delete_ic))

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnAccept.setOnClickListener {
            val activityContext = context as? Activity
            activityContext?.let {
                val model = DeleteAddressRequest(addressId)
                CustomLoader.showLoader(context)
                viewModel.deleteUsersAddress(
                    SharedPreference.get(
                        context
                    ).accessToken, model
                )
                dialog.dismiss()
            }
        }
    }.show()
}

