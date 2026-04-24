package com.fluper.curve_user_android.ui.m7

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.graphics.BitmapFactory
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
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.LayoutSupplementsFilterBinding
import com.fluper.curve_user_android.request.SupplementAddToCartRequest
import com.fluper.curve_user_android.response.GetSupplementProductResponse
import com.fluper.curve_user_android.response.GetSupplementRemoveDataResponse
import com.fluper.curve_user_android.ui.AnimatedShimmerDetail
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m3.DotsIndicator
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.launch

var selectedProduct : GetSupplementProductResponse.Data?=null
var selectedProductRemoveData :GetSupplementRemoveDataResponse.Data?=null
@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun SupplementsDetailScreen(supplementsViewModel: SupplementsViewModel,
                            navController: NavHostController, context: Activity) {

    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }
    var showSearch by remember { mutableStateOf(false) }
    var selectedDeliveryOpion by remember { mutableStateOf(1) }
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val scope = rememberCoroutineScope()
    var showBottomSheetLocation by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()
    val selectedItemId = remember { mutableStateOf<String?>(null) }
    var selectedId = if (context is OrderFoodActivity) (context as OrderFoodActivity).selectedIdSupplement else (context as RastaurantBannerOfferScreenSupplement).selectedIdSupplement
    var distance = if (context is OrderFoodActivity) (context as OrderFoodActivity).distanceSupplement else (context as RastaurantBannerOfferScreenSupplement).distanceSupplement
    val supplementDetailData by supplementsViewModel.supplementDetailResponse.observeAsState()
    val offerData by supplementsViewModel.supplementBannerResponse.observeAsState()
    val supplementBundleData by supplementsViewModel.supplementBudleResponse.observeAsState()
    val supplementProductData by supplementsViewModel.supplementProductResponse.observeAsState()
    val addToCartResponse by supplementsViewModel.supplementAddToCartResponse.observeAsState()
    val selectedCartResponse  by supplementsViewModel.supplementSelectedCartResponse.observeAsState()
    val getRemoveCartDataResponse  by supplementsViewModel.supplementRemoveDataResponse.observeAsState()
    val removeSingleQuantityResponse  by supplementsViewModel.removeBundleSingleQuantityResponse.observeAsState()
    val wishlist by supplementsViewModel.addWishListSupplementResponse.observeAsState()

    if(wishlist?.success==true){
        wishlist?.success=false
        showToastC(context,wishlist?.message?:"")
    }

    if(addToCartResponse?.success==true){
        addToCartResponse?.success=false
        supplementsViewModel.supplementSelectedCart(SharedPreference.get(context).accessToken,selectedId)
        supplementsViewModel.getSupplementProduct(SharedPreference.get(context).accessToken,selectedId,"","")
        supplementsViewModel.getSupplementBundle(SharedPreference.get(context).accessToken,selectedId,"","")
    }

    if(removeSingleQuantityResponse?.success==true){
        removeSingleQuantityResponse?.success=false
        supplementsViewModel.supplementSelectedCart(SharedPreference.get(context).accessToken,selectedId)
        supplementsViewModel.getSupplementProduct(SharedPreference.get(context).accessToken,selectedId,"","")
        supplementsViewModel.getSupplementBundle(SharedPreference.get(context).accessToken,selectedId,"","")
    }

    if(getRemoveCartDataResponse?.success==true){
        getRemoveCartDataResponse?.success=false
        supplementsViewModel.supplementSelectedCart(SharedPreference.get(context).accessToken,selectedId)
        supplementsViewModel.getSupplementProduct(SharedPreference.get(context).accessToken,selectedId,"","")
        supplementsViewModel.getSupplementBundle(SharedPreference.get(context).accessToken,selectedId,"","")
    }
    val sheetStateLocation = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true)

    var showCustomSheet by remember { mutableStateOf(false) }

    var isSelected by remember { mutableStateOf(supplementDetailData?.data?.isWishlist ?: false) }
    if (supplementDetailData?.data?.isWishlist == true) {
        isSelected = true
    } else {
        isSelected = false
    }

    val icon = if (isSelected) {
        painterResource(id = R.drawable.faavourite_active)
    } else {
        painterResource(id = R.drawable.faavourite_inactive)
    }

    var removeCustomSheet  by remember {
        mutableStateOf(false)
    }

    if (showBottomSheetLocation) {
        ModalBottomSheet(
            onDismissRequest = {
                showBottomSheetLocation = false
                scope.launch { sheetStateLocation.hide() }
            },
            dragHandle = {},
            sheetState = sheetStateLocation,
            /*scrimColor = Color.Transparent.copy(alpha=0.2f)*/) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
                    .background(
                        Color.White, shape = RoundedCornerShape(
                            topStart = 19.dp, topEnd = 19.dp
                        )
                    )) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.White)) {
                        // Background map with a curved top
                        Box(modifier = Modifier.fillMaxWidth()) {
                            val cameraPositionState =
                                rememberCameraPositionState {
                                    position = CameraPosition.fromLatLngZoom(
                                        LatLng(
                                            28.606464, 77.3881856), 12f)
                                }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(
                                        RoundedCornerShape(
                                            topStart = 19.dp, topEnd = 19.dp
                                        )
                                    )
                                    .background(Color.Gray)) {

                                val latList = supplementDetailData?.data?.location?.coordinates
                                val markers = listOf(
                                    LatLng(
                                        (context as OrderFoodActivity).lat,
                                        (context as OrderFoodActivity).lng), // San Francisco
                                    LatLng(
                                        latList?.get(1) ?: 0.0,
                                        latList?.get(0)
                                            ?: 0.0), // Example point 1
                                )
                                GoogleMap(
                                    cameraPositionState = cameraPositionState,
                                    modifier = Modifier.fillMaxSize()) {


                                    val polylinePoints = listOf(
                                        LatLng(
                                            (context as OrderFoodActivity).lat,
                                            (context as OrderFoodActivity).lng), // San Francisco
                                        LatLng(
                                            latList?.get(1) ?: 0.0,
                                            latList?.get(0)
                                                ?: 0.0), // Example point 1

                                    )
                                    val markerIcon =
                                        BitmapDescriptorFactory.fromBitmap(
                                            BitmapFactory.decodeResource(
                                                context.resources,
                                                R.drawable.veg))

                                    markers.forEach { positions ->

                                        Marker(
                                            state = MarkerState(
                                                position = LatLng(
                                                    positions.latitude,
                                                    positions.longitude),

                                                ), icon = markerIcon)

                                    }

                                    Polyline(
                                        points = polylinePoints,
                                        color = Color(0xFF33BD8C),
                                        width = 5f)
                                }
                            }

                            Box(modifier = Modifier
                                .align(Alignment.Center)
                                .width(200.dp)
                                .height(117.dp)) {

                            }

                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(
                                        start = 22.dp, top = 22.dp, end = 22.dp, bottom = 16.dp
                                    )) {
                                Image(
                                    painter = painterResource(id = R.drawable.cross_w),
                                    contentDescription = "Back Button",
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clickable {
                                            scope.launch {
                                                if (sheetStateLocation.isVisible) {
                                                    sheetStateLocation.hide()
                                                    showBottomSheetLocation = false
                                                } else {
                                                    showBottomSheetLocation = true
                                                    sheetStateLocation.show()
                                                }
                                            }
                                        },
                                )
                            }
                        }

                        // Content below the map
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 220.dp)
                                .background(Color.White)
                                .padding(
                                    start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp
                                )
                                .offset(y = (-24).dp)) {
                            Text("${supplementDetailData?.data?.name}",
                                style = TextStyle(
                                    fontSize = 14.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold))),
                                color = Color(0xFF000000))
                            Spacer(modifier = Modifier.height(4.dp))

                           /* val resCategoryNames =
                                supplementDetailData?.data?.resCategory?.map { it.cuisineName }
                                    ?.joinToString("  |  ")
                            Text(
                                text = if (resCategoryNames.toString() != "null") " $resCategoryNames" else "",
                                style = TextStyle(
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                color = Color(0xFF8F8F8F))
                            Spacer(modifier = Modifier.height(16.dp))*/
                            androidx.compose.material.Divider(
                                color = Color(0xFFF6F6F6), thickness = 1.dp)
                            Spacer(modifier = Modifier.height(16.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = R.drawable.location_black),
                                    contentDescription = null,
                                    modifier = Modifier.size(30.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    "${supplementDetailData?.data?.addressDetails?.address}",
                                    color = Color(0xFF051117),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = R.drawable.timing_black),
                                    contentDescription = null,
                                    modifier = Modifier.size(30.dp))
                                Spacer(modifier = Modifier.width(8.dp))


                                if(!supplementDetailData?.data?.documents?.closingTime.isNullOrEmpty()) {
                                    Text(
                                        "Open till ${
                                            CommonUtils.formatTimestampToHoursAndMinutes(
                                                supplementDetailData?.data?.documents?.closingTime?.toLong()?:1780000000000)
                                        }", color = Color(0xFF051117), style = TextStyle(
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = R.drawable.rating_black),
                                    contentDescription = null,
                                    modifier = Modifier.size(30.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    "4.0 ",
                                    color = Color(0xFF051117),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    "| 10k+ Ratings",
                                    color = Color(0xFF051117),
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCustomSheet) {
        Log.d("TAG", "SupplementsDetailScreen:Selected $selectedProduct")
        val contextNew =LocalContext.current
        ModalBottomSheet(onDismissRequest = {
                showCustomSheet = false
                scope.launch { sheetState.hide() }
            },
            dragHandle = {},
            sheetState = sheetState, ) {

            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.White)
                .padding(bottom = 0.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color(0XFFE1E1E1).copy(alpha = 0.3f),
                            shape = RoundedCornerShape(topEnd = 19.dp, topStart = 19.dp)
                        )) {
                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color(0XFFE1E1E1).copy(alpha = 0.3f))
                        .padding(16.dp)) {
                        Image(painter = painterResource(id = R.drawable.cross_g),
                            contentDescription = "",
                            modifier = Modifier
                                .size(32.dp)
                                .align(Alignment.CenterStart)
                                .clickable {
                                    scope.launch {
                                        if (sheetState.isVisible) {
                                            sheetState.hide()
                                            showCustomSheet = false
                                        } else {
                                            showCustomSheet = true
                                            sheetState.show()
                                        }
                                    }
                                })
                        Text(
                            text = selectedProduct?.name?:"",
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color(0XFF333333),
                            modifier = Modifier.align(Alignment.Center))
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)) {
                    items(selectedProduct?.stock?.size?:0) {index->
                      //  val isChecked = selectedItemId.value == selectedProduct?._id.toString()
                        val stockItem = selectedProduct?.stock?.get(index)
                        val isChecked = selectedItemId.value == stockItem?._id

                        Spacer(modifier = Modifier.height(4.dp))
                        Row(modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                            .background(
                                color = Color(0XFFE1E1E1).copy(alpha = 0.3f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically) {

                            if(selectedProduct?.images?.size?:0>0) {
                                AsyncImage(
                                    model = if (selectedProduct?.images?.get(0)
                                            .isNullOrEmpty()) R.drawable.supplement else selectedProduct?.images?.get(
                                        0),
                                    contentDescription = "",
                                    modifier = Modifier
                                        .size(35.dp)
                                        .clip(RoundedCornerShape(6.dp)),
                                    contentScale = ContentScale.Crop)
                            }else{
                                AsyncImage(
                                    model =  R.drawable.supplement,
                                    contentDescription = "",
                                    modifier = Modifier
                                        .size(35.dp)
                                        .clip(RoundedCornerShape(6.dp)),
                                    contentScale = ContentScale.Crop)
                            }

                            Column(modifier = Modifier.padding(start = 12.dp)) {
                                Box(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Column(
                                            verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Text(
                                                text = selectedProduct?.name?:"",
                                                color = Color(0XFF051117),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                fontSize = 12.sp)
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                                Text(
                                                    text = "${selectedProduct?.stock?.get(index)?.size} Kg",
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    color = Color(0XFF616161))
                                                Text(
                                                    text = "|",
                                                    color = Color(0xFFDAC6C6),
                                                    fontSize = 12.sp,
                                                    textAlign = TextAlign.Start,
                                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                                                Text(text = "KD ${selectedProduct?.stock?.get(index)?.sellingPrice}",
                                                    style = TextStyle(color = Color(0XFF616161),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                                    modifier = Modifier
                                                )

                                            }
                                        }
                                    }

                                    Box(modifier = Modifier.align(Alignment.CenterEnd)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center,
                                            modifier = Modifier
                                                .border(
                                                    width = 0.5.dp,
                                                    color = Color(0xFFF5F5F5),
                                                    shape = RoundedCornerShape(8.dp)
                                                )
                                                .height(28.dp)) {

                                            androidx.compose.material3.Checkbox(
                                                checked = isChecked,
                                                onCheckedChange = { isCheckedNew ->
                                                    if (isCheckedNew) {
                                                        selectedItemId.value = stockItem?._id
                                                    } else {
                                                        selectedItemId.value = null
                                                    }
                                                },
                                                colors = CheckboxDefaults.colors(
                                                    checkedColor = Color(0xFF33BD8C), uncheckedColor = Color(
                                                        0XFF9B9E9F), checkmarkColor = Color.White))
                                        }

                                    }
                                }
                            }
                        }
                    }
                }

                androidx.compose.material.Divider(
                    color = Color(0xFFF6F6F6),
                    thickness = 3.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 6.dp, shape = RectangleShape, clip = false))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFFFFF))
                        .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 0.dp)
                        .align(Alignment.CenterHorizontally)) {

                    Row(modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically) {
                        androidx.compose.material3.Button(
                            onClick = {
                                if(selectedItemId.value!=null) {
                                    showCustomSheet = false
                                    Log.d("TAG", "SupplementsDetailScreen: $selectedItemId")
                                    CustomLoader.showLoader(context)
                                    val modelData = SupplementAddToCartRequest(
                                        selectedDeliveryOpion, selectedProduct?._id ?: "", 1, selectedItemId.value ?: "", 1, "", "supplement")
                                    supplementsViewModel.supplementAddToCart(
                                        SharedPreference.get(context).accessToken, modelData)
                                }else{
                                    showToastC(contextNew,"Please select stock")
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = Color(0XFF33BD8C))) {
                            Text(
                                text = stringResource(R.string.add_to_cart),
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                fontSize = 14.sp,
                                color = Color.White)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(30.dp))
            }

        }

    }

    if (removeCustomSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                removeCustomSheet = false
                scope.launch { sheetState.hide() }
            },
            dragHandle = {},
            sheetState = sheetState,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White)
                    .padding(bottom = 0.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color(0XFFE1E1E1).copy(alpha = 0.3f),
                            shape = RoundedCornerShape(topEnd = 19.dp, topStart = 19.dp)
                        )) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(color = Color(0XFFE1E1E1).copy(alpha = 0.3f))
                            .padding(16.dp)) {
                        val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                        Image(
                            painter = painterResource(id = R.drawable.back_btn),
                            contentDescription = null,
                            modifier = Modifier
                                .size(32.dp)
                                .graphicsLayer {
                                    scaleX = if (isRtl) -1f else 1f
                                }
                                .clickable {
                                    scope.launch {
                                        if (sheetState.isVisible) {
                                            sheetState.hide()
                                            removeCustomSheet = false
                                        } else {
                                            removeCustomSheet = true
                                            sheetState.show()
                                        }
                                    }
                                }
                        )

                        Text(
                            text = stringResource(R.string.customise_order),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color(0XFF333333),
                            modifier = Modifier.align(Alignment.Center))
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)) {
                    items(getRemoveCartDataResponse?.data?.stock?.size?:0) {index->
                        val removeDataResponse = getRemoveCartDataResponse?.data?.stock?.get(index)
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                                .background(
                                    color = Color(0XFFE1E1E1).copy(alpha = 0.3f),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically) {

                            if(getRemoveCartDataResponse?.data?.images?.size?:0>0) {
                                AsyncImage(
                                    model = if (getRemoveCartDataResponse?.data?.images?.get(0)
                                            .isNullOrEmpty()) R.drawable.supplement else getRemoveCartDataResponse?.data?.images?.get(
                                        0),
                                    contentDescription = "",
                                    modifier = Modifier
                                        .size(35.dp)
                                        .clip(RoundedCornerShape(6.dp)),
                                    contentScale = ContentScale.Crop)
                            }else{
                                AsyncImage(
                                    model = R.drawable.supplement,
                                    contentDescription = "",
                                    modifier = Modifier
                                        .size(35.dp)
                                        .clip(RoundedCornerShape(6.dp)),
                                    contentScale = ContentScale.Crop)
                            }
                            Column(modifier = Modifier.padding(start = 12.dp)) {
                                Box(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Text(text = getRemoveCartDataResponse?.data?.name?:"",
                                                color = Color(0XFF051117),
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                fontSize = 12.sp)
                                            Row(verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                                Text(
                                                    text = "${removeDataResponse?.size} Kg",
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    color = Color(0XFF616161))

                                                Text(
                                                    text = "|",
                                                    color = Color(0xFFDAC6C6),
                                                    fontSize = 12.sp,
                                                    textAlign = TextAlign.Start,
                                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                                                Text(text = "KD ${removeDataResponse?.sellingPrice}",
                                                    style = TextStyle(color = Color(0XFF616161),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                                    modifier = Modifier
                                                )
                                            }
                                        }
                                    }

                                    Box(modifier = Modifier.align(Alignment.CenterEnd)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center,
                                            modifier = Modifier
                                                .background(
                                                    color = Color.White,
                                                    shape = RoundedCornerShape(8.dp)
                                                )
                                                .border(
                                                    width = 1.dp,
                                                    color = Color(0xFFF5F5F5),
                                                    shape = RoundedCornerShape(8.dp)
                                                )
                                                .height(28.dp))
                                        {
                                            Image(painter = painterResource(id = R.drawable.subtract),
                                                contentDescription = "",
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .clickable {
                                                        removeCustomSheet = false
                                                        if (removeDataResponse?.addedQuantity?.toInt() ?: 0 > 1) {
                                                            val modelData =
                                                                SupplementAddToCartRequest(
                                                                    selectedDeliveryOpion,
                                                                    getRemoveCartDataResponse?.data?._id
                                                                        ?: "",
                                                                    1,
                                                                    removeDataResponse?._id ?: "",
                                                                    2,
                                                                    "",
                                                                    "supplement"
                                                                )
                                                            supplementsViewModel.supplementAddToCart(
                                                                SharedPreference.get(context).accessToken,
                                                                modelData
                                                            )
                                                        } else {
                                                            supplementsViewModel.removeBundleSingleQuantity(
                                                                SharedPreference.get(context).accessToken,
                                                                removeDataResponse?.cartStockId
                                                                    ?: "",
                                                                "supplement"
                                                            )
                                                        }
                                                    })

                                            Text(
                                                text = removeDataResponse?.addedQuantity?.toString()?:"0",
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0XFF616161),
                                                fontSize = 12.sp)

                                            Image(painter = painterResource(id = R.drawable.add),
                                                contentDescription = "",
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .clickable {
                                                        removeCustomSheet = false
                                                        val modelData = SupplementAddToCartRequest(
                                                            selectedDeliveryOpion,
                                                            getRemoveCartDataResponse?.data?._id
                                                                ?: "",
                                                            1,
                                                            removeDataResponse?._id ?: "",
                                                            1,
                                                            "",
                                                            "supplement"
                                                        )
                                                        supplementsViewModel.supplementAddToCart(
                                                            SharedPreference.get(context).accessToken,
                                                            modelData
                                                        )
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

    /***************filter section***********************/
    fun filterSupplementsBundle(context: Context) {
        val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
        val binding = LayoutSupplementsFilterBinding.inflate(LayoutInflater.from(context))
        dialog.setContentView(binding.root)
        dialog.show()
        binding.mHighToLow.setText("Weight Gain")
        binding.mLowToHigh.setText("Weight Loss")

        if(!supplementsViewModel?.supplementBundleFilter?.value.equals("")){
            if(supplementsViewModel?.supplementBundleFilter?.value.equals("Weight Gain")){
                binding.mHighToLow.isChecked=true
                binding.mLowToHigh.isChecked=false
            }else{
                binding.mHighToLow.isChecked=false
                binding.mLowToHigh.isChecked=true
            }
        }

        binding.mHighToLow.setOnClickListener {
            supplementsViewModel.supplementBundleFilter.value="Weight Gain"
        }
        binding.mLowToHigh.setOnClickListener {
            supplementsViewModel.supplementBundleFilter.value="Weight Loss"
        }

        binding.backBtn.setOnClickListener {
            supplementsViewModel.supplementBundleFilter.value=""
            dialog.dismiss()
        }

        binding.cancel.setOnClickListener {
            supplementsViewModel.supplementProductFilter.value=""
            supplementsViewModel.getSupplementBundle(SharedPreference.get(context).accessToken,selectedId,"","")
            dialog.dismiss()
        }

        binding.accept.setOnClickListener {
            supplementsViewModel.getSupplementBundle(SharedPreference.get(context).accessToken,selectedId,supplementsViewModel.supplementBundleFilter.value,"")
            dialog.dismiss()
        }

    }

    /***************filter section***********************/
    fun filterSupplementsProducts(context: Context) {
        val dialog = BottomSheetDialog(context, R.style.AppBottomSheetDialogTheme)
        val binding = LayoutSupplementsFilterBinding.inflate(LayoutInflater.from(context))
        dialog.setContentView(binding.root)
        dialog.show()
        binding.mHighToLow.setText("Weight Gain")
        binding.mLowToHigh.setText("Weight Loss")

        if(!supplementsViewModel?.supplementProductFilter?.value.equals("")){
            if(supplementsViewModel?.supplementProductFilter?.value.equals("Weight Gain")){
                binding.mHighToLow.isChecked=true
                binding.mLowToHigh.isChecked=false
            }else{
                binding.mHighToLow.isChecked=false
                binding.mLowToHigh.isChecked=true
            }
        }
        supplementsViewModel.supplementProductFilter.value="Weight Gain"

        binding.mHighToLow.setOnClickListener {
            supplementsViewModel.supplementProductFilter.value="Weight Gain"
        }
        binding.mLowToHigh.setOnClickListener {
            supplementsViewModel.supplementProductFilter.value="Weight Loss"
        }

        binding.backBtn.setOnClickListener {
            supplementsViewModel.supplementProductFilter.value=""
            dialog.dismiss()
        }

        binding.cancel.setOnClickListener {
            supplementsViewModel.supplementProductFilter.value=""
            supplementsViewModel.getSupplementProduct(SharedPreference.get(context).accessToken,selectedId,"","")
            dialog.dismiss()
        }

        binding.accept.setOnClickListener {
            supplementsViewModel.getSupplementProduct(SharedPreference.get(context).accessToken,selectedId,supplementsViewModel.supplementProductFilter.value,"")
            dialog.dismiss()
        }
    }

    if (refreshStatus) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            isRefreshing = false
            supplementsViewModel.getSupplementDetail(SharedPreference.get(context).accessToken,selectedId,BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString())
            supplementsViewModel.getSupplementBanner(SharedPreference.get(context).accessToken,selectedId)
            supplementsViewModel.getSupplementBundle(SharedPreference.get(context).accessToken,selectedId,"","")
            supplementsViewModel.getSupplementProduct(SharedPreference.get(context).accessToken,selectedId,"","")
            supplementsViewModel.supplementSelectedCart(SharedPreference.get(context).accessToken,selectedId)
            supplementsViewModel?.supplementProductFilter?.value=""
            supplementsViewModel?.supplementBundleFilter?.value=""
        }
    }

    val scrollOffset = with(LocalDensity.current) { 190.dp.toPx() }
    if (scrollState.value > scrollOffset) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            (context as Activity).window.insetsController?.setSystemBarsAppearance(
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
        } else {
            @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
    }

    //calling four api.
    LaunchedEffect(key1 = Unit) {
        supplementsViewModel.getSupplementDetail(SharedPreference.get(context).accessToken,selectedId,BottomNavigationActivity.lat.toString(), BottomNavigationActivity.lng.toString())
        supplementsViewModel.getSupplementBanner(SharedPreference.get(context).accessToken,selectedId)
        supplementsViewModel.getSupplementBundle(SharedPreference.get(context).accessToken,selectedId,"","")
        supplementsViewModel.getSupplementProduct(SharedPreference.get(context).accessToken,selectedId,"","")
        supplementsViewModel.supplementSelectedCart(SharedPreference.get(context).accessToken,selectedId)
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {

        SwipeRefresh(indicatorAlignment = Alignment.TopCenter,
            indicatorPadding = PaddingValues(80.dp),
            state = rememberSwipeRefreshState(isRefreshing),
            onRefresh = {
                isRefreshing = true
                refreshStatus = true
            },
            indicator = { state, trigger ->
                SwipeRefreshIndicator(
                    state = state,
                    refreshTriggerDistance = trigger,
                    contentColor = colorResource(id = R.color.green))
            }) {

            val isLoading =  supplementDetailData?.data == null
            if (isLoading) {
                Column {
                    repeat(5) {
                        AnimatedShimmerDetail()
                    }
                }
            } else {
                Box(modifier = Modifier
                    .zIndex(2f)
                    .padding(bottom = 10.dp, top = 0.dp)
                    .fillMaxWidth()
                    .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent))
                {
                    if (!showSearch) {
                        Row(modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween) {

                            Box(modifier = Modifier
                                .padding(top = 25.dp)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {

                                    supplementsViewModel.supplementBundleFilter.value = ""
                                    supplementsViewModel.supplementProductFilter.value = ""
                                    backDispatcher?.onBackPressed()
                                }
                                .clip(CircleShape)
                                .background(Color(0xFF333333).copy(alpha = 0.3f))
                                .padding(8.dp)) {

                                Image(painter = painterResource(id = R.drawable.back),
                                    contentDescription = "Back Button",
                                    modifier = Modifier.size(18.dp))
                            }

                            Text(text = "",
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                modifier = Modifier.padding(start = 10.dp),
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                            Row {
                                Box(modifier = Modifier
                                    .padding(top = 25.dp)
                                    .clickable {
                                        //  backDispatcher?.onBackPressed()
                                    }
                                    .padding(10.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF333333).copy(alpha = 0.3f))
                                    .padding(8.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.share),
                                        contentDescription = "ExitApp",
                                        modifier = Modifier.size(16.dp))
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Box(modifier = Modifier
                                    .padding(top = 25.dp)
                                    .clickable { backDispatcher?.onBackPressed() }
                                    .padding(top = 10.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF333333).copy(alpha = 0.3f))
                                    .padding(8.dp)) {

                                    Image(painter = painterResource(id = R.drawable.search_green),
                                        contentDescription = "Search",
                                        modifier = Modifier
                                            .size(16.dp)
                                            .clickable {
                                                showSearch = true
                                            })
                                }
                            }
                        }
                    } else {
                        var search by remember { mutableStateOf("") }
                        Box(modifier = Modifier
                            .zIndex(2f)
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 10.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 35.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                TextField(modifier = Modifier.fillMaxWidth(),
                                    value = search,
                                    onValueChange = {
                                        search = it
                                        supplementsViewModel.getSupplementProduct(SharedPreference.get(context).accessToken,selectedId,"",search)
                                    },
                                    singleLine = true,
                                    textStyle = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color.Black),
                                    colors = TextFieldDefaults.colors(
                                        unfocusedContainerColor = Color(0xFFF8F8F8),
                                        focusedContainerColor = Color(0xFFF8F8F8),
                                        unfocusedIndicatorColor = Color.Transparent,
                                        focusedIndicatorColor = Color.Transparent),
                                    shape = RoundedCornerShape(8.dp),
                                    placeholder = {
                                        Text(
                                            text = "Search Store/Supplements ...",
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                            color = Color(0xFFAEAEAE))
                                    },
                                    leadingIcon = {
                                        Image(
                                            painter = painterResource(id = R.drawable.search),
                                            contentDescription = "")
                                    },
                                    trailingIcon = {
                                        Image(painter = painterResource(id = R.drawable.cross),
                                            contentDescription = "cross",
                                            modifier = Modifier
                                                .size(16.dp)
                                                .clickable {
                                                    showSearch = false
                                                    supplementsViewModel.getSupplementProduct(
                                                        SharedPreference.get(context).accessToken,
                                                        selectedId,
                                                        "",
                                                        ""
                                                    )

                                                },
                                            colorFilter = ColorFilter.tint(color = Color(0xFF33BD8C)))
                                    })
                            }
                        }
                    }

                }

                Column(modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White)) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Column(modifier = Modifier.verticalScroll(scrollState))
                        {
                            Box(
                                modifier = Modifier
                                    .zIndex(2f)
                                    .padding(bottom = 10.dp)
                                    .fillMaxWidth()
                                    .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent)) {

                                AsyncImage(model = if(supplementDetailData?.data?.addressDetails?.supLogo.isNullOrEmpty()) R.drawable.supplement else supplementDetailData?.data?.addressDetails?.supLogo,
                                    contentDescription = null,
                                    contentScale = ContentScale.FillBounds,
                                    modifier = Modifier
                                        .height(250.dp)
                                        .fillMaxWidth()
                                        .background(color = Color(0xFFD5D0D0)))

                                if (SharedPreference.get(context).isLogin) {
                                    Image(painter = icon,
                                        contentDescription = "",
                                        modifier = Modifier
                                            .padding(top = 0.dp, end = 16.dp)
                                            .align(Alignment.BottomEnd)
                                            .padding(18.dp)
                                            .background(
                                                shape = CircleShape, color = Color(0xFFF5F5F5)
                                            )
                                            .padding(5.dp)
                                            .clickable {
                                                isSelected = !isSelected
                                                supplementDetailData?.data?.isWishlist = isSelected
                                                CustomLoader.showLoader(context as Activity)
                                                supplementsViewModel.addWishlistSupplment(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    SharedPreference.get(context).userID
                                                )
                                            })
                                }
                            }
                            Spacer(modifier = Modifier.height(13.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp))

                            {
                                Text(
                                    text =supplementDetailData?.data?.name ?: "",
                                    color = Color(0xFF000000),
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                                Spacer(modifier = Modifier.weight(1f))
                                Icon(
                                    Icons.Default.Star,
                                    tint = Color(0xFF1D815D),
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp))

                                Text(
                                    text = "4.3",
                                    color = Color(0xFF1D815D),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))


                                Text(
                                    text = "|",
                                    color = Color(0xFFDAC6C6),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                                Text(
                                    text = "10k+ Ratings",
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                            }
                            Spacer(modifier = Modifier.width(8.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 6.dp)
                                    .clickable(
                                        interactionSource = MutableInteractionSource(),
                                        indication = null,
                                        enabled = true
                                    ) {
                                        showBottomSheetLocation = true
                                    },
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Image(
                                    painter = painterResource(id = R.drawable.location_search_pin),
                                    contentDescription = null,
                                    modifier = Modifier.size(10.dp))

                               // if (distance.toString() != "") {
                                Text(text = "${String.format("%.2f", supplementDetailData?.data?.distanceInKm?.toDouble())}  kms",
                                    color = Color(0xFF333333),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                                // }
                                Icon(
                                    Icons.Default.KeyboardArrowRight,
                                    tint = Color(0xFF1D815D),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .width(12.dp)
                                        .height(16.dp))
                            }

                            Row(modifier = Modifier
                                .padding(horizontal = 18.dp)
                                .border(
                                    width = 1.dp, color = Color(0XFF33BD8C), shape = CircleShape
                                )
                                .background(color = Color(0XFFE6FFF5), shape = CircleShape)) {
                                Box(modifier = Modifier
                                    .width(83.dp)
                                    .padding(3.dp)
                                    .background(
                                        color = if (selectedDeliveryOpion == 1) Color(0XFF33BD8C) else Color(
                                            0XFFE6FFF5
                                        ), shape = CircleShape
                                    )
                                    .clickable {
                                        selectedDeliveryOpion = 1
                                    }, contentAlignment = Alignment.Center) {
                                    Text(
                                        text = stringResource(R.string.delivery),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(vertical = 6.dp),
                                        textAlign = TextAlign.Center,
                                        color = if (selectedDeliveryOpion == 1) Color.White else Color(
                                            0XFF33BD8C))
                                }
                                Box(modifier = Modifier
                                    .width(83.dp)
                                    .padding(3.dp)
                                    .background(
                                        color = if (selectedDeliveryOpion == 0) Color(0XFF33BD8C) else Color(
                                            0XFFE6FFF5
                                        ), shape = CircleShape
                                    )
                                    .clickable {
                                        selectedDeliveryOpion = 0
                                    }, contentAlignment = Alignment.Center) {
                                    Text(
                                        text = stringResource(R.string.takeaway),
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 6.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        fontSize = 13.sp,
                                        color = if (selectedDeliveryOpion == 0) Color.White else Color(
                                            0XFF33BD8C))
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier
                                    .padding(start = 18.dp, end = 18.dp)
                                    .fillMaxWidth()
                                    .height(62.dp)
                                    .background(
                                        color = Color.White, shape = RoundedCornerShape(12.dp)
                                    )
                                    .border(
                                        .5.dp, Color(0xFFECECEC), RoundedCornerShape(12.dp)
                                    ),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically) {
                                // Pricing & Fees Section
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally) {

                                    val feee = supplementDetailData?.data?.deliveryAmount ?: ""
                                    Text(
                                        text = "KD ${feee} Delivery Fee",
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(R.string.pricing_fees),
                                        color = Color(0xFF9D9D9D),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        textAlign = TextAlign.Center)
                                }

                                VerticalDivider(modifier = Modifier
                                    .width(1.dp)
                                    .background(Color(0xFFECECEC)))
                                // Delivery Time Section
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally) {

                                    val time = supplementDetailData?.data?.deliveryEstimatedTime ?: ""
                                    Text(
                                        text = "${time}",
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(text = "Delivery Time",
                                        color = Color(0xFF9D9D9D),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        textAlign = TextAlign.Center)
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(color = Color(0xFFE6FFF5))
                                    .height(50.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Image(
                                    painterResource(id = R.drawable.detail_page_delivery_charge),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .padding(start = 22.dp, end = 5.dp)
                                        .height(30.dp)
                                        .width(30.dp)
                                        .padding(5.dp))

                                Text(
                                    text = stringResource(R.string.get_free_delivery_order_above_kd,supplementDetailData?.data?.freeDeliveryAmount?:0),
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    textAlign = TextAlign.Center)
                            }

                            //add banner
                            Spacer(Modifier.height(12.dp))
                            val pagerState =
                                rememberPagerState(initialPage = 0, pageCount = {
                            offerData?.data?.size ?: 0 })
                            val contentPadding = 16.dp
                            val itemSpacing = 8.dp

                            val scope = rememberCoroutineScope()

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 0.dp),
                                horizontalAlignment = Alignment.CenterHorizontally) {
                                androidx.compose.foundation.pager.HorizontalPager(
                                    state = pagerState,
                                    flingBehavior = PagerDefaults.flingBehavior(
                                        state = pagerState,
                                        pagerSnapDistance = PagerSnapDistance.atMost(0)),
                                    contentPadding = PaddingValues(horizontal = contentPadding),
                                    pageSpacing = itemSpacing,

                                    ) { page ->

                                    var valueDisplay: String = ""
                                    if (offerData?.data?.get(page)?.percentDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${offerData?.data?.get(page)?.percentDiscountValue}% OFF"
                                    } else if (offerData?.data?.get(page)?.flatDiscountValue != 0) {
                                        valueDisplay =
                                            "GET ${offerData?.data?.get(page)?.flatDiscountValue} FLAT OFF"
                                    } else {
                                        valueDisplay = "BUY 1 GET 1 OFF"
                                    }

                                    Box(modifier = Modifier
                                        .fillMaxSize()
                                        .padding(0.dp), ) {
                                        AsyncImage(model = null,
                                            contentDescription = "Image",
                                            contentScale = ContentScale.FillBounds,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(83.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(color = Color(0XFFEFFDF9))
                                                .clickable(
                                                    interactionSource = MutableInteractionSource(),
                                                    indication = null,
                                                    enabled = true
                                                ) {
                                                    scope.launch {
                                                        pagerState.animateScrollToPage(page)
                                                    }
                                                })

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 15.dp)) {
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .align(Alignment.Top)) {
                                                Spacer(modifier = Modifier.height(12.dp))
                                                Text(
                                                    text = valueDisplay,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                                    fontSize = 16.sp,
                                                    color = Color(0xFF333333))
                                                Spacer(modifier = Modifier.height(6.dp))
                                                var creteria = ""
                                                if (offerData?.data?.get(page)?.eligibityCriteria == 1) {
                                                    creteria = "First Order"
                                                } else {
                                                    creteria = "Every Order"
                                                }

                                                Text(
                                                    text = "Eligible For ${creteria}",
                                                    fontSize = 11.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    color = Color(0xFF9D9D9D))
                                            }

                                            Image(
                                                painter = painterResource(id = R.drawable.offer_badge),
                                                contentDescription = "Image on the right",
                                                modifier = Modifier
                                                    .size(55.dp)
                                                    .padding(top = 16.dp))
                                        }
                                    }
                                }

                                // Custom Dots Indicator
                                DotsIndicator(
                                    totalDots = offerData?.data?.size
                                        ?: 0, // Change this to match your number of pages
                                    selectedIndex = pagerState.currentPage)
                            }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 20.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically) {

                                    Text(
                                        text = stringResource(R.string.supplement_bundle),
                                        color = Color(0xFF333333),
                                        fontSize = 16.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        textAlign = TextAlign.Center)

                                    Spacer(modifier = Modifier.weight(1f))

                                    Image(painter = painterResource(id = R.drawable.filter),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .background(
                                                color = Color(0xFFF8F8F8),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .padding(8.dp)
                                            .size(20.dp)
                                            .clickable {
                                                filterSupplementsBundle(context)
                                            })
                                }


                            if(supplementBundleData?.data?.size?:0>0) {
                                LazyRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp))
                                {
                                    items(supplementBundleData?.data?.size?:0) {index->
                                        val suppBundleData = supplementBundleData?.data?.get(index)
                                        var qty by remember { mutableStateOf(suppBundleData?.quantity) }
                                        qty = suppBundleData?.quantity

                                        Box(modifier = Modifier
                                            .fillParentMaxWidth()
                                            .wrapContentHeight()
                                            .padding(top = 10.dp, start = 16.dp)
                                            .clickable {
                                                supplementsViewModel.suppBundleId =
                                                    suppBundleData?._id.toString()
                                                navController.navigate("supplement_supplement_bundle_detail_screen")
                                            }) {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(start = 8.dp)) {

                                                Text(
                                                    text = suppBundleData?.name?:"", style = TextStyle(
                                                        color = Color(0xFF333333),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(
                                                            Font(R.font.montserrat_semibold))))

                                                Spacer(modifier = Modifier.height(8.dp))

                                                Text(
                                                    text = suppBundleData?.description?:"",
                                                    fontSize = 10.sp,
                                                    maxLines = 3,
                                                    overflow = TextOverflow.Ellipsis,
                                                    color = Color(0xFF9D9D9D),
                                                    fontFamily = FontFamily(
                                                        Font(R.font.montserrat_regular)),
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(
                                                            end = 100.dp, bottom = 8.dp
                                                        ))

                                                Spacer(modifier = Modifier.height(6.dp))

                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(bottom = 12.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.SpaceBetween) {
                                                    Column() {
                                                        Row(
                                                            verticalAlignment = Alignment.CenterVertically,
                                                            horizontalArrangement = Arrangement.spacedBy(
                                                                6.dp),
                                                            modifier = Modifier.padding(bottom = 12.dp)) {

                                                            Image(
                                                                painter = painterResource(id = R.drawable.products),
                                                                contentDescription = null,
                                                                modifier = Modifier
                                                                    .size(18.dp)
                                                                    .padding(top = 2.dp))

                                                            Text(
                                                                modifier = Modifier.clickable {},
                                                                text = stringResource(R.string.product),
                                                                style = TextStyle(
                                                                    color = Color(0xFF333333),
                                                                    fontSize = 12.sp,
                                                                    fontFamily = FontFamily(
                                                                        Font(R.font.montserrat_semibold))))

                                                            Text(
                                                                modifier = Modifier.clickable {},
                                                                text = suppBundleData?.products?.size.toString()?:"0",
                                                                style = TextStyle(
                                                                    color = Color(0xFF333333),
                                                                    fontSize = 12.sp,
                                                                    fontFamily = FontFamily(
                                                                        Font(R.font.montserrat_semibold))))

                                                        }

                                                        Row(
                                                            verticalAlignment = Alignment.CenterVertically,
                                                            horizontalArrangement = Arrangement.spacedBy(
                                                                6.dp),
                                                            modifier = Modifier.padding(bottom = 12.dp)) {
                                                            Text(
                                                                text = "KD ${suppBundleData?.price?:""}",
                                                                style = TextStyle(
                                                                    color = Color(0xFF333333),
                                                                    fontSize = 12.sp,
                                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                                modifier = Modifier)
                                                        }
                                                    }

                                                    if ((qty ?: 0) > 0) {
                                                        Box(modifier = Modifier) {
                                                            Row(
                                                                verticalAlignment = Alignment.CenterVertically,
                                                                modifier = Modifier
                                                                    .padding(end = 100.dp)
                                                                    .background(
                                                                        color = Color.White,
                                                                        shape = RoundedCornerShape(
                                                                            8.dp
                                                                        )
                                                                    )
                                                                    .border(
                                                                        width = 1.dp,
                                                                        color = Color(
                                                                            0xFFF5F5F5
                                                                        ),
                                                                        shape = RoundedCornerShape(
                                                                            8.dp
                                                                        )
                                                                    )
                                                                    .height(28.dp)) {
                                                                Image(painter = painterResource(
                                                                    id = R.drawable.subtract),
                                                                    contentDescription = "subtract",
                                                                    modifier = Modifier
                                                                        .padding(
                                                                            top = 4.dp
                                                                        )
                                                                        .size(32.dp)
                                                                        .clickable {
                                                                            CustomLoader.showLoader(
                                                                                context
                                                                            )
                                                                            if (suppBundleData?.quantity ?: 0 > 1) {
                                                                                val modelData =
                                                                                    SupplementAddToCartRequest(
                                                                                        selectedDeliveryOpion,
                                                                                        "",
                                                                                        1,
                                                                                        "",
                                                                                        2,
                                                                                        suppBundleData?._id,
                                                                                        "bundle"
                                                                                    )
                                                                                supplementsViewModel.supplementAddToCart(
                                                                                    SharedPreference.get(
                                                                                        context
                                                                                    ).accessToken,
                                                                                    modelData
                                                                                )
                                                                            } else {
                                                                                //doubt
                                                                                supplementsViewModel.removeBundleSingleQuantity(
                                                                                    SharedPreference.get(
                                                                                        context
                                                                                    ).accessToken,
                                                                                    suppBundleData?.bundleCartId.toString()
                                                                                        ?: "",
                                                                                    "bundle"
                                                                                )

                                                                            }
                                                                        })

                                                                Text(
                                                                    text = qty.toString(),
                                                                    fontSize = 14.sp,
                                                                    fontFamily = FontFamily(
                                                                        Font(R.font.montserrat_semibold)),
                                                                    color = Color(
                                                                        0xFF333333),
                                                                    modifier = Modifier)

                                                                Image(painter = painterResource(
                                                                    id = R.drawable.add),
                                                                    contentDescription = "add",
                                                                    modifier = Modifier
                                                                        .padding(
                                                                            top = 4.dp
                                                                        )
                                                                        .size(32.dp)
                                                                        .clickable {
                                                                            CustomLoader.showLoader(
                                                                                context
                                                                            )
                                                                            val modelData =
                                                                                SupplementAddToCartRequest(
                                                                                    selectedDeliveryOpion,
                                                                                    "",
                                                                                    1,
                                                                                    "",
                                                                                    1,
                                                                                    suppBundleData?._id,
                                                                                    "bundle"
                                                                                )
                                                                            supplementsViewModel.supplementAddToCart(
                                                                                SharedPreference.get(
                                                                                    context
                                                                                ).accessToken,
                                                                                modelData
                                                                            )
                                                                        })
                                                            }
                                                        }
                                                    } else {
                                                        Image(painter = painterResource(
                                                            id = R.drawable.add_cart),
                                                            contentDescription = null,
                                                            modifier = Modifier
                                                                .padding(end = 100.dp)
                                                                .height(30.dp)
                                                                .width(30.dp)
                                                                .clickable {
                                                                    CustomLoader.showLoader(context)
                                                                    val modelData =
                                                                        SupplementAddToCartRequest(
                                                                            selectedDeliveryOpion,
                                                                            "",
                                                                            1,
                                                                            "",
                                                                            1,
                                                                            suppBundleData?._id,
                                                                            "bundle"
                                                                        )
                                                                    supplementsViewModel.supplementAddToCart(
                                                                        SharedPreference.get(context).accessToken,
                                                                        modelData
                                                                    )
                                                                })
                                                    }
                                                }

                                                Spacer(modifier = Modifier.height(6.dp))

                                            }

                                            Box(
                                                modifier = Modifier
                                                    .padding(bottom = 24.dp)
                                                    .align(Alignment.CenterEnd)
                                                    .padding(end = 12.dp)) {

                                                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                                                    Box {
                                                        AsyncImage(model = if(suppBundleData?.image.isNullOrEmpty()) R.drawable.supplement else suppBundleData?.image,
                                                            contentDescription = null,
                                                            contentScale = ContentScale.Crop,
                                                            modifier = Modifier
                                                                .width(80.dp)
                                                                .height(82.dp)
                                                                .clip(
                                                                    RoundedCornerShape(6.dp)
                                                                )
                                                                .background(
                                                                    color = Color(
                                                                        0xFFD5D0D0
                                                                    )
                                                                ))


                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }else{
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "No Supplements Bundle",
                                    color = Color.Gray,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(start = 50.dp),
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    textAlign = TextAlign.Center)
                            }


                            Spacer(Modifier.height(0.dp))

                                Row(modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically) {

                                    Text(
                                        text = stringResource(R.string.supplements_products),
                                        color = Color(0xFF333333),
                                        fontSize = 16.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        textAlign = TextAlign.Center)

                                    Spacer(modifier = Modifier.weight(1f))

                                    Image(painter = painterResource(id = R.drawable.filter),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .background(
                                                color = Color(0xFFF8F8F8),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .padding(8.dp)
                                            .size(20.dp)
                                            .clickable {
                                                filterSupplementsProducts(context)
                                            })
                                }


                            if(supplementProductData?.data?.size?:0>0) {
                                LazyVerticalGrid(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 10.dp, bottom = 70.dp)
                                        .heightIn(max = 2000.dp),
                                    columns = GridCells.Fixed(2),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp))
                                {

                                    items(supplementProductData?.data?.size?:0) { index ->
                                        val suppProductData = supplementProductData?.data?.get(index)
                                        var qty by remember { mutableStateOf(suppProductData?.quantity) }
                                        qty = suppProductData?.quantity
                                        Column(modifier = Modifier
                                            .clickable {
                                                supplementsViewModel.selectedSupplementRoute.value =
                                                    "supplementDetail"
                                                supplementsViewModel.suppProductId =
                                                    suppProductData?._id.toString()
                                                supplementsViewModel.deliveryOption =
                                                    selectedDeliveryOpion
                                                navController.navigate("supplement_product_detail_screen")
                                            }
                                            .padding(
                                                start = if (index == 0) 16.dp else 16.dp,
                                                end = 12.dp
                                            )
                                            .width(181.dp)
                                            .height(250.dp)
                                            .background(
                                                color = Color.White, shape = RoundedCornerShape(
                                                    topStart = 10.dp, topEnd = 10.dp
                                                )
                                            ))
                                        {
                                            Box(modifier = Modifier
                                                .fillMaxWidth()
                                                .height(160.dp)
                                                .clipToBounds()
                                                .clickable {
                                                    supplementsViewModel.selectedSupplementRoute.value =
                                                        "supplementDetail"
                                                    supplementsViewModel.suppProductId =
                                                        suppProductData?._id.toString()
                                                    supplementsViewModel.deliveryOption =
                                                        selectedDeliveryOpion
                                                    navController.navigate("supplement_product_detail_screen")
                                                }) {

                                                if(suppProductData?.images?.size?:0>0){
                                                    AsyncImage(model = if(suppProductData?.images?.get(0).isNullOrEmpty()) R.drawable.supplement else suppProductData?.images?.get(0),
                                                        contentDescription = null,
                                                        contentScale = ContentScale.Crop,
                                                        modifier = Modifier
                                                            .size(
                                                                width = 150.dp, height = 145.dp
                                                            )
                                                            .clip(
                                                                RoundedCornerShape(
                                                                    10.dp
                                                                )
                                                            )
                                                            .clickable {
                                                                supplementsViewModel.selectedSupplementRoute.value =
                                                                    "supplementDetail"
                                                                supplementsViewModel.suppProductId =
                                                                    suppProductData?._id.toString()
                                                                supplementsViewModel.deliveryOption =
                                                                    selectedDeliveryOpion
                                                                navController.navigate("supplement_product_detail_screen")
                                                            })
                                                }else{
                                                    AsyncImage(model =  R.drawable.supplement,
                                                        contentDescription = null,
                                                        contentScale = ContentScale.Crop,
                                                        modifier = Modifier
                                                            .size(width = 150.dp, height = 145.dp)
                                                            .clip(RoundedCornerShape(10.dp))
                                                            .clickable {
                                                                supplementsViewModel.selectedSupplementRoute.value =
                                                                    "supplementDetail"
                                                                supplementsViewModel.suppProductId =
                                                                    suppProductData?._id.toString()
                                                                supplementsViewModel.deliveryOption =
                                                                    selectedDeliveryOpion
                                                                navController.navigate("supplement_product_detail_screen")
                                                            })
                                                }

                                                if ((qty?: 0) > 0) {
                                                    Box(
                                                        modifier = Modifier
                                                            .align(Alignment.BottomEnd)
                                                            .padding(end = 9.dp, bottom = 12.dp)
                                                            .offset(y = 6.dp)) {
                                                        Row(
                                                            verticalAlignment = Alignment.CenterVertically,
                                                            modifier = Modifier
                                                                .background(
                                                                    color = Color(0xFFFFFFFF),
                                                                    shape = RoundedCornerShape(8.dp)
                                                                )
                                                                .border(
                                                                    width = 1.dp,
                                                                    color = Color(0xFFF5F5F5),
                                                                    shape = RoundedCornerShape(
                                                                        8.dp
                                                                    )
                                                                )
                                                                .height(28.dp)) {
                                                            Image(painter = painterResource(
                                                                id = R.drawable.subtract),
                                                                contentDescription = "subtract",
                                                                modifier = Modifier
                                                                    .padding(top = 4.dp)
                                                                    .size(32.dp)
                                                                    .clickable {
                                                                        removeCustomSheet = true
                                                                        supplementsViewModel?.getSupplementRemoveData(
                                                                            SharedPreference.get(
                                                                                context
                                                                            ).accessToken,
                                                                            suppProductData?._id.toString()
                                                                        )
                                                                    })

                                                            Text(
                                                                text = qty.toString(),
                                                                fontSize = 14.sp,
                                                                fontFamily = FontFamily(
                                                                    Font(R.font.montserrat_semibold)),
                                                                color = Color(0xFF333333),
                                                                modifier = Modifier)

                                                            Image(painter = painterResource(id = R.drawable.add),
                                                                contentDescription = "add",
                                                                modifier = Modifier
                                                                    .padding(top = 4.dp)
                                                                    .size(32.dp)
                                                                    .clickable {
                                                                        showCustomSheet = true
                                                                        selectedProduct =
                                                                            suppProductData
                                                                    })
                                                        }
                                                    }
                                                } else {
                                                    Image(painter = painterResource(id = R.drawable.add_cart),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .align(Alignment.BottomEnd)
                                                            .size(38.dp)
                                                            .padding(bottom = 9.dp, end = 12.dp)
                                                            .offset(y = 4.dp)
                                                            .clickable {
                                                                showCustomSheet = true
                                                                selectedProduct = suppProductData

                                                            })
                                                }
                                            }

                                            Column(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .padding(start = 8.dp)
                                                    .background(color = Color.White)) {
                                                Spacer(modifier = Modifier.height(10.dp))
                                                Text(
                                                    text = suppProductData?.name?:"", style = TextStyle(
                                                        color = Color(0xFF333333),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                                Spacer(modifier = Modifier.height(4.dp))
                                                Text(
                                                    text = "${suppProductData?.stock?.get(0)?.size.toString()}Kg",
                                                    style = TextStyle(
                                                        color = Color(0xFF9D9D9D), fontSize = 10.sp),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    modifier = Modifier.padding())

                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(top = 4.dp),
                                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                                    verticalAlignment = Alignment.CenterVertically) {

                                                    Image(
                                                        painter = painterResource(id = R.drawable.rating_star),
                                                        contentDescription = null,
                                                        modifier = Modifier.size(12.dp))

                                                    Text(
                                                        text = "4.3",
                                                        style = TextStyle(
                                                            color = Color(0xFF1D815D),
                                                            fontSize = 12.sp,
                                                            fontFamily = FontFamily(Font(R.font.montserrat_medium))),
                                                        modifier = Modifier)

                                                    Text(
                                                        text = "|",
                                                        style = TextStyle(
                                                            color = Color(0xFFECECEC),
                                                            fontSize = 10.sp,
                                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                        modifier = Modifier)

                                                    Text(
                                                        text = "KD ${suppProductData?.stock?.get(0)?.sellingPrice}",
                                                        style = TextStyle(
                                                            color = Color(0xFF333333),
                                                            fontSize = 10.sp,
                                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                        modifier = Modifier)
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Text(text = "KD ${suppProductData?.stock?.get(0)?.mrp}",
                                                            style = TextStyle(color = Color(0xFF999999),
                                                                fontSize = 8.sp,
                                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                            modifier = Modifier
                                                        )
                                                        Canvas(modifier = Modifier.matchParentSize()) {
                                                            val textWidth = size.width
                                                            val textHeight = size.height
                                                            drawLine(
                                                                color = Color(0xFF999999),
                                                                start = Offset(0f, textHeight / 2),
                                                                end = Offset(textWidth, textHeight / 2),
                                                                strokeWidth = 1.dp.toPx())
                                                        }
                                                    }

                                                }
                                            }
                                        }
                                    }

                                }
                            }else{
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = stringResource(R.string.no_supplements_products),
                                    color = Color.Gray,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(start = 50.dp),
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    textAlign = TextAlign.Center)
                            }


                        }

                            Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)) {

                                if ((selectedCartResponse?.data?.totalItems ?: 0) > 0) {
                                 /*   Divider(color = Color(0xFFF6F6F6),
                                thickness = 3.dp, modifier = Modifier
                                            .fillMaxWidth()
                                            .shadow(
                                                elevation = 6.dp,
                                                shape = RectangleShape,
                                                clip = false))*/

                            Box(modifier = Modifier
                                .fillMaxWidth()
//                                .background(Color(0xFFFFFFFF))
                                .padding(start = 4.dp, top = 16.dp, bottom =   WindowInsets.navigationBars
                                    .asPaddingValues()
                                    .calculateBottomPadding()
                                    .takeIf { it > 0.dp } ?: 16.dp, end = 4.dp)
                                .align(Alignment.CenterHorizontally))
                            {
                                Button(
                                    onClick = {
                                        (context as OrderFoodActivity).supplementCartId =selectedCartResponse?.data?._id.toString()
                                        (context as OrderFoodActivity).selectedIdSupplement= selectedId.toString()
                                        navController.navigate("supplements_cart_screen")
                                    },
                                    colors = ButtonDefaults.buttonColors(colorResource(id = R.color.green)),
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(56.dp)
                                        .padding(horizontal = 16.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()) {
                                        Text(
                                            text = "${selectedCartResponse?.data?.totalItems} items | KD ${selectedCartResponse?.data?.totalAmount}",
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            modifier = Modifier.padding(start = 12.dp))

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(end = 12.dp)) {
                                            Icon(
                                                painter = painterResource(id = R.drawable.view_cart),
                                                contentDescription = "Cart Icon",
                                                tint = Color.White,
                                                modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            // Text "View Cart"
                                            Text(
                                                text = stringResource(R.string.view_cart),
                                                color = Color.White,
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            )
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

    }
}