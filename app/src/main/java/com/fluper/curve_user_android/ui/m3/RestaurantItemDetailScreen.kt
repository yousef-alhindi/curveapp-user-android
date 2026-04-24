package com.fluper.curve_user_android.ui.m3

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Build
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.annotation.RequiresApi
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.AddToCartRequest
import com.fluper.curve_user_android.request.SiggestionIteRequest
import com.fluper.curve_user_android.response.GetRestuarntMenusResponse
import com.fluper.curve_user_android.ui.AnimatedShimmerDetail
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.getAmount
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.util.toColor
import com.fluper.curve_user_android.util.toColorIntSafe
import com.fluper.curve_user_android.util.toColorOrDefault
import com.fluper.curve_user_android.util.toColorSafe
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("RememberReturnType", "UnrememberedMutableInteractionSource")
@OptIn(
    ExperimentalFoundationApi::class,
    ExperimentalPagerApi::class,
    ExperimentalMaterialApi::class,
    ExperimentalMaterial3Api::class
)
@Composable
fun DetailsScreen(
    viewModel: M1ViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    context: Activity,
    navController: NavHostController
) {


    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    )
    {


        viewModel.logout.observe((context as ComponentActivity)) {
            if (it) {
                showToastC(context, "Session Expired, Please Login Again")
                SharedPreference.get(context).isLogin = false
                val intent = Intent(context, NumberLoginActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
                context.startActivity(intent)
            }
        }
        val context = LocalContext.current
        var showCartCount by remember { mutableStateOf(false) }
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        var selectedId =
            if (context is OrderFoodActivity) (context as OrderFoodActivity).selectedId else (context as RastaurantBannerOfferScreen).selectedId
        var distance =
            if (context is OrderFoodActivity) (context as OrderFoodActivity).distance else (context as RastaurantBannerOfferScreen).distance
        Log.d("TAG", "DetailsScreen: n $distance")
        val selectedMenuId by viewModel.MenuItemId.observeAsState()
        val checkedItemIds = remember { mutableStateListOf<String>() }
        val itemData by viewModel.getRestuarntDetailsItemsApi.observeAsState()
        val removeData by viewModel.removeCartResponse.observeAsState()
        val cartResponse by viewModel.addToCartResponse.observeAsState()
        var showBottomSheetMoreDetails1 by remember { mutableStateOf(false) }

        var showBottomSheetMoreDetails by remember { mutableStateOf(false) }

        val sheetStateMoreDetails1 = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val sheetStateMoreDetails = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val getItemByCart by viewModel.responseGetItemByCart.observeAsState()
        val cartData by viewModel.getSelectedCartResponse.observeAsState()
        val offerData by viewModel.responseResHighlight.observeAsState()
        val recommendedList by viewModel.recommendedListResponse.observeAsState()
        var vegVisible by remember { mutableStateOf(true) }
        var nonVegVisible by remember { mutableStateOf(true) }

        val customResData by viewModel.getRestuarntCustomsItemsApi.observeAsState()
        var showBottomSheet1 by remember {
            mutableStateOf(false)
        }

        var mCartType by remember { mutableStateOf("1") }
        var isActive by remember { mutableStateOf(true) }
        var isWorkingDays by remember { mutableStateOf(true) }
        var mRecommenededSelected by remember { mutableStateOf("0") }
        var selectedDeliveryOpion by remember { mutableStateOf(1) }
        val sheetState1 = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val addedToCartState = remember { mutableStateListOf<Boolean>() }
        var showBottomSheet by remember {
            mutableStateOf(false)
        }
        var instruction by remember { mutableStateOf("") }
        var instructionValue = ""
        var showCustomSheet by remember {
            mutableStateOf(
                false
            )
        }
        val scope = rememberCoroutineScope()

        val sheetState = rememberModalBottomSheetState(
            skipPartiallyExpanded = true
        )

        LaunchedEffect(cartResponse) {
            cartResponse?.let { response ->
                Toast.makeText(
                    context,
                     "Item added to cart",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }


        if (cartResponse?.success == true || removeData?.success == true) {
            viewModel.getRestaurantsDetailsItemsApi(
                SharedPreference.get(context).accessToken,
                selectedId.toString(),
                CommonUtils.ITEMTYPE.BOTH.type,
                "",
                ""
            )
            val model = SiggestionIteRequest(SharedPreference.get(context).userID)
            viewModel.recommendedListApi(
                selectedId,
                SharedPreference.get(context).accessToken,
                model
            )
            viewModel.getSelectedCart(
                selectedId.toString(),
                SharedPreference.get(context).accessToken
            )
            viewModel.httpGetItemByCart(
                SharedPreference.get(context).accessToken,
                viewModel.menuData.value?._id.toString(),
                selectedId.toString()
            )
            cartResponse?.success = false
            removeData?.success = false
        }

        LaunchedEffect(key1 = Unit) {
            //  CustomLoader.showLoader(context as Activity)
            viewModel.getRestaurantsDetailsApi(
                SharedPreference.get(context).accessToken,
                selectedId.toString(),
                BottomNavigationActivity.lng.toString(),
                BottomNavigationActivity.lat.toString()
            )

            viewModel.getRestaurantsDetailsItemsApi(
                SharedPreference.get(context).accessToken,
                selectedId.toString(),
                CommonUtils.ITEMTYPE.BOTH.type,
                "",
                ""
            )
            viewModel.httpGetResHighlight(SharedPreference.get(context).accessToken, selectedId)
            val model = SiggestionIteRequest(SharedPreference.get(context).userID)
            viewModel.recommendedListApi(
                selectedId,
                SharedPreference.get(context).accessToken,
                model
            )

            viewModel.getSelectedCart(
                selectedId.toString(), SharedPreference.get(context).accessToken
            )

        }
        val data by viewModel.getRestuarntDetailsApi.observeAsState()

        var isRefreshing by remember { mutableStateOf(false) }
        var refreshStatus by remember { mutableStateOf(false) }

        var showSearch by remember { mutableStateOf(false) }
        var isSelected by remember { mutableStateOf(data?.data?.isWishlist ?: false) }
        if (data?.data?.isWishlist == true) {
            isSelected = true
        } else {
            isSelected = false
        }

        val icon = if (isSelected) {
            painterResource(id = R.drawable.faavourite_active)
        } else {
            painterResource(id = R.drawable.faavourite_inactive)
        }

        if (refreshStatus) {
            LaunchedEffect(Unit) {
                kotlinx.coroutines.delay(2000)
                isRefreshing = false
                viewModel.getRestaurantsDetailsApi(
                    SharedPreference.get(context).accessToken,
                    selectedId.toString(),
                    BottomNavigationActivity.lng.toString(),
                    BottomNavigationActivity.lat.toString()
                )

                viewModel.getRestaurantsDetailsItemsApi(
                    SharedPreference.get(context).accessToken,
                    selectedId.toString(),
                    CommonUtils.ITEMTYPE.BOTH.type,
                    "",
                    ""
                )
                viewModel.httpGetResHighlight(SharedPreference.get(context).accessToken, selectedId)
                val model = SiggestionIteRequest(SharedPreference.get(context).userID)
                viewModel.recommendedListApi(
                    selectedId, SharedPreference.get(context).accessToken,
                    model
                )

                viewModel.getSelectedCart(
                    selectedId.toString(), SharedPreference.get(context).accessToken
                )
            }
        }

        if (showBottomSheetMoreDetails1) {
            ModalBottomSheet(
                onDismissRequest = {
                    showBottomSheetMoreDetails1 = false
                    scope.launch { sheetStateMoreDetails1.hide() }
                },
                dragHandle = {},
                sheetState = sheetStateMoreDetails1,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(
                            Color.White, shape = RoundedCornerShape(
                                topStart = 19.dp, topEnd = 19.dp
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Header
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .background(
                                    color = Color(0xFFF7F7F7)
                                )
                        ) {
                            // Back Button
                            Box(
                                modifier = Modifier
                                    .align(
                                        Alignment.TopStart
                                    )
                                    .padding(
                                        start = 18.dp, top = 16.dp
                                    )
                                    .size(18.dp)
                            ) {
                                Image(
                                    painter = painterResource(
                                        id = R.drawable.cross_c
                                    ),
                                    contentDescription = "Back Button",
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clickable {
                                            scope.launch {
                                                if (sheetStateMoreDetails1.isVisible) {
                                                    sheetStateMoreDetails1.hide()
                                                    showBottomSheetMoreDetails1 = false
                                                } else {
                                                    showBottomSheetMoreDetails1 = true
                                                    sheetStateMoreDetails1.show()
                                                }
                                            }
                                        },
                                )
                            }

                            Text(
                                text = "${viewModel.menuData.value?.name}",
                                fontSize = 14.sp,
                                color = Color(0xFF333333),
                                textAlign = TextAlign.Center,
                                fontFamily = FontFamily(
                                    Font(R.font.montserrat_semibold)
                                ),
                                modifier = Modifier
                                    .align(
                                        Alignment.Center
                                    )
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp)
                            )
                        }

                        Column(
                            modifier = Modifier.padding(
                                16.dp
                            )
                        ) {

                            // Description
                            Text(
                                text = "${viewModel.menuData.value?.description}",
                                fontSize = 10.sp,
                                color = Color(0xFF9D9D9D),
                                fontFamily = FontFamily(
                                    Font(R.font.montserrat_regular)
                                ),
                                modifier = Modifier.padding(
                                    bottom = 8.dp
                                )
                            )
                            // Stats
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(
                                    6.dp
                                )
                            ) {
                                Text(
                                    text = stringResource(R.string._1_most_liked),
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_semibold)
                                    ),
                                    color = (data?.data?.colorCode ?: "").toColor()
                                )
                                Text(
                                    text = "|", fontFamily = FontFamily(
                                        Font(R.font.montserrat_semibold)
                                    ), color = Color.Gray
                                )
                                Row {
                                    Icon(
                                        painter = painterResource(
                                            id = R.drawable.like
                                        ),
                                        contentDescription = null,
                                        tint = Color(
                                            0xFF333333
                                        )
                                    )
                                    Spacer(
                                        modifier = Modifier.width(
                                            6.dp
                                        )
                                    )
                                    Text(
                                        text = "100% (67)", fontSize = 12.sp, color = Color(
                                            0XFF333333
                                        ), fontFamily = FontFamily(
                                            Font(R.font.montserrat_regular)
                                        )
                                    )
                                }
                                Text(
                                    text = "|", fontFamily = FontFamily(
                                        Font(R.font.montserrat_semibold)
                                    ), color = Color.Gray
                                )

                                Text(
                                    text = "KD ${viewModel.menuData.value?.price}",
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_bold)
                                    ),
                                    fontSize = 12.sp,
                                    color = Color(0xFF333333)
                                )
                            }
                            Spacer(
                                modifier = Modifier.height(
                                    8.dp
                                )
                            )
                            // Nutritional Information
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp) // Padding outside the box
                                    .background(
                                        color = (data?.data?.colorCode ?: "").toColor()
                                            .copy(alpha = 0.1f)
                                    ) // Background color
                                    .clip(
                                        RoundedCornerShape(
                                            topStart = 8.dp,
                                            topEnd = 8.dp
                                        )
                                    ) // Apply rounded corners
                                    .padding(16.dp) // Padding inside the box
                                , contentAlignment = Alignment.Center
                            ) {

                                var cal = viewModel.menuData.value?.nutrition?.calories
                                var calText: String? = null
                                if (cal != null) {
                                    calText = if (cal > 999) {
                                        "${cal / 1000} kcal"
                                    } else {
                                        "$cal kcal"
                                    }
                                }

                                Text(
                                    text = calText ?: "",
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_semibold)
                                    ),
                                    color = Color(0xFF33BD8C)
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(
                                    10.dp
                                )
                            )
                            LazyRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                val itemN = viewModel.menuData.value?.nutrition

                                val proteinInGrams = itemN?.protein?.toDouble() ?: 0.0
                                val formattedProteinText = if (proteinInGrams >= 1000) {
                                    val proteinInKg = proteinInGrams / 1000
                                    "%.3f kg".format(proteinInKg)
                                } else {
                                    "%.0f g".format(proteinInGrams)
                                }

                                val carbsInGrams = itemN?.carbs?.toDouble() ?: 0.0
                                val formattedCarbsText = if (carbsInGrams >= 1000) {
                                    val carbsInKg = carbsInGrams / 1000
                                    "%.3f kg".format(carbsInKg)
                                } else {
                                    "%.0f g".format(carbsInGrams)
                                }

                                val fatInGrams = itemN?.fat?.toDouble() ?: 0.0
                                val formattedfatText = if (fatInGrams >= 1000) {
                                    val fatInKg = proteinInGrams / 1000
                                    "%.3f kg".format(fatInKg)
                                } else {
                                    "%.0f g".format(fatInGrams)
                                }

                                val nutrients = listOf(
                                    Nutrient(
                                        label = "Protein", value = "${formattedProteinText}"
                                    ),
                                    Nutrient(
                                        label = "Carbs", value = "${formattedCarbsText}"
                                    ),
                                    Nutrient(
                                        label = "Fat", value = "${formattedfatText}"
                                    ),
                                )

                                items(nutrients.size) { index ->
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(
                                            horizontal = 8.dp
                                        )
                                    ) {
                                        Text(
                                            text = nutrients[index].value,
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_bold)
                                            ),
                                            color = Color(
                                                0xFF333333
                                            )
                                        )
                                        Spacer(
                                            modifier = Modifier.height(
                                                6.dp
                                            )
                                        )
                                        Text(
                                            text = nutrients[index].label,
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_regular)
                                            ),
                                            color = Color(
                                                0xFF333333
                                            )
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }

        //recommended  details
        if (showBottomSheetMoreDetails) {
            ModalBottomSheet(onDismissRequest = {
                showBottomSheetMoreDetails = false
                scope.launch { sheetStateMoreDetails.hide() }
            }, dragHandle = {}, sheetState = sheetStateMoreDetails) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(
                            Color.White, shape = RoundedCornerShape(
                                topStart = 19.dp, topEnd = 19.dp
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .background(
                                    color = Color(0xFFF7F7F7)
                                )
                        ) {
                            // Back Button
                            Box(
                                modifier = Modifier
                                    .align(
                                        Alignment.TopStart
                                    )
                                    .padding(
                                        start = 18.dp, top = 16.dp
                                    )
                                    .size(18.dp)
                            ) {
                                Image(
                                    painter = painterResource(
                                        id = R.drawable.cross_c
                                    ),
                                    contentDescription = "Back Button",
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clickable {
                                            scope.launch {
                                                if (sheetStateMoreDetails.isVisible) {
                                                    sheetStateMoreDetails.hide()
                                                    showBottomSheetMoreDetails = false
                                                } else {
                                                    showBottomSheetMoreDetails = true
                                                    sheetStateMoreDetails.show()
                                                }
                                            }
                                        },
                                )
                            }

                            Text(
                                text = "${viewModel.recommendData.value?.name}",
                                fontSize = 14.sp,
                                color = Color(0xFF333333),
                                textAlign = TextAlign.Center,
                                fontFamily = FontFamily(
                                    Font(R.font.montserrat_semibold)
                                ),
                                modifier = Modifier
                                    .align(
                                        Alignment.Center
                                    )
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp)
                            )
                        }

                        Column(
                            modifier = Modifier.padding(
                                16.dp
                            )
                        ) {

                            Text(
                                text = "${viewModel.recommendData.value?.description}",
                                fontSize = 10.sp,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis,
                                color = Color(0xFF9D9D9D),
                                fontFamily = FontFamily(
                                    Font(R.font.montserrat_regular)
                                ),
                                modifier = Modifier.padding(
                                    bottom = 8.dp
                                )
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(
                                    6.dp
                                )
                            ) {
                                Text(
                                    text = stringResource(R.string._1_most_liked),
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_semibold)
                                    ),
                                    color = (data?.data?.colorCode ?: "").toColor()
                                )
                                Text(
                                    text = "|", fontFamily = FontFamily(
                                        Font(R.font.montserrat_semibold)
                                    ), color = Color.Gray
                                )
                                Row {
                                    Icon(
                                        painter = painterResource(
                                            id = R.drawable.like
                                        ),
                                        contentDescription = null,
                                        tint = Color(
                                            0xFF333333
                                        )
                                    )
                                    Spacer(
                                        modifier = Modifier.width(
                                            6.dp
                                        )
                                    )
                                    Text(
                                        text = "100% (67)", fontSize = 12.sp, color = Color(
                                            0XFF333333
                                        ), fontFamily = FontFamily(
                                            Font(R.font.montserrat_regular)
                                        )
                                    )
                                }
                                Text(
                                    text = "|", fontFamily = FontFamily(
                                        Font(R.font.montserrat_semibold)
                                    ), color = Color.Gray
                                )

                                Text(
                                    text = "KD ${viewModel.recommendData.value?.price}",
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_bold)
                                    ),
                                    fontSize = 12.sp,
                                    color = Color(0xFF333333)
                                )
                            }
                            Spacer(
                                modifier = Modifier.height(
                                    8.dp
                                )
                            )
                            // Nutritional Information
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                                    .background(
                                        color = (data?.data?.colorCode ?: "").toColor()
                                            .copy(alpha = 0.2f)
                                    )
                                    .clip(
                                        RoundedCornerShape(
                                            topStart = 8.dp, topEnd = 8.dp
                                        )
                                    )
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {

                                var cal = viewModel.recommendData.value?.nutrition?.calories
                                var calText: String? = null
                                if (cal != null) {
                                    calText = if (cal > 999) {
                                        "${cal / 1000} kcal"
                                    } else {
                                        "$cal kcal"
                                    }
                                }

                                Text(
                                    text = calText ?: "",
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_semibold)
                                    ),
                                    color = (data?.data?.colorCode ?: "").toColor()
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(
                                    10.dp
                                )
                            )
                            LazyRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                val itemN = viewModel.recommendData.value?.nutrition

                                val proteinInGrams = itemN?.protein?.toDouble() ?: 0.0
                                val formattedProteinText = if (proteinInGrams >= 1000) {
                                    val proteinInKg = proteinInGrams / 1000
                                    "%.3f kg".format(proteinInKg)
                                } else {
                                    "%.0f g".format(proteinInGrams)
                                }

                                val carbsInGrams = itemN?.carbs?.toDouble() ?: 0.0
                                val formattedCarbsText = if (carbsInGrams >= 1000) {
                                    val carbsInKg = carbsInGrams / 1000
                                    "%.3f kg".format(carbsInKg)
                                } else {
                                    "%.0f g".format(carbsInGrams)
                                }

                                val fatInGrams = itemN?.fat?.toDouble() ?: 0.0
                                val formattedfatText = if (fatInGrams >= 1000) {
                                    val fatInKg = proteinInGrams / 1000
                                    "%.3f kg".format(fatInKg)
                                } else {
                                    "%.0f g".format(fatInGrams)
                                }

                                val nutrients = listOf(
                                    Nutrient(
                                        label = "Protein", value = "${formattedProteinText}"
                                    ),
                                    Nutrient(
                                        label = "Carbs", value = "${formattedCarbsText}"
                                    ),
                                    Nutrient(
                                        label = "Fat", value = "${formattedfatText}"
                                    ),
                                )

                                items(nutrients.size) { index ->
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(
                                            horizontal = 8.dp
                                        )
                                    ) {
                                        Text(
                                            text = nutrients[index].value,
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_bold)
                                            ),
                                            color = Color(
                                                0xFF333333
                                            )
                                        )
                                        Spacer(
                                            modifier = Modifier.height(
                                                6.dp
                                            )
                                        )
                                        Text(
                                            text = nutrients[index].label,
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_regular)
                                            ),
                                            color = Color(
                                                0xFF333333
                                            )
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }

        var showBottomSheetLocation by remember { mutableStateOf(false) }
        val sheetStateLocation = rememberModalBottomSheetState(skipPartiallyExpanded = true)

        if (showBottomSheetLocation) {
            ModalBottomSheet(
                onDismissRequest = {
                    showBottomSheetLocation = false
                    scope.launch { sheetStateLocation.hide() }
                },
                dragHandle = {},
                sheetState = sheetStateLocation,
//                scrimColor = Color.Gray.copy(alpha = 0.5f)
                /*scrimColor = Color.Transparent.copy(alpha=0.2f)*/
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                        .background(
                            Color.White, shape = RoundedCornerShape(
                                topStart = 19.dp, topEnd = 19.dp
                            )
                        )
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.White)
                        ) {
                            // Background map with a curved top
                            Box(modifier = Modifier.fillMaxWidth()) {
                                val cameraPositionState =
                                    rememberCameraPositionState {
                                        position = CameraPosition.fromLatLngZoom(
                                            LatLng(28.606464, 77.3881856), 12f
                                        )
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
                                        .background(Color.Gray)
                                ) {

                                    val latList = data?.data?.location?.coordinates
                                    val markers = listOf(
                                        LatLng(
                                            (context as OrderFoodActivity).lat,
                                            (context as OrderFoodActivity).lng
                                        ), // San Francisco
                                        LatLng(
                                            latList?.get(1) ?: 0.0,
                                            latList?.get(0)
                                                ?: 0.0
                                        ), // Example point 1
                                    )
                                    GoogleMap(
                                        cameraPositionState = cameraPositionState,
                                        modifier = Modifier.fillMaxSize()
                                    ) {


                                        val polylinePoints = listOf(
                                            LatLng(
                                                (context as OrderFoodActivity).lat,
                                                (context as OrderFoodActivity).lng
                                            ), // San Francisco
                                            LatLng(
                                                latList?.get(1) ?: 0.0,
                                                latList?.get(0)
                                                    ?: 0.0
                                            ), // Example point 1

                                        )
                                        val markerIcon =
                                            BitmapDescriptorFactory.fromBitmap(
                                                BitmapFactory.decodeResource(
                                                    context.resources,
                                                    R.drawable.veg
                                                )
                                            )

                                        markers.forEach { positions ->

                                            Marker(
                                                state = MarkerState(
                                                    position = LatLng(
                                                        positions.latitude,
                                                        positions.longitude
                                                    ),

                                                    ), icon = markerIcon
                                            )

                                        }

                                        Polyline(
                                            points = polylinePoints,
                                            color = Color(0xFF33BD8C),
                                            width = 5f
                                        )
                                    }
                                }


                                Box(
                                    modifier = Modifier
                                        .align(Alignment.Center)
                                        .width(200.dp)
                                        .height(117.dp)
                                ) {

                                }

                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(
                                            start = 22.dp, top = 22.dp, end = 16.dp, bottom = 16.dp
                                        )
                                ) {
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
                                    .offset(y = (-24).dp)
                            ) {
                                Text(
                                    "${data?.data?.resName}",
                                    style = TextStyle(
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                    ),
                                    color = Color(0xFF000000)
                                )
                                Spacer(modifier = Modifier.height(4.dp))

                                val resCategoryNames =
                                    data?.data?.resCategory?.map { it.cuisineName }
                                        ?.joinToString("  |  ")
                                Text(
                                    text = if (resCategoryNames.toString() != "null") " $resCategoryNames" else "",
                                    style = TextStyle(
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                    ),
                                    color = Color(0xFF8F8F8F)
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Divider(
                                    color = Color(0xFFF6F6F6), thickness = 1.dp
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = R.drawable.location_black),
                                        contentDescription = null,
//                                        colorFilter = ColorFilter.tint((data?.data?.colorCode?:"").toColor()),
                                        modifier = Modifier.size(30.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        "${data?.data?.addressDetails?.address}",
                                        color = Color(0xFF051117),
                                        style = TextStyle(
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = R.drawable.timing_black),
//                                        colorFilter = ColorFilter.tint((data?.data?.colorCode?:"").toColor()),
                                        contentDescription = null,
                                        modifier = Modifier.size(30.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))


                                    Text(
                                        stringResource(R.string.open_till) + " " +
                                                CommonUtils.formatTimestampToHoursAndMinutes(data?.data?.documents?.closingTime!!.toLong()),
                                        color = Color(0xFF051117),
                                        style = TextStyle(
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = R.drawable.rating_black),
//                                        colorFilter=ColorFilter.tint((data?.data?.colorCode?:"").toColor()),
                                        contentDescription = null,
                                        modifier = Modifier.size(30.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        "4.0 ",
                                        color = Color(0xFF051117),
                                        style = TextStyle(
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                        )
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        "| 10k+ Ratings",
                                        color = Color(0xFF051117),
                                        style = TextStyle(
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        val scrollState = rememberScrollState()
        val scrollOffset = with(LocalDensity.current) { 190.dp.toPx() }
        if (scrollState.value > scrollOffset) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                (context as Activity).window.insetsController?.setSystemBarsAppearance(
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                )
            } else {
                @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            }
        }

        SwipeRefresh(
            indicatorAlignment = Alignment.TopCenter,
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
                    contentColor = data?.data?.colorCode.toColorSafe(Color.Green) //colorResource(id = R.color.green)
                )
            }) {

            val isLoading = data?.data == null
            if (isLoading) {
                Column {
                    repeat(5) {
                        AnimatedShimmerDetail()
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .zIndex(2f)
                        .padding(bottom = 10.dp, top = 25.dp)
                        .fillMaxWidth()
                        .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent)
                )
                {
                    if (!showSearch) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        )
                        {

                            Box(
                                modifier = Modifier
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null
                                    ) { backDispatcher?.onBackPressed() }
                                    .clip(CircleShape)
                                    .background(Color(0xFF333333).copy(alpha = 0.3f))
                                    .padding(8.dp))
                            {

                                Image(
                                    painter = painterResource(id = R.drawable.back),
                                    contentDescription = "Back Button",
                                    colorFilter = ColorFilter.tint(
                                        (data?.data?.colorCode ?: "").toColorOrDefault()
                                    ),
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            Text(
                                text = "",
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                modifier = Modifier.padding(start = 10.dp),
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                            )

                            Row {
                                Box(
                                    modifier = Modifier
                                        .clickable { backDispatcher?.onBackPressed() }
                                        .padding(10.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF333333).copy(alpha = 0.3f))
                                        .padding(8.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.share),
                                        contentDescription = "ExitApp",
                                        colorFilter = ColorFilter.tint(
                                            (data?.data?.colorCode ?: "").toColorOrDefault()
                                        ),
                                        modifier = Modifier.size(16.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Box(
                                    modifier = Modifier
                                        .clickable { backDispatcher?.onBackPressed() }
                                        .padding(top = 10.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF333333).copy(alpha = 0.3f))
                                        .padding(8.dp)) {

                                    Image(
                                        painter = painterResource(id = R.drawable.search_green),
                                        contentDescription = "Search",
                                        colorFilter = ColorFilter.tint(
                                            (data?.data?.colorCode ?: "").toColorOrDefault()
                                        ),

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
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TextField(
                                    modifier = Modifier.fillMaxWidth(),
                                    value = search,
                                    onValueChange = {
                                        search = it
                                        viewModel.getRestaurantsDetailsItemsApi(
                                            SharedPreference.get(context).accessToken,
                                            selectedId.toString(),
                                            if (vegVisible && nonVegVisible) CommonUtils.ITEMTYPE.BOTH.type else if (vegVisible && !nonVegVisible) CommonUtils.ITEMTYPE.VEG.type else CommonUtils.ITEMTYPE.NON_VEG.type,
                                            search,
                                            ""
                                        )
                                    },
                                    singleLine = true,
                                    textStyle = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color.Black
                                    ),
                                    colors = TextFieldDefaults.colors(
                                        unfocusedContainerColor = Color(0xFFF8F8F8),
                                        focusedContainerColor = Color(0xFFF8F8F8),
                                        unfocusedIndicatorColor = Color.Transparent,
                                        focusedIndicatorColor = Color.Transparent
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    placeholder = {
                                        Text(
                                            text = stringResource(R.string.search_dish),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                            color = Color(0xFFAEAEAE)
                                        )
                                    },
                                    leadingIcon = {
                                        Image(
                                            painter = painterResource(id = R.drawable.search),
                                            colorFilter = ColorFilter.tint(
                                                (data?.data?.colorCode ?: "").toColor()
                                            ),
                                            contentDescription = ""
                                        )
                                    },
                                    trailingIcon = {
                                        Image(
                                            painter = painterResource(id = R.drawable.cross),
                                            contentDescription = "cross",
                                            modifier = Modifier
                                                .size(16.dp)
                                                .clickable {
                                                    showSearch = false
                                                },
                                            colorFilter = ColorFilter.tint(color = Color(0xFF33BD8C))
                                        )
                                    })
                            }
                        }
                    }

                    /*  Divider(modifier = Modifier
                          .fillMaxWidth()
                          .height(1.dp), color = Color.White)*/

                }
                Column(
                    modifier = Modifier.fillMaxWidth()
                )
                {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                    )
                    {
                        Column(modifier = Modifier.verticalScroll(scrollState))
                        {

                            Box(
                                modifier = Modifier
                                    .zIndex(2f)
                                    .padding(bottom = 10.dp)
                                    .fillMaxWidth()
                                    .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent)
                            )
                            {
                                AsyncImage(
                                    model = if (data?.data?.addressDetails?.resLogo.isNullOrEmpty()) R.drawable.bg_rectangle_image else data?.data?.addressDetails?.resLogo,
                                    contentDescription = null,
                                    contentScale = ContentScale.FillBounds,
                                    modifier = Modifier
                                        .height(250.dp)
                                        .fillMaxWidth()
                                        .background(color = Color(0xFFD5D0D0))
                                )

                                if (SharedPreference.get(context).isLogin) {
                                    Image(
                                        painter = icon,
                                        contentDescription = "",

                                        colorFilter = if (!isSelected) ColorFilter.tint(
                                            (data?.data?.colorCode ?: "").toColorOrDefault()
                                        ) else null,

                                        modifier = Modifier
                                            .padding(
                                                top = 80.dp, end = 16.dp
                                            )
                                            .align(Alignment.TopEnd)
                                            .padding(18.dp)
                                            .background(
                                                shape = CircleShape, color = Color(0xFFF5F5F5)
                                            )
                                            .padding(5.dp)
                                            .clickable {
                                                isSelected = !isSelected
                                                data?.data?.isWishlist = isSelected
                                                CustomLoader.showLoader(context as Activity)
                                                viewModel.addRemoveWishListApi(
                                                    selectedId.toString(),
                                                    SharedPreference.get(context).accessToken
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
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            )

                            {

                                val name = data?.data?.resName ?: ""
                                isActive = data?.data?.active ?: true

                                if (data?.data?.documents?.workingDays != null) {
                                    isWorkingDays = CheckWorkingDaysWithCustomFormat(
                                        data?.data?.documents?.workingDays ?: emptyList()
                                    )
                                }

                                Log.d("TAG", "DetailsScreen: working days $isWorkingDays $isActive")
                                Text(
                                    text = name, color = Color(0xFF000000),
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                                )

                                Spacer(modifier = Modifier.weight(1f))
                                Icon(
                                    Icons.Default.Star,
                                    tint = (data?.data?.colorCode ?: "").toColor(),
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )

                                Text(
                                    text = "4.3",
                                    color = (data?.data?.colorCode ?: "").toColor(),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                )


                                Text(
                                    text = "|",
                                    color = Color(0xFFDAC6C6),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                )

                                Text(
                                    text = "10k+ Ratings",
                                    color = Color(0xFF333333),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                )
                            }

                            //next line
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
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.location_search_pin),
                                    contentDescription = null,
                                    colorFilter = ColorFilter.tint(
                                        (data?.data?.colorCode ?: "").toColor()
                                    ),
                                    modifier = Modifier.size(10.dp)
                                )

                                if (distance.toString() != "") {
                                    Text(
                                        text = buildString {
                                            append(String.format("%.2f", distance.toDouble()))
                                            append("  kms")
                                        },
                                        color = Color(0xFF333333),
                                        fontSize = 12.sp,
                                        textAlign = TextAlign.Start,
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                    )
                                }
                                Icon(
                                    Icons.Default.KeyboardArrowRight,
                                    tint = (data?.data?.colorCode ?: "").toColor(),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .width(12.dp)
                                        .height(16.dp)
                                )
                            }

                            Row(
                                modifier = Modifier
                                    .padding(horizontal = 18.dp)
                                    .border(
                                        width = 1.dp,
                                        color = (data?.data?.colorCode ?: "").toColor(),
                                        shape = CircleShape
                                    )
                                    .background(
                                        color = (data?.data?.colorCode ?: "").toColor()
                                            .copy(alpha = 0.1f), shape = CircleShape
                                    )
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(83.dp)
                                        .padding(3.dp)
                                        .background(
                                            color = if (selectedDeliveryOpion == 1) (data?.data?.colorCode
                                                ?: "").toColor() else (data?.data?.colorCode
                                                ?: "").toColor().copy(alpha = 0.005f),
                                            shape = CircleShape
                                        )

                                        .clickable {
                                            selectedDeliveryOpion = 1
                                        }, contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = stringResource(R.string.delivery),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(vertical = 6.dp),
                                        textAlign = TextAlign.Center,
                                        color = if (selectedDeliveryOpion == 1) Color.White else (data?.data?.colorCode
                                            ?: "").toColor()
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .width(83.dp)
                                        .padding(3.dp)
                                        .background(
                                            color = if (selectedDeliveryOpion == 0) (data?.data?.colorCode
                                                ?: "").toColor() else (data?.data?.colorCode
                                                ?: "").toColor().copy(alpha = 0.005f),
                                            shape = CircleShape
                                        )
                                        .clickable {
                                            selectedDeliveryOpion = 0

                                        }, contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = stringResource(R.string.takeaway),
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 6.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        fontSize = 13.sp,
                                        color = if (selectedDeliveryOpion == 0) Color.White else (data?.data?.colorCode
                                            ?: "").toColor()
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier
                                    .padding(start = 18.dp, end = 18.dp)
                                    .fillMaxWidth()
                                    .height(62.dp)
                                    .background(
                                        color = Color.White,
                                        shape = RoundedCornerShape(12.dp) // Rounded rectangle shape
                                    )
                                    .border(
                                        .5.dp,
                                        Color(0xFFECECEC),
                                        RoundedCornerShape(12.dp)
                                    ), // Optional border
//                        .padding(vertical = 16.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            )
                            {
                                // Pricing & Fees Section
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    val feee = data?.data?.deliveryAmount ?: ""
                                    Text(
                                        text = "KD ${feee} Delivery Fee",
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(R.string.pricing_fees),
                                        color = Color(0xFF9D9D9D), // Light grey color
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        textAlign = TextAlign.Center
                                    )
                                }

                                VerticalDivider(
                                    modifier = Modifier
                                        .width(1.dp)
                                        .background(Color(0xFFECECEC))
                                )
                                // Delivery Time Section
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    val time = data?.data?.deliveryEstimatedTime ?: ""
                                    Text(
                                        text = time,
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(R.string.delivery_time),
                                        color = Color(0xFF9D9D9D),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = (data?.data?.colorCode ?: "").toColor()
                                            .copy(alpha = 0.1f)
                                    )
//                                    .background(color = Color(0xFFE6FFF5))
                                    .height(50.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            )
                            {
                                Image(
                                    painterResource(id = R.drawable.delivery_cl_ic),
                                    colorFilter = ColorFilter.tint(
                                        (data?.data?.colorCode ?: "").toColor()
                                    ),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .padding(start = 22.dp, end = 5.dp)
                                        .height(30.dp)
                                        .width(30.dp)
                                        .padding(5.dp)
                                )

                                Text(
                                    text = stringResource(
                                        id = R.string.get_free_delivery_order_above_kd,
                                        data?.data?.freeDeliveryAmount ?: 0
                                    ),
                                    color = Color(0xFF333333), // Light grey color
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    textAlign = TextAlign.Center
                                )
                            }

                            //add banner
                            Spacer(Modifier.height(12.dp))
                            val pagerState = rememberPagerState(initialPage = 0, pageCount = {
                                offerData?.data?.size ?: 0
                            })
                            val contentPadding = 16.dp  // Adjust content padding
                            val itemSpacing = 8.dp  // Adjust spacing

                            val scope = rememberCoroutineScope()

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 0.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                androidx.compose.foundation.pager.HorizontalPager(
                                    state = pagerState,
                                    flingBehavior = PagerDefaults.flingBehavior(
                                        state = pagerState,
                                        pagerSnapDistance = PagerSnapDistance.atMost(0)
                                    ),
                                    contentPadding = PaddingValues(horizontal = contentPadding),
                                    pageSpacing = itemSpacing,

                                    )
                                { page ->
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
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(0.dp),
                                    ) {
                                        AsyncImage(
                                            model = null,
                                            contentDescription = "Image",
                                            contentScale = ContentScale.FillBounds,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(83.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(
                                                    color = (data?.data?.colorCode ?: "").toColor()
                                                        .copy(alpha = 0.1f)
                                                )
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
                                            verticalAlignment = Alignment.CenterVertically, // Center the content vertically
                                            modifier = Modifier
                                                .fillMaxWidth() // Make the Row take up the full width of its parent
                                                .padding(horizontal = 15.dp) // Adjust horizontal padding as needed
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f) // Use weight to take up available space on the left side
                                                    .align(Alignment.Top)
                                            ) {
                                                Spacer(modifier = Modifier.height(12.dp))
                                                Text(
                                                    text = valueDisplay,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                                    fontSize = 16.sp,
                                                    color = Color(0xFF333333)
                                                )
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
                                                    color = Color(0xFF9D9D9D)
                                                )
                                            }

                                            Image(
                                                painter = painterResource(id = R.drawable.offer_batch),
                                                colorFilter = ColorFilter.tint(data?.data?.colorCode.toColorSafe()),
                                                contentDescription = "Image on the right",
                                                modifier = Modifier
                                                    .size(55.dp)
                                                    .padding(top = 16.dp)
                                            )
                                        }
                                    }
                                }

                                // Custom Dots Indicator
                                DotsIndicator(
                                    totalDots = offerData?.data?.size
                                        ?: 0, // Change this to match your number of pages
                                    selectedIndex = pagerState.currentPage,
                                    (data?.data?.colorCode ?: "")
                                )
                            }

                            var showPopup by remember { mutableStateOf(false) }

                            val menuData by viewModel.getRestuarntDetailsMenusApi.observeAsState()

                            /*if ((menuData?.data?.size ?: 0) > 0) {
                        showPopup = true
                    }*/
                            //Recommended section
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    text = stringResource(R.string.recommended),
                                    color = Color(0xFF333333),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    textAlign = TextAlign.Center
                                )

                                Spacer(modifier = Modifier.weight(1f))

                                val icon = if (vegVisible) {
                                    painterResource(id = R.drawable.veg_active) // please change icon
                                } else {
                                    painterResource(id = R.drawable.veg_inactive)
                                }

                                val iconNonVeg = if (nonVegVisible) {
                                    painterResource(id = R.drawable.nonveg_active) // please change icon
                                } else {
                                    painterResource(id = R.drawable.nonveg_inactive)
                                }

                                Image(
                                    painter = icon,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(width = 58.dp, height = 28.dp)
                                        .clickable {
                                            // Toggle vegVisible state
                                            vegVisible = !vegVisible

                                            // Call the API based on the vegVisible state
                                            if (vegVisible && !nonVegVisible) {
                                                CustomLoader.showLoader(context as Activity)

                                                viewModel.getRestaurantsDetailsItemsApi(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    CommonUtils.ITEMTYPE.VEG.type,
                                                    "",
                                                    selectedMenuId.toString()
                                                )
                                            } else if (!nonVegVisible && !vegVisible) {
                                                nonVegVisible = true
                                                viewModel.getRestaurantsDetailsItemsApi(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    CommonUtils.ITEMTYPE.NON_VEG.type,
                                                    "",
                                                    selectedMenuId.toString()
                                                )
                                            } else if (!vegVisible && nonVegVisible) {
                                                viewModel.getRestaurantsDetailsItemsApi(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    CommonUtils.ITEMTYPE.NON_VEG.type,
                                                    "",
                                                    selectedMenuId.toString()
                                                )
                                            } else {
                                                CustomLoader.showLoader(context as Activity)

                                                viewModel.getRestaurantsDetailsItemsApi(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    CommonUtils.ITEMTYPE.BOTH.type,
                                                    "",
                                                    ""
                                                )
                                            }
                                        })

                                Spacer(modifier = Modifier.width(12.dp))
                                Image(
                                    painter = iconNonVeg,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(width = 58.dp, height = 28.dp)
                                        .clickable {
                                            nonVegVisible = !nonVegVisible
                                            if (nonVegVisible && !vegVisible) {
                                                CustomLoader.showLoader(context as Activity)

                                                viewModel.getRestaurantsDetailsItemsApi(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    CommonUtils.ITEMTYPE.NON_VEG.type,
                                                    "",
                                                    selectedMenuId.toString()
                                                )
                                            } else if (!nonVegVisible && vegVisible) {
                                                CustomLoader.showLoader(context as Activity)

                                                viewModel.getRestaurantsDetailsItemsApi(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    CommonUtils.ITEMTYPE.VEG.type,
                                                    "",
                                                    selectedMenuId.toString()
                                                )
                                            } else if (!nonVegVisible && !vegVisible) {
                                                vegVisible = true
                                                viewModel.getRestaurantsDetailsItemsApi(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    CommonUtils.ITEMTYPE.VEG.type,
                                                    "",
                                                    selectedMenuId.toString()
                                                )
                                            } else {
                                                CustomLoader.showLoader(context as Activity)
                                                viewModel.getRestaurantsDetailsItemsApi(
                                                    SharedPreference.get(context).accessToken,
                                                    selectedId.toString(),
                                                    CommonUtils.ITEMTYPE.BOTH.type,
                                                    "",
                                                    ""
                                                )
                                                // selectedMenuId.toString()

                                            }
                                        })
                                Spacer(Modifier.width(12.dp))

                                Image(
                                    painter = painterResource(id = R.drawable.filter_cl_ic),
                                    contentDescription = null,
                                    colorFilter = ColorFilter.tint(data?.data?.colorCode.toColorSafe()),
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clickable {
                                            showPopup = true
                                            viewModel.getRestaurantsDetailsMenusApi(selectedId.toString())
                                        })

                                if (showPopup) {
                                    FilterPopup(
                                        context,
                                        selectedId,
                                        viewModel,
                                        menuData,
                                        onDismiss = {
                                            showPopup = false
                                        })
                                }
                            }

                            LazyRow(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            )
                            {
                                items(recommendedList?.data?.size ?: 0) { it ->
                                    val recommendListData = recommendedList?.data?.get(it)
                                    var qty by remember { mutableStateOf(recommendListData?.quantity) }
                                    qty = recommendListData?.quantity
                                    Column(
                                        modifier = Modifier
                                            .padding(
                                                start = if (it == 0) 18.dp else 0.dp, end = 12.dp
                                            )
                                            .width(181.dp)
                                            .background(
                                                color = Color.White, shape = RoundedCornerShape(
                                                    topStart = 10.dp, topEnd = 10.dp
                                                )
                                            ).padding(bottom = 5.dp)
                                    )
                                    {
                                        Box(modifier = Modifier.fillMaxWidth())
                                        {

                                            AsyncImage(
                                                model = if (recommendListData?.image.isNullOrEmpty()) R.drawable.bg_rectangle else recommendListData?.image,
                                                contentDescription = null,
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .height(150.dp)
                                                    .clip(
                                                        RoundedCornerShape(
                                                            topStart = 10.dp, topEnd = 10.dp
                                                        )
                                                    )
                                                    .clickable {
                                                        if (SharedPreference.get(context).isLogin) {
                                                            if (isActive == true && isWorkingDays) {
                                                                mRecommenededSelected = "1"
                                                                mCartType = "1"
                                                                viewModel.recommendData.value =
                                                                    recommendListData
                                                                CustomLoader.showLoader(context as Activity)
                                                                viewModel.getRestaurantsCustomizationsItemsApi(
                                                                    recommendListData?._id ?: ""
                                                                )
                                                                checkedItemIds.clear()
                                                                showBottomSheet = true
                                                            } else {
                                                                showAvailablity(context, viewModel)
                                                            }
                                                        } else {
                                                            NumberLoginActivity.moveToRes = true
                                                            val intent = Intent(
                                                                context,
                                                                NumberLoginActivity::class.java
                                                            )
                                                            context.startActivity(intent)
                                                        }
                                                    })

                                            if ((qty ?: 0) > 0) {
                                                Box(
                                                    modifier = Modifier
                                                        .offset(y = 12.dp)
                                                        .align(Alignment.BottomEnd)
                                                        .padding(end = 9.dp, bottom = 12.dp)
                                                ) {
                                                    Row(
                                                        verticalAlignment = Alignment.CenterVertically,
                                                        modifier = Modifier.padding(bottom = 5.dp)
                                                            .background(
                                                                color = Color.White,
                                                                shape = RoundedCornerShape(8.dp)
                                                            )
                                                            .border(
                                                                width = 1.dp,
                                                                color = Color(0xFFF5F5F5),
                                                                shape = RoundedCornerShape(
                                                                    8.dp
                                                                )
                                                            )
                                                            .height(28.dp).padding(vertical = 5.dp)
                                                    ) {
                                                        Spacer(Modifier.width(7.dp))
                                                        Image(
                                                            painter = painterResource(
                                                                id = R.drawable.remove_qty_cl
                                                            ),
                                                            colorFilter = ColorFilter.tint(data?.data?.colorCode.toColorSafe()),
                                                            contentDescription = "subtract",
                                                            modifier = Modifier
                                                                .size(16.dp)
                                                                .clickable {
                                                                    getItemByCart?.data?.clear()
                                                                    viewModel.recommendData.value =
                                                                        recommendListData
                                                                    viewModel.httpGetItemByCart(
                                                                        SharedPreference.get(context).accessToken,
                                                                        recommendListData?._id.toString(),
                                                                        selectedId.toString()
                                                                    )
                                                                    showCustomSheet = true
                                                                    qty =
                                                                        recommendListData?.quantity
                                                                })
                                                        Spacer(Modifier.width(7.dp))



                                                        Text(
                                                            text = qty.toString(),
                                                            fontSize = 14.sp,
                                                            fontFamily = FontFamily(
                                                                Font(R.font.montserrat_semibold)
                                                            ),
                                                            color = Color(0xFF333333),
                                                            modifier = Modifier
                                                        )
                                                        Spacer(Modifier.width(7.dp))


                                                        Image(
                                                            painter = painterResource(id = R.drawable.add_qty_cl),
                                                            contentDescription = "add",
                                                            colorFilter = ColorFilter.tint(data?.data?.colorCode.toColorSafe()),
                                                            modifier = Modifier
                                                                .size(16.dp)
                                                                .clickable {
                                                                    checkedItemIds.clear()
                                                                    viewModel.recommendData.value =
                                                                        recommendListData
                                                                    if (SharedPreference.get(context).isLogin) {
                                                                        if (isActive == true && isWorkingDays) {
                                                                            mRecommenededSelected =
                                                                                "1"
                                                                            mCartType = "1"
                                                                            viewModel.recommendData.value =
                                                                                recommendListData
                                                                            CustomLoader.showLoader(
                                                                                context as Activity
                                                                            )
                                                                            viewModel.getRestaurantsCustomizationsItemsApi(
                                                                                recommendListData?._id.toString()
                                                                            )
                                                                            checkedItemIds.clear()
                                                                            showBottomSheet = true
                                                                        } else {
                                                                            showAvailablity(
                                                                                context, viewModel
                                                                            )
                                                                        }
                                                                    } else {
                                                                        NumberLoginActivity.moveToRes =
                                                                            true
                                                                        val intent = Intent(
                                                                            context,
                                                                            NumberLoginActivity::class.java
                                                                        )
                                                                        context.startActivity(intent)
                                                                    }

                                                                    if (isActive == true && isWorkingDays) {
                                                                        checkedItemIds.clear()
                                                                        showBottomSheet = true
                                                                    }
                                                                }
                                                        )
                                                        Spacer(Modifier.width(7.dp))

                                                    }
                                                }
                                            } else {

                                                Image(
                                                    painter = painterResource(id = R.drawable.add_cart),
                                                    contentDescription = null,
                                                    modifier = Modifier
                                                        .align(Alignment.BottomEnd)
                                                        .height(32.dp)
                                                        .width(32.dp)
                                                        .padding(end = 9.dp, bottom = 9.dp)
                                                        .clickable {
                                                            if (SharedPreference.get(context).isLogin) {
                                                                if (isActive == true && isWorkingDays) {
                                                                    mRecommenededSelected = "1"
                                                                    mCartType = "1"
                                                                    viewModel.recommendData.value =
                                                                        recommendListData
                                                                    CustomLoader.showLoader(context as Activity)
                                                                    viewModel.getRestaurantsCustomizationsItemsApi(
                                                                        recommendListData?._id
                                                                            ?: ""
                                                                    )
                                                                    checkedItemIds.clear()
                                                                    showBottomSheet = true
                                                                } else {
                                                                    showAvailablity(
                                                                        context, viewModel
                                                                    )
                                                                }
                                                            } else {
                                                                NumberLoginActivity.moveToRes = true
                                                                val intent = Intent(
                                                                    context,
                                                                    NumberLoginActivity::class.java
                                                                )
                                                                context.startActivity(intent)
                                                            }
                                                        })
                                            }
                                        }

                                        Column(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .background(color = Color.White).padding(horizontal = 2.5.dp)
                                        ) {
                                            Spacer(modifier = Modifier.height(10.dp))
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Image(
                                                    painter = painterResource(
                                                        id = when (recommendListData?.itemType.toString()) {
                                                            "1" -> R.drawable.veg
                                                            "2" -> R.drawable.non_veg
                                                            else -> R.drawable.radio_btn_active
                                                        }
                                                    ),
                                                    contentDescription = null,
                                                    modifier = Modifier
                                                        .padding(
                                                            end = 5.dp, start = 8.dp
                                                        )
                                                        .height(14.dp)
                                                        .width(14.dp)
                                                )
                                                Text(
                                                    text = recommendListData?.name ?: "",
                                                    style = TextStyle(
                                                        color = Color(0xFF333333),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                                    )
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .padding(start = 8.dp)
                                                        .background(
                                                            color = Color(0xFFEEEEEE),
                                                            shape = RoundedCornerShape(25.dp)
                                                        )
                                                ) {
                                                    Text(
                                                        text = stringResource(R.string._1_most_liked),
                                                        style = TextStyle(
                                                            color = Color(0xFF333333),
                                                            fontSize = 10.sp
                                                        ),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                        modifier = Modifier.padding(
                                                            horizontal = 7.dp, vertical = 5.dp
                                                        )
                                                    )
                                                }

                                                Row(
                                                    modifier = Modifier.background(
                                                        color = Color(0xFFEEEEEE),
                                                        shape = RoundedCornerShape(25.dp)
                                                    ).padding(end = 2.5.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                ) {
                                                    Image(
                                                        painter = painterResource(id = R.drawable.like),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .padding(start = 8.dp)
                                                            .height(11.dp)
                                                            .width(11.dp)
                                                    )

                                                    Text(
                                                        text = "100% (67)",
                                                        style = TextStyle(
                                                            color = Color(0xFF333333),
                                                            fontSize = 10.sp
                                                        ),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                        modifier = Modifier.padding(
                                                            top = 5.dp,
                                                            bottom = 5.dp,
                                                            end = 8.dp,
                                                            start = 2.dp
                                                        )
                                                    )
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = "KD ${recommendListData?.price.toString()}",
                                                style = TextStyle(
                                                    color = Color(0xFF333333),
                                                    fontSize = 10.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                                ),
                                                modifier = Modifier.padding(start = 10.dp)
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))

                                            Row(
                                                modifier = Modifier.padding(horizontal = 2.5.dp)
                                                    .fillMaxWidth()
                                                    .padding(start = 10.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    text = recommendListData?.description ?: "",
                                                    style = TextStyle(
                                                        color = Color(0xFF8F8F8F),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                                    ),
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                    modifier = Modifier.weight(1f)
                                                )

                                                Spacer(modifier = Modifier.width(4.dp))

                                                Text(
                                                    modifier = Modifier.clickable {
                                                        //details screen
                                                        viewModel.recommendData?.value =
                                                            recommendListData
                                                        showBottomSheetMoreDetails = true
                                                    }, text = stringResource(R.string.more), style = TextStyle(
                                                        color = Color.Black,
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                                    )
                                                )

                                            }

                                        }
                                    }
                                }
                            }


                            Spacer(modifier = Modifier.height(20.dp))
                            Divider(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp),
                                color = Color(0xFFDAC6C6).copy(alpha = 0.5f)
                            )

                            Spacer(Modifier.height(20.dp))

                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 10.dp, bottom = 70.dp)
                                    .heightIn(max = 2000.dp)
                            ) {
                                itemData?.data?.size?.let { size ->
                                    items(size) { index ->
                                        val category = itemData?.data?.get(index)?.resCategory
                                        val menuItems = itemData?.data?.get(index)?.menu

                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 8.dp)
                                        ) {
                                            Text(
                                                text = category.orEmpty(),
                                                color = Color(0xFF000000),
                                                fontSize = 16.sp,
                                                textAlign = TextAlign.Start,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                modifier = Modifier.padding(start = 16.dp)
                                            )


                                            menuItems?.let { items ->
                                                if (addedToCartState.isEmpty()) {
                                                    items.forEach { data ->
                                                    }
                                                }
                                                items.forEachIndexed { itemIndex, itemElement ->
                                                    var qty by remember { mutableStateOf(itemElement.quantity) }
                                                    qty = itemElement.quantity
                                                    Box(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .wrapContentHeight()
                                                            .padding(top = 10.dp)
                                                            .clickable {
                                                                //   showToastC(context, "Clicked 1")
                                                                if (SharedPreference.get(context).isLogin) {
                                                                    if (isActive == true && isWorkingDays) {
                                                                        mCartType = "1"
                                                                        viewModel.menuData.value =
                                                                            itemElement
                                                                        CustomLoader.showLoader(
                                                                            context as Activity
                                                                        )
                                                                        viewModel.getRestaurantsCustomizationsItemsApi(
                                                                            itemElement._id.toString()
                                                                        )
                                                                        checkedItemIds.clear()
                                                                        showBottomSheet = true
                                                                    } else {
                                                                        showAvailablity(
                                                                            context,
                                                                            viewModel
                                                                        )
                                                                    }

                                                                } else {
                                                                    NumberLoginActivity.moveToRes =
                                                                        true
                                                                    val intent = Intent(
                                                                        context,
                                                                        NumberLoginActivity::class.java
                                                                    )

                                                                    context.startActivity(intent)
                                                                }
                                                            }) {
                                                        Column {
                                                            Row(
                                                                modifier = Modifier
                                                                    .fillMaxWidth()
                                                                    .padding(
                                                                        start = 12.dp, top = 10.dp
                                                                    )
                                                            ) {
                                                                Image(
                                                                    painter = painterResource(
                                                                        id = when (itemElement.itemType.toString()) {
                                                                            "1" -> R.drawable.veg
                                                                            "2" -> R.drawable.non_veg
                                                                            else -> R.drawable.radio_btn_active
                                                                        }
                                                                    ),
                                                                    contentDescription = null,
                                                                    modifier = Modifier
                                                                        .padding(end = 6.dp)
                                                                        .height(16.dp)
                                                                        .width(16.dp)
                                                                )

                                                                Text(
                                                                    text = "${itemElement.name}",
                                                                    style = TextStyle(
                                                                        color = Color(0xFF333333),
                                                                        fontSize = 12.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_semibold)
                                                                        )
                                                                    )
                                                                )
                                                            }

                                                            Spacer(modifier = Modifier.height(8.dp))
                                                            Row(
                                                                verticalAlignment = Alignment.CenterVertically,
                                                                horizontalArrangement = Arrangement.spacedBy(
                                                                    8.dp
                                                                )
                                                            ) {
                                                                Row(
                                                                    modifier = Modifier
                                                                        .padding(
                                                                            start = 8.dp
                                                                        )
                                                                        .background(
                                                                            color = Color(0xFFEEEEEE),
                                                                            shape = RoundedCornerShape(
                                                                                25.dp
                                                                            )
                                                                        )
                                                                ) {
                                                                    Text(
                                                                        text = stringResource(R.string._1_most_liked),
                                                                        style = TextStyle(
                                                                            color = Color(0xFF333333),
                                                                            fontSize = 10.sp
                                                                        ),
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_medium)
                                                                        ),
                                                                        modifier = Modifier.padding(
                                                                            horizontal = 7.dp,
                                                                            vertical = 5.dp
                                                                        )
                                                                    )
                                                                }

                                                                Row(
                                                                    modifier = Modifier.background(
                                                                        color = Color(0xFFEEEEEE),
                                                                        shape = RoundedCornerShape(
                                                                            25.dp
                                                                        )
                                                                    ),
                                                                    verticalAlignment = Alignment.CenterVertically,
                                                                    horizontalArrangement = Arrangement.spacedBy(
                                                                        6.dp
                                                                    )
                                                                ) {
                                                                    Image(
                                                                        painter = painterResource(id = R.drawable.like),
                                                                        contentDescription = null,
                                                                        modifier = Modifier
                                                                            .padding(
                                                                                start = 8.dp
                                                                            )
                                                                            .height(11.dp)
                                                                            .width(11.dp)
                                                                    )

                                                                    Text(
                                                                        text = "100% (67)",
                                                                        style = TextStyle(
                                                                            color = Color(0xFF333333),
                                                                            fontSize = 10.sp
                                                                        ),
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_medium)
                                                                        ),
                                                                        modifier = Modifier.padding(
                                                                            top = 5.dp,
                                                                            bottom = 5.dp,
                                                                            end = 8.dp,
                                                                            start = 2.dp
                                                                        )
                                                                    )
                                                                }
                                                            }

                                                            Spacer(modifier = Modifier.height(6.dp))
                                                            Text(
                                                                text = "KD ${itemElement.price}",
                                                                style = TextStyle(
                                                                    color = Color(0xFF333333),
                                                                    fontSize = 10.sp,
                                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                                                ),
                                                                modifier = Modifier.padding(start = 10.dp)
                                                            )
                                                            Spacer(modifier = Modifier.height(6.dp))

                                                            val nutrition = itemElement.nutrition

                                                            Row(
                                                                verticalAlignment = Alignment.CenterVertically,
                                                                horizontalArrangement = Arrangement.spacedBy(
                                                                    4.dp
                                                                ),
                                                                modifier = Modifier.padding(
                                                                    horizontal = 6.dp
                                                                )
                                                            ) {

                                                                Text(
                                                                    text = stringResource(R.string.protein),
                                                                    style = TextStyle(
                                                                        color = Color(0xFF8F8F8F),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        )
                                                                    )
                                                                )

                                                                val proteinInGrams =
                                                                    nutrition?.protein?.toDouble()
                                                                        ?: 0.0
                                                                val formattedProteinText =
                                                                    if (proteinInGrams >= 1000) {
                                                                        val proteinInKg =
                                                                            proteinInGrams / 1000
                                                                        "%.3f kg".format(proteinInKg)
                                                                    } else {
                                                                        "%.0f g".format(
                                                                            proteinInGrams
                                                                        )
                                                                    }

                                                                val carbsInGrams =
                                                                    nutrition?.carbs?.toDouble()
                                                                        ?: 0.0
                                                                val formattedCarbsText =
                                                                    if (carbsInGrams >= 1000) {
                                                                        val carbsInKg =
                                                                            carbsInGrams / 1000
                                                                        "%.3f kg".format(carbsInKg)
                                                                    } else {
                                                                        "%.0f g".format(carbsInGrams)
                                                                    }

                                                                val fatInGrams =
                                                                    nutrition?.fat?.toDouble()
                                                                        ?: 0.0
                                                                val formattedfatText =
                                                                    if (fatInGrams >= 1000) {
                                                                        val fatInKg =
                                                                            proteinInGrams / 1000
                                                                        "%.3f kg".format(fatInKg)
                                                                    } else {
                                                                        "%.0f g".format(fatInGrams)
                                                                    }

                                                                Text(
                                                                    text = "${formattedProteinText}",
                                                                    style = TextStyle(
                                                                        color = Color(0xFF333333),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        )
                                                                    )
                                                                )

                                                                Text(
                                                                    text = "|", style = TextStyle(
                                                                        color = Color(0xFF8F8F8F),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        )
                                                                    )
                                                                )

                                                                Text(
                                                                    text = stringResource(R.string.carbs),
                                                                    style = TextStyle(
                                                                        color = Color(0xFF8F8F8F),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        )
                                                                    )
                                                                )
                                                                Text(
                                                                    text = "${formattedCarbsText}",
                                                                    style = TextStyle(
                                                                        color = Color(0xFF333333),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        )
                                                                    )
                                                                )

                                                                // Divider
                                                                Text(
                                                                    text = "|", style = TextStyle(
                                                                        color = Color(0xFF8F8F8F),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        )
                                                                    )
                                                                )

                                                                // Fat
                                                                Text(
                                                                    text = stringResource(R.string.fat),
                                                                    style = TextStyle(
                                                                        color = Color(0xFF8F8F8F),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        )
                                                                    )
                                                                )
                                                                Text(
                                                                    text = "${formattedfatText}",
                                                                    style = TextStyle(
                                                                        color = Color(0xFF333333),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        )
                                                                    )
                                                                )
                                                            }


                                                            Spacer(modifier = Modifier.height(8.dp))
                                                            Row(
                                                                verticalAlignment = Alignment.CenterVertically,
                                                                modifier = Modifier.padding(
                                                                    start = 8.dp, bottom = 12.dp
                                                                )
                                                            ) {
                                                                Text(
                                                                    modifier = Modifier.clickable {
                                                                        viewModel.menuData.value =
                                                                            itemElement
                                                                        showBottomSheetMoreDetails1 =
                                                                            true
                                                                    },
                                                                    text = stringResource(R.string.more),
                                                                    style = TextStyle(
                                                                        color = Color(0xFF333333),
                                                                        fontSize = 10.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_bold)
                                                                        )
                                                                    )
                                                                )

                                                                Icon(
                                                                    Icons.Default.KeyboardArrowRight,
                                                                    contentDescription = null,
                                                                    modifier = Modifier
                                                                        .height(18.dp)
                                                                        .width(18.dp)
                                                                        .padding(top = 2.dp),
                                                                )
                                                            }
                                                        }

                                                        Box(
                                                            modifier = Modifier
                                                                .align(Alignment.CenterEnd)
                                                                .padding(end = 12.dp)
                                                        ) {

                                                            Column(horizontalAlignment = Alignment.CenterHorizontally)
                                                            {
                                                                Box {
                                                                    AsyncImage(
                                                                        model = if (itemElement.image.isNullOrEmpty()) R.drawable.image_restaurant else itemElement.image,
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
                                                                            )
                                                                    )

                                                                    /***************bottomsheet for choose type *********************/

                                                                    /***************bottomsheet for choose type *********************/

                                                                    if ((qty ?: 0) > 0) {
                                                                        Box(
                                                                            modifier = Modifier
                                                                                .offset(
                                                                                    y = 12.dp
                                                                                )
                                                                                .align(Alignment.BottomCenter)
                                                                        ) {

                                                                            Row(
                                                                                verticalAlignment = Alignment.CenterVertically,
                                                                                modifier = Modifier.padding(bottom = 5.dp)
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
                                                                                    .height(28.dp).padding(vertical = 5.dp)
                                                                            ) {
                                                                                Spacer(
                                                                                    Modifier.width(
                                                                                        7.dp
                                                                                    )
                                                                                )

                                                                                Image(
                                                                                    painter = painterResource(
                                                                                        id = R.drawable.remove_qty_cl
                                                                                    ),
                                                                                    colorFilter = ColorFilter.tint(
                                                                                        data?.data?.colorCode.toColorSafe()
                                                                                    ),

                                                                                    contentDescription = "subtract",
                                                                                    modifier = Modifier
                                                                                        .size(16.dp)
                                                                                        .clickable {
                                                                                            getItemByCart?.data?.clear()
                                                                                            viewModel.menuData.value =
                                                                                                itemElement
                                                                                            viewModel.httpGetItemByCart(
                                                                                                SharedPreference.get(
                                                                                                    context
                                                                                                ).accessToken,
                                                                                                itemElement._id.toString(),
                                                                                                selectedId.toString()
                                                                                            )
                                                                                            showCustomSheet =
                                                                                                true
                                                                                            qty =
                                                                                                itemElement.quantity
                                                                                        }
                                                                                )
                                                                                Spacer(
                                                                                    Modifier.width(
                                                                                        7.dp
                                                                                    )
                                                                                )


                                                                                Text(
                                                                                    text = qty.toString(),
                                                                                    fontSize = 14.sp,
                                                                                    fontFamily = FontFamily(
                                                                                        Font(R.font.montserrat_semibold)
                                                                                    ),
                                                                                    color = Color(
                                                                                        0xFF333333
                                                                                    ),
                                                                                    modifier = Modifier
                                                                                )
                                                                                Spacer(
                                                                                    Modifier.width(
                                                                                        7.dp
                                                                                    )
                                                                                )


                                                                                Image(
                                                                                    painter = painterResource(
                                                                                        id = R.drawable.add_qty_cl
                                                                                    ),
                                                                                    colorFilter = ColorFilter.tint(
                                                                                        data?.data?.colorCode.toColorSafe()
                                                                                    ),
                                                                                    contentDescription = "add",
                                                                                    modifier = Modifier
                                                                                        .size(16.dp)
                                                                                        .clickable {
                                                                                            checkedItemIds.clear()
                                                                                            viewModel.menuData.value =
                                                                                                itemElement
                                                                                            if (SharedPreference.get(
                                                                                                    context
                                                                                                ).isLogin
                                                                                            ) {
                                                                                                if (isActive == true && isWorkingDays) {
                                                                                                    mCartType =
                                                                                                        "1"
                                                                                                    viewModel.menuData.value =
                                                                                                        itemElement
                                                                                                    CustomLoader.showLoader(
                                                                                                        context as Activity
                                                                                                    )
                                                                                                    viewModel.getRestaurantsCustomizationsItemsApi(
                                                                                                        itemElement._id.toString()
                                                                                                    )
                                                                                                    checkedItemIds.clear()
                                                                                                    showBottomSheet =
                                                                                                        true
                                                                                                } else {
                                                                                                    showAvailablity(
                                                                                                        context,
                                                                                                        viewModel
                                                                                                    )
                                                                                                }
                                                                                            } else {
                                                                                                NumberLoginActivity.moveToRes =
                                                                                                    true
                                                                                                val intent =
                                                                                                    Intent(
                                                                                                        context,
                                                                                                        NumberLoginActivity::class.java
                                                                                                    )
                                                                                                context.startActivity(
                                                                                                    intent
                                                                                                )
                                                                                            }

                                                                                            if (isActive == true && isWorkingDays) {
                                                                                                checkedItemIds.clear()
                                                                                                showBottomSheet =
                                                                                                    true
                                                                                            }
//
                                                                                        }
                                                                                )
                                                                                Spacer(
                                                                                    Modifier.width(
                                                                                        7.dp
                                                                                    )
                                                                                )

                                                                            }
                                                                        }
                                                                    } else {
                                                                        Image(
                                                                            painter = painterResource(
                                                                                id = R.drawable.add_cart
                                                                            ),
                                                                            contentDescription = null,
                                                                            modifier = Modifier
                                                                                .align(
                                                                                    Alignment.BottomCenter
                                                                                )
                                                                                .height(28.dp)
                                                                                .width(28.dp)
                                                                                .offset(y = 12.dp)
                                                                                .clickable {
                                                                                    if (SharedPreference.get(
                                                                                            context
                                                                                        ).isLogin
                                                                                    ) {

                                                                                        if (itemElement.active == true) {
                                                                                            mCartType =
                                                                                                "1"
                                                                                            viewModel.menuData.value =
                                                                                                itemElement
                                                                                            CustomLoader.showLoader(
                                                                                                context as Activity
                                                                                            )
                                                                                            viewModel.getRestaurantsCustomizationsItemsApi(
                                                                                                itemElement._id.toString()
                                                                                            )
                                                                                            checkedItemIds.clear()
                                                                                            showBottomSheet =
                                                                                                true
                                                                                        } else {
                                                                                            showAvailablity(
                                                                                                context,
                                                                                                viewModel
                                                                                            )
                                                                                        }
                                                                                    } else {
                                                                                        NumberLoginActivity.moveToRes =
                                                                                            true
                                                                                        val intent =
                                                                                            Intent(
                                                                                                context,
                                                                                                NumberLoginActivity::class.java
                                                                                            )
                                                                                        context.startActivity(
                                                                                            intent
                                                                                        )
                                                                                    }
                                                                                })
                                                                    }

                                                                }
                                                                if ((itemElement?.customizeItems?.size
                                                                        ?: 0) > 0
                                                                ) {
                                                                    Spacer(
                                                                        modifier = Modifier.height(
                                                                            20.dp
                                                                        )
                                                                    )
                                                                    Text(
                                                                        text = stringResource(R.string.customisable),
                                                                        style = TextStyle(
                                                                            color = Color(0xFF8F8F8F),
                                                                            fontSize = 10.sp,
                                                                            fontFamily = FontFamily(
                                                                                Font(R.font.montserrat_semibold)
                                                                            )
                                                                        )
                                                                    )
                                                                }
                                                            }
                                                        }
                                                    }

                                                    val last = menuItems?.size
                                                    if (menuItems?.size!! == 1 || last?.minus(1) == itemIndex) {
                                                    } else {
                                                        Divider(
                                                            color = Color(0xFFE8E8E8),
                                                            thickness = 1.dp,
                                                            modifier = Modifier
                                                                .padding(
                                                                    start = 16.dp, end = 16.dp
                                                                )
                                                                .fillMaxWidth()
                                                        )
                                                    }
                                                }
                                            }
                                        }

                                        if (itemData?.data?.size!! > 0) {
                                            Divider(
                                                color = Color(0xFFE8E8E8), // Set a shadow color
                                                thickness = 1.dp,
                                                modifier = Modifier.fillMaxWidth()
                                            )
                                            Spacer(modifier = Modifier.height(16.dp))
                                        }
                                    }
                                }
                            }

                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)
                        ) {

                            if ((cartData?.data?.totalItems ?: 0) > 0) {
                                Divider(
                                    color = Color(0xFFF6F6F6),
                                    thickness = 3.dp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .shadow(
                                            elevation = 6.dp, shape = RectangleShape, clip = false
                                        )
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color(0xFFFFFFFF))
                                        .padding(
                                            start = 4.dp,
                                            top = 16.dp,
                                            bottom = max(
                                                WindowInsets.navigationBars
                                                    .asPaddingValues()
                                                    .calculateBottomPadding(),
                                                16.dp
                                            ),
                                            end = 4.dp
                                        )
                                        .align(Alignment.CenterHorizontally)
                                )
                                {
                                    Button(
                                        onClick = {
                                            itemData?.data = null
                                            (context as OrderFoodActivity).selectedId =
                                                selectedId.toString()
                                            navController.navigate("cart_screen")
                                        },
                                        colors = ButtonDefaults.buttonColors(data?.data?.colorCode.toColorSafe()/*colorResource(id = R.color.green)*/),
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(56.dp)
                                            .padding(horizontal = 16.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = "\"${cartData?.data?.totalItems} ${
                                                    stringResource(
                                                        id = R.string.items
                                                    )
                                                } | KD ${cartData?.data?.totalAmount}\"\n",
                                                color = Color.White,
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                modifier = Modifier.padding(start = 12.dp)
                                            )

                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.padding(end = 12.dp)
                                            ) {
                                                Icon(
                                                    painter = painterResource(id = R.drawable.view_cart),
                                                    contentDescription = "Cart Icon",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(18.dp)
                                                )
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

                    var bottomScroll = rememberScrollState()
                    if (showBottomSheet) {
                        ModalBottomSheet(
                            onDismissRequest = {
                                showBottomSheet = false
                                scope.launch { sheetState.hide() }
                            },
                            dragHandle = {},
                            sheetState = sheetState,
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(750.dp)
                                    .background(
                                        Color.White, shape = RoundedCornerShape(
                                            topStart = 19.dp, topEnd = 19.dp
                                        )
                                    )
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .verticalScroll(bottomScroll)
                                ) {
                                    Box(modifier = Modifier.fillMaxWidth()) {
                                        AsyncImage(
                                            model = if (data?.data?.addressDetails?.resLogo.isNullOrEmpty()) R.drawable.bg_rectangle else customResData?.data?.image,
                                            contentDescription = null,
                                            contentScale = ContentScale.FillBounds,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(200.dp)
                                                .clip(
                                                    RoundedCornerShape(
                                                        topStart = 19.dp, topEnd = 19.dp
                                                    )
                                                )
                                                .background(Color.Gray)
                                        )
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopStart)
                                                .padding(
                                                    start = 22.dp,
                                                    top = 16.dp,
                                                    end = 16.dp,
                                                    bottom = 16.dp
                                                )
                                        ) {
                                            var dd: Int? = null
                                            if (customResData?.data?.customizeItems?.size == 0) {
                                                dd = R.drawable.cross_g
                                            } else {
                                                dd = R.drawable.cross_w
                                            }
                                            Image(
                                                painter = painterResource(
                                                    id = R.drawable.cross_g
                                                ),
                                                contentDescription = "Back Button",
                                                modifier = Modifier
                                                    .size(32.dp)
                                                    .clickable {
                                                        // showBottomSheet = false
                                                        scope.launch {
                                                            if (sheetState.isVisible) {
                                                                sheetState.hide() // Close with animation
                                                                showBottomSheet = false
                                                            } else {
                                                                showBottomSheet = true
                                                                sheetState.show() // Show with animation
                                                            }
                                                        }
                                                    },
                                            )
                                        }
                                    }

                                    val checkedItems =
                                        remember { mutableStateMapOf<String, Boolean>() }
                                    LazyColumn(
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(bottom = 10.dp)
                                    ) {
                                        item {
                                            Column(
                                                modifier = Modifier.padding(
                                                    horizontal = 16.dp
                                                )
                                            ) {
                                                Spacer(
                                                    modifier = Modifier.height(
                                                        8.dp
                                                    )
                                                )

                                                Text(
                                                    text = "${customResData?.data?.name}",
                                                    fontSize = 16.sp,
                                                    color = Color(
                                                        0xFF333333
                                                    ),
                                                    fontFamily = FontFamily(
                                                        Font(
                                                            R.font.montserrat_bold
                                                        )
                                                    ),
                                                    modifier = Modifier.padding(
                                                        bottom = 8.dp
                                                    )
                                                )

                                                val cal = customResData?.data?.nutrition?.calories
                                                var calText: String? = null
                                                if (cal != null) {
                                                    calText = if (cal > 999) {
                                                        "${cal / 1000} kcal"
                                                    } else {
                                                        "$cal kcal"
                                                    }
                                                }
                                                Text(
                                                    text = calText ?: "",
                                                    fontSize = 14.sp,
                                                    color = Color.Gray,
                                                    fontFamily = FontFamily(
                                                        Font(R.font.montserrat_medium)
                                                    )
                                                )
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Text(
                                                    text = "KD ${customResData?.data?.price}",
                                                    fontSize = 16.sp,
                                                    color = Color(
                                                        0xFF333333
                                                    ),
                                                    fontFamily = FontFamily(
                                                        Font(R.font.montserrat_bold)
                                                    )
                                                )
                                                Spacer(
                                                    modifier = Modifier.height(
                                                        10.dp
                                                    )
                                                )
                                                Text(
                                                    text = "${customResData?.data?.description}",
                                                    fontSize = 12.sp,
                                                    color = Color(
                                                        0xFF9D9D9D
                                                    ),
                                                    fontFamily = FontFamily(
                                                        Font(R.font.montserrat_regular)
                                                    ),
                                                    modifier = Modifier.padding(
                                                        bottom = 8.dp
                                                    )
                                                )

                                                Spacer(
                                                    modifier = Modifier.height(
                                                        10.dp
                                                    )
                                                )

                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.spacedBy(
                                                        12.dp
                                                    )
                                                ) {
                                                    Text(
                                                        text = stringResource(R.string._1_most_liked),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(
                                                            Font(R.font.montserrat_semibold)
                                                        ),
                                                        color =  data?.data?.colorCode.toColorSafe()
                                                    )
                                                    Text(
                                                        text = "|",
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(
                                                            Font(R.font.montserrat_regular)
                                                        ),
                                                        color = Color(
                                                            0xFF333333
                                                        )
                                                    )
                                                    Row {
                                                        Icon(
                                                            painter = painterResource(
                                                                id = R.drawable.like
                                                            ),
                                                            contentDescription = null,
                                                            tint = Color(
                                                                0xFF000000
                                                            ),
                                                            modifier = Modifier.size(
                                                                12.dp
                                                            )
                                                        )
                                                        Spacer(
                                                            modifier = Modifier.width(
                                                                6.dp
                                                            )
                                                        )
                                                        Text(
                                                            text = "100% (67)",
                                                            fontSize = 12.sp,
                                                            fontFamily = FontFamily(
                                                                Font(
                                                                    R.font.montserrat_regular
                                                                )
                                                            ),
                                                            color = Color(
                                                                0xFF333333
                                                            )
                                                        )
                                                    }
                                                }

                                                Spacer(
                                                    modifier = Modifier.height(
                                                        10.dp
                                                    )
                                                )/* Divider(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(4.dp)
                                                .background(
                                                    color = Color(
                                                        0xFFF6F6F6)))*/

                                                Divider(
                                                    color = Color(0xFFF6F6F6),
                                                    thickness = 6.dp,
                                                    modifier = Modifier.fillMaxWidth()
                                                )
                                                Spacer(
                                                    Modifier.height(
                                                        10.dp
                                                    )
                                                )
                                            }
                                        }

                                        if ((customResData?.data?.customizeItems?.size ?: 0) > 0) {
                                            item {
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(horizontal = 16.dp)
                                                ) {
                                                    Text(
                                                        text = stringResource(R.string.customisable),
                                                        fontSize = 16.sp,
                                                        color = Color(
                                                            0xFF333333
                                                        ),
                                                        fontFamily = FontFamily(
                                                            Font(
                                                                R.font.montserrat_semibold
                                                            )
                                                        ),
                                                        modifier = Modifier.padding(bottom = 8.dp)
                                                    )
                                                }
                                            }

                                            items(
                                                customResData?.data?.customizeItems?.size
                                                    ?: 0
                                            ) { items ->
                                                val item = customResData?.data?.customizeItems?.get(
                                                    items
                                                )
                                                Column(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(horizontal = 8.dp)
                                                ) {
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(end = 16.dp), // Reduce the space between items
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {

                                                        androidx.compose.material3.Checkbox(
                                                            checked = checkedItems[item.toString()]
                                                                ?: false,
                                                            onCheckedChange = { isChecked ->
                                                                checkedItems[item.toString()] =
                                                                    isChecked
                                                                if (isChecked) {
                                                                    checkedItemIds.add(
                                                                        item?._id.toString()
                                                                    )
                                                                } else {
                                                                    checkedItemIds.remove(
                                                                        item?._id.toString()
                                                                    ) // Remove ID from the list
                                                                }
                                                            },
                                                            colors = CheckboxDefaults.colors(
                                                                checkedColor = Color(
                                                                    0xFF33BD8C
                                                                ),
                                                                uncheckedColor = Color(
                                                                    0XFF9B9E9F
                                                                ),
                                                                checkmarkColor = Color.White
                                                            )
                                                        )
                                                        Text(
                                                            text = "${item?.name}",
                                                            color = Color(
                                                                0xFF333333
                                                            ),
                                                            fontSize = 12.sp,
                                                            fontFamily = FontFamily(
                                                                Font(R.font.montserrat_regular)
                                                            )
                                                        )

                                                        Spacer(
                                                            modifier = Modifier.weight(
                                                                1f
                                                            )
                                                        )
                                                        Text(
                                                            text = "KD ${item?.price}",
                                                            color = Color(
                                                                0xFF333333
                                                            ),
                                                            fontSize = 12.sp,
                                                            fontFamily = FontFamily(
                                                                Font(R.font.montserrat_regular)
                                                            )
                                                        )
                                                    }
                                                    Divider(
                                                        color = Color(
                                                            0xFFF6F6F6
                                                        ), thickness = 1.dp
                                                    )
                                                }
                                            }
                                        }

                                        item {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 16.dp)
                                            ) {

                                                Spacer(
                                                    modifier = Modifier.height(
                                                        6.dp
                                                    )
                                                )

                                                Text(
                                                    text = stringResource(R.string.add_instruction),
                                                    fontSize = 16.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                    color = Color(0xFF333333)
                                                )
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Box(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .background(
                                                            Color(0xFFF6F6F6),
                                                            shape = RoundedCornerShape(8.dp)
                                                        )
                                                ) {
                                                    Row(
                                                        modifier = Modifier.fillMaxWidth(),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        if (!instructionValue.equals("")) {
                                                            instruction = instruction
                                                        } else instruction = ""
                                                        TextField(
                                                            value = instruction,
                                                            onValueChange = {
                                                                instruction = it
                                                                instructionValue = it
                                                            },
                                                            modifier = Modifier
                                                                .weight(1f)
                                                                .height(100.dp),
                                                            textStyle = TextStyle(
                                                                fontSize = 12.sp,
                                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                                color = Color.Black
                                                            ),
                                                            shape = RoundedCornerShape(8.dp),
                                                            placeholder = {
                                                                Text(
                                                                    text = stringResource(R.string.add_instruction),
                                                                    fontSize = 12.sp,
                                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                                    color = Color(0xFFAEAEAE)
                                                                )
                                                            },
                                                            keyboardOptions = KeyboardOptions.Default.copy(
                                                                imeAction = ImeAction.Done
                                                            ),
                                                            colors = TextFieldDefaults.colors(
                                                                focusedContainerColor = Color.Transparent,
                                                                unfocusedContainerColor = Color.Transparent,
                                                                focusedIndicatorColor = Color.Transparent,
                                                                unfocusedIndicatorColor = Color.Transparent,
                                                                cursorColor = Color.Black
                                                            )
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    Divider(
                                        color = Color(0xFFF6F6F6),
                                        thickness = 3.dp,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .shadow(
                                                elevation = 6.dp,
                                                shape = RectangleShape,
                                                clip = false
                                            )
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color(0xFFFFFFFF))
                                            .padding(
                                                start = 16.dp,
                                                end = 16.dp,
                                                top = 16.dp,
                                                bottom = 0.dp
                                            )
                                            .align(Alignment.CenterHorizontally)
                                    )
                                    {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {

                                            androidx.compose.material3.Button(
                                                onClick = {
                                                    if (mRecommenededSelected.equals("1")) {
                                                        showBottomSheet = false
                                                        showCartCount = true
                                                        viewModel.cartTypeDeliveryTakeaway.value =
                                                            selectedDeliveryOpion
                                                        val model = AddToCartRequest(
                                                            viewModel.recommendData.value?._id.toString(),
                                                            1,
                                                            checkedItemIds.toList(),
                                                            instructionValue,
                                                            CommonUtils.CARTTYPE.PLUS.type,
                                                            selectedDeliveryOpion
                                                        )
                                                        CustomLoader.showLoader(context as Activity)
                                                        viewModel.addToCartApi(
                                                            SharedPreference.get(context).accessToken,
                                                            model
                                                        )
                                                    } else {
                                                        viewModel.menuData.value?.quantity =
                                                            viewModel.menuData.value?.quantity?.plus(
                                                                1
                                                            )
                                                        showBottomSheet = false
                                                        showCartCount = true
                                                        val quantity =
                                                            viewModel.menuData.value?.quantity
                                                        viewModel.cartTypeDeliveryTakeaway.value =
                                                            selectedDeliveryOpion

                                                        val model = AddToCartRequest(
                                                            viewModel.menuData.value?._id.toString(),
                                                            1,
                                                            checkedItemIds.toList(),
                                                            instructionValue,
                                                            CommonUtils.CARTTYPE.PLUS.type,
                                                            selectedDeliveryOpion
                                                        )
                                                        CustomLoader.showLoader(context as Activity)
                                                        viewModel.addToCartApi(
                                                            SharedPreference.get(
                                                                context
                                                            ).accessToken, model
                                                        )
                                                    }
                                                },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(50.dp),
                                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                    containerColor = data?.data?.colorCode.toColorSafe()
                                                )
                                            ) {
                                                Text(
                                                    text = stringResource(R.string.add_to_cart),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                    fontSize = 14.sp,
                                                    color = Color.White
                                                )
                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(30.dp))
                                }
                            }
                        }
                    }

                    //second for option
                    if (showCustomSheet) {
                        ModalBottomSheet(
                            onDismissRequest = {
                                showCustomSheet = false
                                getItemByCart?.data = null

                                scope.launch { sheetState.hide() }
                            },
                            dragHandle = {},
                            sheetState = sheetState,
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(400.dp)
                                    .background(
                                        Color.White, shape = RoundedCornerShape(
                                            topStart = 19.dp, topEnd = 19.dp
                                        )
                                    )
                            ) {
                                Column(modifier = Modifier.padding(bottom = 20.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(
                                                color = Color(0XFFF7F7F7),
                                                shape = RoundedCornerShape(
                                                    topEnd = 19.dp, topStart = 19.dp
                                                )
                                            )
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(16.dp)
                                        ) {
                                            Image(
                                                painter = painterResource(id = R.drawable.back),
                                                contentDescription = "",
                                                modifier = Modifier
                                                    .align(
                                                        Alignment.CenterStart
                                                    )
                                                    .clickable {
                                                        //showCustomSheet = false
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
                                                text = stringResource(R.string.customise_order),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0XFF333333),
                                                modifier = Modifier.align(
                                                    Alignment.Center
                                                )
                                            )

                                        }
                                    }
                                    LazyColumn {
                                        items(getItemByCart?.data?.size ?: 0) {
                                            Spacer(modifier = Modifier.height(15.dp))
                                            var qty by remember {
                                                mutableStateOf(
                                                    getItemByCart?.data?.get(
                                                        it
                                                    )?.quantity
                                                )
                                            }
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(16.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                AsyncImage(
                                                    model = getItemByCart?.data?.get(it)?.itemDetails?.image?.toString(),
                                                    contentDescription = "",
                                                    modifier = Modifier
                                                        .size(72.dp)
                                                        .clip(RoundedCornerShape(6.dp)),
                                                    contentScale = ContentScale.Crop
                                                )
                                                Column(modifier = Modifier.padding(start = 12.dp)) {
                                                    Box(modifier = Modifier.fillMaxWidth()) {
                                                        Row(
                                                            verticalAlignment = Alignment.CenterVertically,
                                                            horizontalArrangement = Arrangement.spacedBy(
                                                                6.dp
                                                            )
                                                        ) {
                                                            Column(
                                                                verticalArrangement = Arrangement.spacedBy(
                                                                    4.dp
                                                                )
                                                            ) {
                                                                Text(
                                                                    text = getItemByCart?.data?.get(
                                                                        it
                                                                    )?.itemDetails?.name.toString(),
                                                                    color = Color(0XFF051117),
                                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                                    fontSize = 12.sp
                                                                )
                                                                Row(
                                                                    verticalAlignment = Alignment.CenterVertically,
                                                                    horizontalArrangement = Arrangement.spacedBy(
                                                                        5.dp
                                                                    )
                                                                ) {
                                                                    Text(
                                                                        text = getItemByCart?.data?.get(
                                                                            it
                                                                        )?.customizeDetails?.map { it.name }
                                                                            ?.joinToString(", ")
                                                                            .toString(),
                                                                        fontSize = 12.sp,
                                                                        fontFamily = FontFamily(
                                                                            Font(R.font.montserrat_regular)
                                                                        ),
                                                                        color = Color(0XFF616161))
                                                                }
                                                                Text(
                                                                    text = "KD " + getAmount(
                                                                        getItemByCart?.data?.get(it)?.amount?.toInt()
                                                                            ?: 0,
                                                                        getItemByCart?.data?.get(it)?.quantity?.toInt()
                                                                            ?: 0,
                                                                        qty ?: 0
                                                                    ),
                                                                    color = Color(0XFF333333),
                                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                                    fontSize = 12.sp
                                                                )

                                                                Text(
                                                                    text = "${
                                                                        getItemByCart?.data?.get(
                                                                            it
                                                                        )?.instructions
                                                                    }",
                                                                    color = Color(0XFF616161),
                                                                    modifier = Modifier.padding(end = 58.dp),
                                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                                    fontSize = 10.sp
                                                                )
                                                            }
                                                        }
                                                        Box(
                                                            modifier = Modifier.align(Alignment.CenterEnd)
                                                        ) {
                                                            Row(
                                                                verticalAlignment = Alignment.CenterVertically,
                                                                horizontalArrangement = Arrangement.spacedBy(12.dp),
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
                                                                    .height(28.dp).padding(start = 10.dp, end = 10.dp, bottom = 5.dp, top = 5.dp)
                                                            )
                                                            {
                                                                Image(
                                                                    painter = painterResource(id = R.drawable.remove_qty_cl),
                                                                    contentDescription = "",

                                                                    modifier = Modifier
                                                                        .size(16.dp)
                                                                        .clickable {
                                                                            if ((qty ?: 0) > 1) {
                                                                                qty = (qty ?: 0) - 1
                                                                                val model =
                                                                                    AddToCartRequest(
                                                                                        getItemByCart?.data?.get(
                                                                                            it
                                                                                        )?.itemId.toString(),
                                                                                        1,
                                                                                        checkedItemIds.toList(),
                                                                                        instructionValue,
                                                                                        CommonUtils.CARTTYPE.MINUS.type,
                                                                                        selectedDeliveryOpion.toInt()
                                                                                    )
                                                                                CustomLoader.showLoader(
                                                                                    context as Activity
                                                                                )
                                                                                viewModel.addToCartApi(
                                                                                    SharedPreference.get(
                                                                                        context
                                                                                    ).accessToken,
                                                                                    model
                                                                                )
                                                                            } else {
                                                                                showCustomSheet =
                                                                                    false
                                                                                CustomLoader.showLoader(
                                                                                    context as Activity
                                                                                )
                                                                                viewModel.removeCartResponse(
                                                                                    getItemByCart?.data?.get(
                                                                                        it
                                                                                    )?._id.toString(),
                                                                                    getItemByCart?.data?.get(it)?._id.toString(),   //change id to restaurant idd
                                                                                    SharedPreference.get(
                                                                                        context
                                                                                    ).accessToken
                                                                                )
                                                                            }
                                                                        })

                                                                Text(
                                                                    qty.toString(),
                                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                                    color = Color(0XFF616161),
                                                                    fontSize = 12.sp
                                                                )

                                                                Image(
                                                                    painter = painterResource(id = R.drawable.add_qty_cl),
                                                                    contentDescription = "",
                                                                    colorFilter = ColorFilter.tint(
                                                                        data?.data?.colorCode.toColorSafe()
                                                                    ),
                                                                    modifier = Modifier
                                                                        .size(16.dp)
                                                                        .clickable {
                                                                            qty = (qty ?: 0) + 1
                                                                            CustomLoader.showLoader(
                                                                                context as Activity
                                                                            )
                                                                            viewModel.addToCartApi(
                                                                                SharedPreference.get(
                                                                                    context
                                                                                ).accessToken,
                                                                                AddToCartRequest(
                                                                                    getItemByCart?.data?.get(
                                                                                        it
                                                                                    )?.itemId.toString(),
                                                                                    1,
                                                                                    getItemByCart?.data?.get(
                                                                                        it
                                                                                    )?.customizeDetails?.map { it._id.toString() },
                                                                                    CommonUtils.CARTTYPE.PLUS.type,
                                                                                    selectedDeliveryOpion.toString()
                                                                                )
                                                                            )

                                                                            /*viewModel.addToCartApi(
                                                                            SharedPreference.get(
                                                                                context).accessToken,
                                                                            AddToCartRequest(
                                                                                getItemByCart?.data?.get(
                                                                                    it)?.itemId.toString(),
                                                                                qty ?: 0,
                                                                                getItemByCart?.data?.get(
                                                                                    it)?.customizeDetails?.map { it._id.toString() }))*/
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
                    }
                    //custum

                    if (showBottomSheet1) {
                        ModalBottomSheet(
                            onDismissRequest = {
                                showBottomSheet1 = false
                                scope.launch { sheetState1.hide() }
                            },
                            dragHandle = {},
                            sheetState = sheetState1,
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    // Fixed height for the modal sheet
                                    .background(
                                        Color.White, shape = RoundedCornerShape(
                                            topStart = 19.dp, topEnd = 19.dp
                                        )
                                    )
                                    .padding(bottom = 40.dp)
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    // Back Button
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .align(
                                                Alignment.Start
                                            )

                                            .background(color = Color(0xFFF7F7F7))
                                            .clickable {
                                                scope.launch {
                                                    if (sheetState1.isVisible) {
                                                        sheetState1.hide()
                                                        showBottomSheet1 = false
                                                    } else {
                                                        showBottomSheet1 = true
                                                        sheetState1.show()
                                                    }
                                                }
                                            }) {
                                        Box(
                                            modifier = Modifier
                                                .padding(16.dp)
                                                .fillMaxWidth()
                                        ) {
                                            Image(
                                                painter = painterResource(
                                                    id = R.drawable.back
                                                ),
                                                contentDescription = "Back Button",
                                                modifier = Modifier
                                                    .align(Alignment.CenterStart)
                                                    .clickable {
                                                        showBottomSheet1 = false
                                                    })
                                            Text(
                                                text = stringResource(R.string.repeat_order),
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                color = Color.Black,
                                                fontSize = 14.sp,
                                                modifier = Modifier.align(Alignment.Center)
                                            )
                                        }
                                    }
                                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {

                                        Spacer(modifier = Modifier.height(16.dp))
                                        // Row with Checkbox and Text
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Start
                                        ) {


                                            Image(
                                                painter = painterResource(
                                                    id = when (viewModel.menuData.value?.itemType.toString()) {
                                                        "1" -> R.drawable.veg
                                                        "2" -> R.drawable.non_veg
                                                        else -> R.drawable.radio_btn_active
                                                    }
                                                ),
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .padding(end = 6.dp)
                                                    .height(16.dp)
                                                    .width(16.dp)
                                            )

                                            Spacer(
                                                modifier = Modifier.width(
                                                    8.dp
                                                )
                                            )
                                            Text(
                                                text = "${viewModel.menuData.value?.name}",
                                                style = TextStyle(
                                                    fontFamily = FontFamily(
                                                        Font(R.font.montserrat_semibold)
                                                    ),
                                                    fontSize = 14.sp,
                                                    color = Color.Black
                                                )
                                            )
                                        }

                                        Text(
                                            text = "   KD ${viewModel.menuData.value?.price}",
                                            fontSize = 12.sp,
                                            color = Color(0xFF333333),
                                            textAlign = TextAlign.Start,
                                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                            modifier = Modifier
                                                .align(
                                                    Alignment.CenterHorizontally
                                                )
                                                .fillMaxWidth()
                                                .padding(
                                                    bottom = 8.dp, start = 22.dp
                                                )
                                        )
                                        Spacer(modifier = Modifier.height(16.dp))

                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            androidx.compose.material3.Button(
                                                onClick = {
                                                    mCartType = "2"
                                                    checkedItemIds.clear()
                                                    CustomLoader.showLoader(
                                                        context as Activity
                                                    )
                                                    viewModel.getRestaurantsCustomizationsItemsApi(
                                                        viewModel.menuData.value?._id.toString()
                                                    )
                                                    showBottomSheet = true
                                                    showBottomSheet1 = false
                                                },
                                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                    containerColor = Color(
                                                        0XFFD7FFF0
                                                    )
                                                ),
                                                modifier = Modifier.weight(
                                                    1f
                                                )
                                            ) {
                                                Text(
                                                    text = stringResource(R.string.i_ll_choose),
                                                    fontSize = 14.sp,
                                                    fontFamily = FontFamily(
                                                        Font(R.font.montserrat_medium)
                                                    ),
                                                    color = Color(0XFF33BD8C)
                                                )
                                            }

                                            Spacer(
                                                modifier = Modifier.width(
                                                    16.dp
                                                )
                                            )

                                            androidx.compose.material3.Button(
                                                onClick = {
                                                    //extra

                                                    val lastIndex =
                                                        getItemByCart?.data?.lastIndex ?: -1
                                                    val quantity = if (lastIndex >= 0) {
                                                        getItemByCart?.data?.get(lastIndex)?.quantity
                                                    } else {
                                                        null
                                                    }
                                                    val customise = if (lastIndex >= 0) {
                                                        getItemByCart?.data?.get(lastIndex)?.customize
                                                    } else {
                                                        null
                                                    }

                                                    showBottomSheet1 = false

                                                    viewModel.menuData.value?.quantity =
                                                        quantity?.plus(1)

                                                    val model = AddToCartRequest(
                                                        viewModel.menuData.value?._id.toString(),
                                                        viewModel.menuData.value?.quantity ?: 0,
                                                        customise?.toList()
                                                    )

                                                    CustomLoader.showLoader(
                                                        context as Activity
                                                    )
                                                    viewModel.addToCartApi(
                                                        SharedPreference.get(
                                                            context
                                                        ).accessToken, model
                                                    )
                                                },
                                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                    containerColor = Color(
                                                        0xFF33BD8C
                                                    )
                                                ),
                                                modifier = Modifier.weight(
                                                    1f
                                                )
                                            ) {
                                                Text(
                                                    text = stringResource(R.string.repeat_last),
                                                    fontSize = 14.sp,
                                                    fontFamily = FontFamily(
                                                        Font(R.font.montserrat_medium)
                                                    ),
                                                    color = Color.White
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

@Composable
fun DotsIndicator(totalDots: Int, selectedIndex: Int, colorCode: String = "#33BDBC") {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(CircleShape)
            .padding(6.dp)
    ) {
        for (index in 0 until totalDots) {
            IndicatorDotShow(
                isSelected = index == selectedIndex,
                selectedColor = colorCode.toColor()
            )
        }
    }
}

@Composable
fun IndicatorDotShow(
    isSelected: Boolean,
    selectedColor: Color = Color(0xFF4AB1A2),
    unselectedColor: Color = Color(0xFFDCDCDC)
) {
    Box(
        modifier = Modifier
            .padding(4.dp)
            .size(8.dp) // Larger size for selected dot
            .clip(CircleShape)
            .background(if (isSelected) selectedColor else unselectedColor)
    )
}

//show recommended filter

data class FilterItem(val text: String, val count: Int)

@Composable
fun FilterPopup(
    context: Context,
    selectId: String,
    viewModel: M1ViewModel,
    menuData: GetRestuarntMenusResponse?,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(8.dp), shadowElevation = 4.dp
        ) {
            Column(
                modifier = Modifier
                    .width(221.dp)
                    .padding(8.dp)
            ) {
                menuData?.data?.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp)
                            .clickable {
                                CustomLoader.showLoader(context as Activity)
                                viewModel.setMenuSelectedId(item._id.toString() ?: "0")
                                viewModel.getRestaurantsDetailsItemsApi(
                                    SharedPreference.get(context).accessToken,
                                    selectId.toString(),
                                    CommonUtils.ITEMTYPE.BOTH.type,
                                    "",
                                    item._id.toString()
                                )

                                onDismiss()

                            },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.resCategory ?: "",
                            color = Color(0xFF333333),
                            style = TextStyle(
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))
                            )
                        )

                        Text(
                            text = item.menuCount.toString(),
                            color = Color(0xFF333333),
                            style = TextStyle(
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))
                            )
                        )
                    }
                }
            }
        }
    }

}


@Composable
fun CheckWorkingDaysWithCustomFormat(workingDays: List<String>): Boolean {
    val customFontFamily = FontFamily(Font(R.font.montserrat_semibold))
    val customTextStyle = TextStyle(
        fontFamily = customFontFamily,
        fontSize = 16.sp,
        color = Color.Green
    )
    val currentDay = LocalDate.now()
        .dayOfWeek
        .toString()
        .lowercase(Locale.getDefault())
        .replaceFirstChar { it.uppercaseChar() }

    return workingDays.contains(currentDay)
}


//availability
@SuppressLint("MissingInflatedId")
fun showAvailablity(context: Context, viewModel: M1ViewModel) {
    val dialog = android.app.AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.availability_popup, null)
    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
    }.show()

//   val restName = v.findViewById<TextView>(R.id.textView3)
}

data class Nutrient(val label: String, val value: String)


