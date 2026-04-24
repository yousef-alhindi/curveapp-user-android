package com.fluper.curve_user_android.ui.m4

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.LayoutSavedaddressBinding
import com.fluper.curve_user_android.request.CreateAddressRequest
import com.fluper.curve_user_android.request.UpdateAddressRequest
import com.fluper.curve_user_android.response.GetUsersAddressResponse
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.LoginActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditAddressScreen(activity: Activity,
                      navHostController: NavHostController,
                      viewModel: M1ViewModel,
                      bottom: String) {

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        activity.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") activity.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    activity.window.statusBarColor = ContextCompat.getColor(activity, R.color.hhhh)
    //var latLang = (activity as BottomNavigationActivity).myLastLocation
    var latLang =if (activity is OrderFoodActivity) (activity as OrderFoodActivity).myLastLocation else (activity as BottomNavigationActivity).myLastLocation

    val createOrder = viewModel.createAddressResponse.observeAsState()
    val updateOrder = viewModel.updateAddressResponse.observeAsState()

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)
        .padding(top = 40.dp)) {
        val addressUpdate by viewModel.addressFrom
        var type: String = ""
        var selectedAddress:GetUsersAddressResponse.Data?=null
        val selectedId =viewModel.selectedAddressId.value

        if (addressUpdate.equals("edit")) {
            if(viewModel.changeLocation.value.equals("cEmpty")){
                type="Edit Address"
            }else{
                type = "Edit Address"

                //call api
                val data by viewModel.getUsersAddressResponse.observeAsState()
                LaunchedEffect(key1 = Unit) {
                    if (NetworkUtil.isConnectionAvailable(activity)) {
                        CustomLoader.showLoader(activity)
                        viewModel.getUsersAddress(SharedPreference.get(activity).accessToken)
                    }
                }
                selectedAddress = data?.data?.find { it._id == selectedId }
            }

        } else {
            type = "New Address"
        }

        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        var selectedBoxIndex by remember { mutableStateOf(selectedAddress?.addressLabel?:1) }
        var selectedBox by remember { mutableStateOf("Home") }
        var houseNo by remember { mutableStateOf(selectedAddress?.houseNo?:"") }
        var buildingBlock by remember { mutableStateOf(selectedAddress?.buildingName?:"") }
        var areaName by remember { mutableStateOf(selectedAddress?.landmarkName?:"") }
        var label by remember { mutableStateOf(selectedAddress?.remark?:"") }
        var savedAddress by remember { mutableStateOf(viewModel.savedAddress.value) }

        BackHandler {
            navHostController.popBackStack()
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
                .background(color = Color.White)) {
            // Header section
            Column(
                modifier = Modifier
                    .padding(top = dpValue)
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFF7F7F7),
                        shape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp)
                    )) {
                // Top Bar with Title
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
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
                        horizontalArrangement = Arrangement.Center) {

                        Text(
                            text = type,
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }

                // Row with Icon, Home, Location, and Change text
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.location_navigation),
                        contentDescription = null,
                        modifier = Modifier.size(17.dp))

                    // "Home" text
                    Text(
                        text = "$selectedBox",
                        color = Color(0xFF051117),
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)))

                    // Divider between Home and Location
                    VerticalDivider(
                        thickness = 1.dp,
                        color = Color(0XFFE8E8E8),
                        modifier = Modifier
                            .height(12.dp)
                            .padding(horizontal = 4.dp))

                    // Row to handle location and change text sharing space
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {

                        Text(
                            text = savedAddress,//activity.intent?.getStringExtra("location") ?: "Current Location",
                            color = Color(0xFF051117),
                            fontSize = 12.sp,
                            overflow = TextOverflow.Ellipsis,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            modifier = Modifier.weight(1f))

                        Text(text = stringResource(R.string.change),
                            color = Color(0xFF33BD8C),
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clickable {
                                    if (addressUpdate.equals("edit")) {
                                        viewModel.changeLocation.value = "cEdit"
                                    } else {
                                        viewModel.changeLocation.value = "cAdd"
                                    }
                                    navHostController.navigate("location")
                                })
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .padding(start = 20.dp, end = 20.dp)
                    .background(color = Color.White)) {
                TextField(
                    value = houseNo,
                    onValueChange = {
                        houseNo = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    placeholder = {
                        Text(
                            stringResource(R.string.house_no_floor),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.gray_9D9D9D),
                        )
                    },

                    textStyle = TextStyle(
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 12.sp,
                        color = colorResource(id = R.color.text_black)),

                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF6F6F6),
                        unfocusedContainerColor = Color(0xFFF6F6F6),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next))

                Spacer(modifier = Modifier.height(16.dp))

                TextField(
                    value = buildingBlock,
                    onValueChange = { buildingBlock = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    placeholder = {
                        Text(
                            stringResource(R.string.building_block_no),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.gray_9D9D9D),
                        )
                    },

                    textStyle = TextStyle(
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 12.sp,
                        color = colorResource(id = R.color.text_black)),

                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF6F6F6),
                        unfocusedContainerColor = Color(0xFFF6F6F6),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next))

                Spacer(modifier = Modifier.height(16.dp))

                TextField(
                    value = areaName,
                    onValueChange = { areaName = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    placeholder = {
                        Text(
                            stringResource(R.string.landmark_area_name),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.gray_9D9D9D),
                        )
                    },

                    textStyle = TextStyle(
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 12.sp,
                        color = colorResource(id = R.color.text_black)),

                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF6F6F6),
                        unfocusedContainerColor = Color(0xFFF6F6F6),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done))

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.add_address_label),
                    color = Color(0xFF333333),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                Spacer(modifier = Modifier.height(16.dp))


                Row(modifier = Modifier.fillMaxWidth()) {
                    for (i in 1..3) {
                        Box(modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                            .height(38.dp)
                            .background(
                                color = if (i == selectedBoxIndex) Color(0xFFD7FFF0) else Color(
                                    0xFFF6F6F6
                                )
                            )
                            .border(
                                width = 1.dp,
                                color = if (i == selectedBoxIndex) Color(0xFF33BD8C) else Color(
                                    0xFFF6F6F6
                                ),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable {
                                selectedBoxIndex = i
                                if (selectedBoxIndex == 1) {
                                    selectedBox = "Home"
                                } else if (selectedBoxIndex == 2) {
                                    selectedBox = "Work"
                                } else {
                                    selectedBox = "Other"
                                }
                            }, contentAlignment = Alignment.Center) {
                            var name = ""
                            if (i == 1) {
                                name = "Home"
                            } else if (i == 2) {
                                name = "Work"
                            } else {
                                name = "Other"
                            }
                            Text(
                                text = "$name",
                                color = if (i == selectedBoxIndex) Color(0xFF33BD8C) else Color(
                                    0xFF333333),
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))

                if (selectedBox == "Other" || selectedBoxIndex==3) {
                    TextField(
                        value = label,
                        onValueChange = { label = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        placeholder = {
                            Text(
                                stringResource(R.string.enter_your_label), fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 12.sp,
                                color = colorResource(id = R.color.gray_9D9D9D))
                        },

                        textStyle = TextStyle(
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.text_black)),

                        shape = RoundedCornerShape(10.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF6F6F6),
                            unfocusedContainerColor = Color(0xFFF6F6F6),
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            KeyboardCapitalization.Words, imeAction = ImeAction.Done))
                }

                Spacer(modifier = Modifier.weight(1f))

                Button(onClick = {
                    //var latLang = (activity as BottomNavigationActivity).myLastLocation
                    var latLang =if (activity is OrderFoodActivity) (activity as OrderFoodActivity).myLastLocation else (activity as BottomNavigationActivity).myLastLocation

                    var latitudeEdit =  selectedAddress?.location?.coordinates
                    var lat =latitudeEdit?.get(1)
                    var lng =latitudeEdit?.get(0)
                    if (addressUpdate.equals("edit")) {
                        var model: UpdateAddressRequest? = null
                        if (selectedBoxIndex == 3) {
                            model = UpdateAddressRequest(
                                selectedId,
                                savedAddress,
                                selectedBoxIndex,
                                buildingBlock,
                                houseNo,
                                areaName,
                                latLang?.latitude?:lat,
                                latLang?.longitude?:lng,
                                label)

                        } else {
                            model = UpdateAddressRequest(selectedId,savedAddress, selectedBoxIndex,
                            buildingBlock,
                            houseNo,
                            areaName,
                            latLang?.latitude?:lat,
                            latLang?.longitude?:lng,
                            "")
                        }
                        CustomLoader.showLoader(activity)
                       viewModel.updateUsersAddress(SharedPreference.get(activity).accessToken, model)
                    }else{
                        var model: CreateAddressRequest? = null
                        if (selectedBoxIndex == 3) {
                            model = CreateAddressRequest(
                                savedAddress,
                                selectedBoxIndex,
                                buildingBlock,
                                houseNo,
                                areaName,
                                latLang?.latitude,
                                latLang?.longitude,
                                label)

                        } else {
                            model = CreateAddressRequest(savedAddress, selectedBoxIndex,
                            buildingBlock,
                            houseNo,
                            areaName,
                            latLang?.latitude,
                            latLang?.longitude,
                            "")
                        }
                        CustomLoader.showLoader(activity)
                        viewModel.createUsersAddress(SharedPreference.get(activity).accessToken, model)
                    }

                    showDialogSavedAddress(context = activity, navHostController, addressUpdate)

//                    showDialogSavedAddress(context = activity, navHostController, addressUpdate)

                }, modifier = Modifier
                    .padding(bottom = 16.dp)
                    .fillMaxWidth()
                    , shape = RoundedCornerShape(50), colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0XFF33BD8C)),

                    contentPadding = PaddingValues(10.dp)) {
                    Text(
                        text = stringResource(R.string.saved_addresses),
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 5.dp),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                }
            }
        }
    }
}

fun showDialogSavedAddress(context: Context, navHostController: NavHostController,addressUpdate:String) {
    val binding = LayoutSavedaddressBinding.inflate(LayoutInflater.from(context))
    val mBuilder = AlertDialog.Builder(context).setView(binding.root).create()
    mBuilder.window?.setBackgroundDrawable(ColorDrawable(android.graphics.Color.TRANSPARENT))
    mBuilder.setCancelable(false)
    mBuilder.show()

    if(addressUpdate.equals("edit")){
        binding.addressTitle.setText(context.getString(R.string.updated_successfully))
        binding.addressTDesc.setText(context.getString(R.string.update_address_has_been_successfully_changed))
    }

    CoroutineScope(Dispatchers.Main).launch {
        delay(2000)
        mBuilder.dismiss()
        navHostController.navigate("saved_address")
    }
}
