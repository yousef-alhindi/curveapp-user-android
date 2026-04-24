package com.fluper.curve_user_android.ui.m4

import android.app.Activity
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
import com.fluper.curve_user_android.ui.m3.lineView
import com.fluper.curve_user_android.ui.m8.SupplementsFoodOrders
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackOrder(viewModel: M1ViewModel, navHostController: NavHostController) {
    viewModel.showBottomBar.value=true
    val context = LocalContext.current
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        (context as Activity).window.insetsController?.setSystemBarsAppearance(WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    (context as Activity).window.statusBarColor = ContextCompat.getColor(context as Activity, R.color.hhhh)

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {
        var showBottomSheet by remember { mutableStateOf(false) }
        val sheetState = rememberModalBottomSheetState()
        val selectedOrderType = remember { mutableStateOf("all") }
        val orderTypes = listOf(stringResource(R.string.ongoing),
            stringResource(R.string.past), stringResource(R.string.scheduled)
        )

        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = {
                    showBottomSheet = false
                },
                dragHandle = {},
                sheetState = sheetState, ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(
                            Color.White, shape = RoundedCornerShape(
                                topStart = 19.dp, topEnd = 19.dp
                            )
                        )) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .background(color = Color(0xFFF7F7F7))) {
                            Box(modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(start = 16.dp, top = 16.dp)
                                .size(18.dp)) {
                                Image(
                                    painter = painterResource(
                                        id = R.drawable.back),
                                    contentDescription = "Back Button",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clickable {
                                            showBottomSheet = false
                                        }, )
                            }

                            Text(
                                text = "Filter by",
                                fontSize = 14.sp,
                                color = Color(0xFF333333),
                                textAlign = TextAlign.Center,
                                fontFamily = FontFamily(
                                    Font(R.font.montserrat_semibold)),
                                modifier = Modifier
                                    .align(
                                        Alignment.Center
                                    )
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp))
                        }

                        Column(modifier = Modifier.padding(
                                16.dp)) {

                            Text(
                                text = stringResource(R.string.order_type),
                                fontSize = 16.sp,
                                color = Color(0xFF333333),
                                fontFamily = FontFamily(
                                    Font(R.font.montserrat_semibold)),
                                modifier = Modifier)
                            Spacer(modifier = Modifier.height(8.dp))

                            orderTypes.forEach { orderType ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            if (viewModel.selectedTabPlacedOrder.value.equals(1)) {
                                                selectedOrderType.value = orderType
                                                CustomLoader.showLoader(context)
                                                viewModel.getAllOrdersAppi(
                                                    SharedPreference.get(context).userID,
                                                    selectedOrderType.value,
                                                    SharedPreference.get(context).accessToken
                                                )
                                                showBottomSheet = false
                                            } else {
                                                selectedOrderType.value = orderType
                                                CustomLoader.showLoader(context)
                                                viewModel.getSupplementsAllOrders(
                                                    SharedPreference.get(
                                                        context
                                                    ).accessToken, selectedOrderType.value
                                                )
                                                showBottomSheet = false
                                            }
                                        }
                                        .padding(vertical = 4.dp)) {
                                    Image(painter = painterResource(
                                            id = if (selectedOrderType.value == orderType)
                                                R.drawable.radio_btn_active
                                            else
                                                R.drawable.radio_btn_inactive),
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp))

                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = orderType,
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color(0xFF333333)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)) {
            Column(modifier = Modifier
                .padding(top = 40.dp)
                .fillMaxWidth()
                .background(color = Color.White)) {
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = stringResource(R.string.my_orders),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }

                    Image(painter = painterResource(id = R.drawable.filter),
                        contentDescription = "Add Icon", modifier = Modifier
                            .size(18.dp)
                            .clickable {
                                showBottomSheet = true
                            })
                }
            }

            CustomTabs(navHostController,viewModel,context,selectedOrderType.value)
        }
    }
}

@Composable
fun CustomTabs(navHostController: NavHostController, viewModel: M1ViewModel, context: Activity,selectedOrderType:String) {
    var selectedType = 1
    var selectedTabIndex by remember { mutableStateOf(1) }
    val tabTitles = listOf(
        stringResource(R.string.supplement_orders),
        stringResource(R.string.food_orders) /*"Grocery Orders"*/
    )
    var selectedPos by remember { mutableStateOf(1) }

    Box(modifier = Modifier
        .fillMaxWidth()
        .background(Color.White)
        .padding(horizontal = 10.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
            items(tabTitles.size) { pos ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    androidx.compose.material.Text(text = tabTitles[pos],
                        fontSize = 12.sp,

                        modifier = Modifier
                            .padding(vertical = 15.dp)
                            .clickable {
                                selectedPos = pos
                                selectedType = pos
                                selectedTabIndex = pos
                                viewModel.selectedTabPlacedOrder.value = pos
                            },
                        color = if (viewModel.selectedTabPlacedOrder.value == pos) Color(0XFF333333) else Color(0XFF333333).copy(
                            alpha = 0.3f),//i have changed selectedPos to viewModel.selectedTabPlacedOrder.value
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                    if (viewModel.selectedTabPlacedOrder.value == pos) {
                        HorizontalDivider(modifier = Modifier.width(93.dp), thickness = 2.dp,
                            color = Color(0XFF33BD8C))
                    }
                }
            }
        }
        lineView(modifier1 = Modifier.align(Alignment.BottomCenter), 1.dp)
    }

    when (viewModel.selectedTabPlacedOrder.value) {
        0 -> SupplementsFoodOrders(navHostController,viewModel,context,selectedOrderType)
        1 -> FoodOrders(navHostController = navHostController,viewModel,context,selectedOrderType)
        2 -> androidx.compose.material.Text("Content for Grocery Orders")
    }
}