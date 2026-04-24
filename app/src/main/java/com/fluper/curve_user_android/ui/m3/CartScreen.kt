package com.fluper.curve_user_android.ui.m3

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.widget.Toast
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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Checkbox
import androidx.compose.material.Divider
import androidx.compose.material.RadioButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.platform.LocalContext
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
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.AddToCartRequest
import com.fluper.curve_user_android.request.UpdateCartItemsRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.getAmount
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.util.toColorSafe
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.github.fengdai.compose.pulltorefresh.PullToRefresh
import com.github.fengdai.compose.pulltorefresh.rememberPullToRefreshState
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(viewModel: M1ViewModel, context: Activity, navController: NavHostController) {
    val cartData by viewModel.responseGetCartByRes.observeAsState()
    val recommendedListData by viewModel.youmustTryListResponse.observeAsState()
    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(activity = context)
        viewModel.getCartByRes(SharedPreference.get(context).accessToken, (context as OrderFoodActivity).selectedId)
        viewModel.youMustListApi((context as OrderFoodActivity).selectedId, SharedPreference.get(context).userID, SharedPreference.get(context).accessToken)
    }
    var showBottomSheet1 by remember { mutableStateOf(false) }
    val sheetState1 = rememberModalBottomSheetState()
    var selectedMenu by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    var bottomScroll = rememberScrollState()
    var showBottomSheet by remember { mutableStateOf(false) }
    var showBottomSheetR by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showCustomSheet by remember { mutableStateOf(false) }
    var showbottomIndex by remember { mutableStateOf(0) }
    var checkedItemIds = remember { mutableStateListOf<String>() }
    val addToCart by viewModel.addToCartResponse.observeAsState()
    val removeCart by viewModel.removeCartResponse.observeAsState()
    val updateCart by viewModel.updateItemResponse.observeAsState()
    val getItemByCart by viewModel.responseGetItemByCart.observeAsState()
    var instruction by remember { mutableStateOf("") }
    var instructionValue = ""
    var ins by remember { mutableStateOf("") }
    var insValue = ""
    var isActive by remember { mutableStateOf(true) }
    var isWorkingDays by remember { mutableStateOf(true) }

    LaunchedEffect(addToCart) {
        addToCart?.let { response ->
            Toast.makeText(
                context,
                response.message ?: "Item added to cart",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    if (updateCart?.success == true) {
        Log.d("TAG", "CartScreen:updated")
        showBottomSheet = false
        updateCart?.success = false
        viewModel.getCartByRes(SharedPreference.get(context).accessToken, (context as OrderFoodActivity).selectedId)
        viewModel.youMustListApi((context as OrderFoodActivity).selectedId, SharedPreference.get(context).userID, SharedPreference.get(context).accessToken)
    }

    if(removeCart?.success==true){
        removeCart?.success=false
        viewModel.getCartByRes(SharedPreference.get(context).accessToken, (context as OrderFoodActivity).selectedId)
        viewModel.youMustListApi((context as OrderFoodActivity).selectedId, SharedPreference.get(context).userID, SharedPreference.get(context).accessToken)
    }

    val customResData by viewModel.getRestuarntCustomsItemsApi.observeAsState()

    if (addToCart?.success == true || removeCart?.success == true) {
        viewModel.getCartByRes(SharedPreference.get(context).accessToken, (context as OrderFoodActivity).selectedId)
        viewModel.youMustListApi((context as OrderFoodActivity).selectedId, SharedPreference.get(context).userID, SharedPreference.get(context).accessToken)
        addToCart?.success = false
        removeCart?.success = false
    }

    var refreshing by remember { mutableStateOf(false) }
       LaunchedEffect(refreshing) {
           if (refreshing) {
               refreshing = false
           }
       }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)
        .padding(top = 40.dp)) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White))
        {
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color(0xFFF7F7F7))) {

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {

                    Image(painter = painterResource(id = R.drawable.back),
                        contentDescription = "Back Button",
                        modifier = Modifier
                            .size(18.dp)
                            .clickable {
                                backDispatcher?.onBackPressed()
                            })

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = stringResource(R.string.cart),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            val scroll = rememberScrollState()

            PullToRefresh(
                state = rememberPullToRefreshState(isRefreshing = refreshing),
                onRefresh = { refreshing = true },
                dragMultiplier = 1f,
                refreshTriggerDistance = 100.dp,
                refreshingOffset = 60.dp,
                indicatorPadding = PaddingValues(top = 50.dp),
                indicator = { state, refreshTriggerDistance, _ ->
                }) {
                
            Column(modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scroll)
                .weight(1f))
            {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 30.dp, vertical = 5.dp)
                        .fillMaxWidth())
                {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        isActive = cartData?.data?.restaurant?.active?:true

                        if(cartData?.data?.restaurant?.documents?.workingDays!=null) {
                            isWorkingDays = CheckWorkingDays(cartData?.data?.restaurant?.documents?.workingDays?: emptyList())
                        }

                        Text(text = cartData?.data?.restaurant?.resName.toString(),
                            color = Color(0xFF333333),
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_bold))))

                        Row(horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .background(
                                    Color(0xFFEEEEEE), shape = RoundedCornerShape(12.dp)
                                )
                                .padding(start = 10.dp, end = 10.dp, top = 7.dp, bottom = 7.dp)
                                .clickable {
                                    navController.navigate("detail_food_screen")
                                }) {
                            Image(
                                painter = painterResource(id = R.drawable.add_small),
                                contentDescription = "",
                                modifier = Modifier.size(10.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = stringResource(R.string.add_item),
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0xFF333333))
                        }
                    }

                    /****************item added list***********/

                    LazyColumn(modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 2000.dp))
                    {
                        items(cartData?.data?.items?.size ?: 0)
                        { index ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(100.dp)
                                    .background(color = Color.White),
                                verticalAlignment = Alignment.CenterVertically) {
                                AsyncImage(
                                    model = cartData?.data?.items?.get(index)?.itemDetails?.image,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .height(72.dp)
                                        .width(72.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop)

                                Column(modifier = Modifier
                                    .clickable {
                                        if (cartData?.data?.items?.get(index)?.customizeDetails?.size ?: 0 > 0 || !cartData?.data?.items?.get(
                                                index
                                            )?.instructions.equals("")
                                        ) {
                                            showBottomSheet = true
                                        } else {
                                            showBottomSheet = false
                                        }
                                        showbottomIndex = index
                                        viewModel.getRestaurantsCustomizationsItemsApi(
                                            cartData?.data?.items?.get(
                                                index
                                            )?.itemId.toString()
                                        )
                                    }
                                    .padding(start = 12.dp)
                                    .weight(1f)) {
                                    Text(
                                        text = cartData?.data?.items?.get(index)?.itemDetails?.name.toString(),
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        color = Color(0xFF333333))
                                    if ((cartData?.data?.items?.get(index)?.customizeDetails?.size
                                            ?: 0) > 0) {
                                        Row(modifier = Modifier.clickable {},
                                            verticalAlignment = Alignment.CenterVertically) {
                                            Text(text = cartData?.data?.items?.get(index)?.customizeDetails?.map { it.name }
                                                ?.joinToString(",").toString(),
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                color = Color(0xFF616161)) }
                                    }

                                    Text(
                                        text = "KD ${cartData?.data?.items?.get(index)?.amount}",
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                        color = Color(0xFF333333))

                                    if(cartData?.data?.items?.get(index)?.customizeDetails?.size?:0>0 || !cartData?.data?.items?.get(index)?.instructions.equals("")){
                                        Row {
                                            Text(
                                                text = stringResource(R.string.edit),
                                                color = Color(0xFF616161),
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Image(
                                                painter = painterResource(id = R.drawable.down_arrow),
                                                contentDescription = null,
                                                modifier = Modifier.size(12.dp))
                                        }
                                    }

                                    Text(
                                        text = cartData?.data?.items?.get(index)?.instructions.orEmpty(),
                                        fontSize = 12.sp,
                                        modifier = Modifier.fillMaxWidth(),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color(0xFF616161),
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                }

//                                Spacer(modifier = Modifier.weight(1f))
                                /*************display add cart customization sheet***************/

                                val items = listOf(
                                    "Extra Gravy" to "KD 10",
                                    "Cheese" to "KD 8",
                                    "Raita" to "KD 20")

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .padding(vertical = 8.dp)
                                        .border(
                                        width = 1.dp,
                                        color = Color(0xFFF5F5F5),
                                        shape = RoundedCornerShape(8.dp))) {

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Image(painter = painterResource(id = R.drawable.remove_qty_cl),
                                        contentDescription = "subtract",
                                        colorFilter = ColorFilter.tint(cartData?.data?.restaurant?.colorCode.toColorSafe()),
                                        modifier = Modifier
                                            .padding(top = 4.dp)
                                            .size(19.dp)
                                            .clickable {
                                                checkedItemIds.clear()
                                                checkedItemIds.addAll(cartData?.data?.items?.get(
                                                    index
                                                )?.customizeDetails?.map { it._id.toString() }
                                                    ?: arrayListOf())
                                                if ((cartData?.data?.items?.get(index)?.quantity
                                                        ?: 0) > 1
                                                ) {
                                                    var instrcutons =
                                                        cartData?.data?.items?.get(index)?.instructions

                                                    val model = AddToCartRequest(
                                                        cartData?.data?.items?.get(index)?.itemId.toString(),
                                                        1,
                                                        checkedItemIds.toList(),
                                                        instrcutons,
                                                        CommonUtils.CARTTYPE.MINUS.type
                                                    )
                                                    CustomLoader.showLoader(
                                                        context as Activity
                                                    )
                                                    viewModel.addToCartApi(
                                                        SharedPreference.get(
                                                            context
                                                        ).accessToken, model
                                                    )
                                                } else {
                                                    CustomLoader.showLoader(
                                                        context as Activity
                                                    )
                                                    viewModel.removeCartResponse(
                                                        cartData?.data?.items?.get(index)?._id.toString(),
                                                        "",
                                                        SharedPreference.get(
                                                            context
                                                        ).accessToken
                                                    )

                                                    if (cartData?.data?.items?.size == 1) {
                                                        navController.popBackStack(
                                                            "detail_food_screen", false
                                                        )
                                                    }

                                                }
                                            })
                                    Spacer(modifier = Modifier.width(8.dp))

                                    Text(
                                        text = cartData?.data?.items?.get(index)?.quantity.toString(),
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        color = Color(0xFF333333),
                                        modifier = Modifier)
                                    Spacer(modifier = Modifier.width(8.dp))


                                    Image(painter = painterResource(id = R.drawable.add_qty_cl),
                                        contentDescription = "add",
                                        colorFilter = ColorFilter.tint(cartData?.data?.restaurant?.colorCode.toColorSafe()),
                                        modifier = Modifier
                                            .padding(top = 4.dp)
                                            .size(19.dp)
                                            .clickable {
                                                /*  selectedMenu =
                                                    cartData?.data?.items?.get(index)?._id.toString()
                                                checkedItemIds.clear()
                                                checkedItemIds.addAll(
                                                    cartData?.data?.items?.get(
                                                        index
                                                    )?.customizeDetails?.map { it?._id.toString() }
                                                        ?: arrayListOf()
                                                )*/

                                                if (isActive == true && isWorkingDays) {
                                                    checkedItemIds.clear()
                                                    checkedItemIds.addAll(cartData?.data?.items?.get(
                                                        index
                                                    )?.customizeDetails?.map { it._id.toString() }
                                                        ?: arrayListOf())

                                                    var instrcutons =
                                                        cartData?.data?.items?.get(index)?.instructions

                                                    val model = AddToCartRequest(
                                                        cartData?.data?.items?.get(index)?.itemId.toString(),
                                                        1,
                                                        checkedItemIds.toList(),
                                                        instrcutons,
                                                        CommonUtils.CARTTYPE.PLUS.type
                                                    )
                                                    CustomLoader.showLoader(
                                                        context as Activity
                                                    )
                                                    viewModel.addToCartApi(
                                                        SharedPreference.get(
                                                            context
                                                        ).accessToken, model
                                                    )
                                                } else {
                                                    showAvailablityCart(context, viewModel)
                                                }

                                            })
                                    Spacer(modifier = Modifier.width(8.dp))

                                }

                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(5.dp))
                /********message instrcution**********/
                var instruction by remember { mutableStateOf("") }

                // Outer Box to wrap the entire instruction bar
                Column(
                    modifier = Modifier
                        .padding(horizontal = 25.dp)
                        .fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Color(0xFFF6F6F6), shape = RoundedCornerShape(8.dp)
                            )) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically) {

                            TextField(
                                value = instruction,
                                onValueChange = {
                                    instruction = it
                                    viewModel.cartInstrcution.value = it
                                },
                                modifier = Modifier.weight(1f),
                                singleLine = true,
                                textStyle = TextStyle(
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    color = Color.Black),
                                shape = RoundedCornerShape(8.dp),
                                placeholder = {
                                    Text(
                                        text = stringResource(R.string.add_instruction),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color(0xFFAEAEAE))
                                },
                                trailingIcon = {
                                    Text(text = stringResource(R.string.save),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                        color = Color(0xFF333333),
                                        modifier = Modifier
                                            .clickable {
                                                showToastC(context, "Saved")
                                            }
                                            .padding(horizontal = 12.dp))
                                },
                                colors = TextFieldDefaults.colors(
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedContainerColor = Color.Transparent,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                if(recommendedListData?.data?.size?:0>0){
                Divider(modifier = Modifier
                    .fillMaxSize()
                    .height(4.dp)
                    .background(color = Color(0xFFF6F6F6)))
                Spacer(modifier = Modifier.height(20.dp))
                Column(modifier = Modifier
                    .padding(start = 30.dp)
                    .fillMaxWidth()) {

                    Text(text = stringResource(R.string.you_must_try),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        color = Color(0xFF333333))

                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp))
                    {
                        items(recommendedListData?.data?.size ?: 0) { index ->
                            val recommedData = recommendedListData?.data?.get(index)
                            var qty by remember { mutableStateOf(recommedData?.quantity) }
                            qty = recommedData?.quantity
                            Column(
                                modifier = Modifier
                                    .width(130.dp)
                                    .height(210.dp)
                                    .background(
                                        color = Color.White, shape = RoundedCornerShape(
                                            topStart = 10.dp, topEnd = 10.dp
                                        )
                                    )) {

                                Box(modifier = Modifier.fillMaxWidth()) {

                                    AsyncImage(
                                        model = if (recommedData?.image.isNullOrEmpty()) R.drawable.bg_rectangle else recommedData?.image,
                                        contentDescription = null,
                                        modifier = Modifier
                                            .clickable {
                                                checkedItemIds.clear()
                                                viewModel.youMustTryData.value = recommedData
                                                if (SharedPreference.get(context).isLogin) {
                                                    viewModel.youMustTryData.value = recommedData
                                                    CustomLoader.showLoader(context as Activity)
                                                    viewModel.getRestaurantsCustomizationsItemsApi(
                                                        recommedData?._id.toString()
                                                    )
                                                    checkedItemIds.clear()
                                                    showBottomSheetR = true
                                                } else {
                                                    NumberLoginActivity.moveToRes = true
                                                    val intent = Intent(
                                                        context, NumberLoginActivity::class.java
                                                    )
                                                    context.startActivity(intent)
                                                }
                                            }
                                            .width(130.dp)
                                            .height(150.dp)
                                            .clip(
                                                RoundedCornerShape(
                                                    topStart = 10.dp, topEnd = 10.dp
                                                )
                                            ),
                                        contentScale = ContentScale.Crop)

                                    if ((qty ?: 0) > 0) {
                                        Box(
                                            modifier = Modifier
                                                .offset(y = 12.dp)
                                                .align(Alignment.BottomEnd)
                                                .padding(end = 9.dp, bottom = 12.dp)) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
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
                                                    .height(28.dp)) {
                                                Image(painter = painterResource(
                                                    id = R.drawable.subtract),
                                                    contentDescription = "subtract",
                                                    modifier = Modifier
                                                        .padding(top = 4.dp)
                                                        .size(32.dp)
                                                        .clickable {
                                                            getItemByCart?.data?.clear()
                                                            viewModel.youMustTryData.value =
                                                                recommedData
                                                            viewModel.httpGetItemByCart(
                                                                SharedPreference.get(context).accessToken,
                                                                recommedData?._id.toString(),
                                                                ""
                                                            )
                                                            showCustomSheet = true
                                                            qty = recommedData?.quantity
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
                                                            checkedItemIds.clear()
                                                            viewModel.youMustTryData.value =
                                                                recommedData
                                                            if (SharedPreference.get(context).isLogin) {
                                                                viewModel.youMustTryData.value =
                                                                    recommedData
                                                                CustomLoader.showLoader(context as Activity)
                                                                viewModel.getRestaurantsCustomizationsItemsApi(
                                                                    recommedData?._id.toString()
                                                                )
                                                                checkedItemIds.clear()
                                                                showBottomSheetR = true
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
                                    } else {
                                        Image(painter = painterResource(id = R.drawable.add_cart),
                                            contentDescription = null,
                                            modifier = Modifier
                                                .align(Alignment.BottomEnd)
                                                .height(32.dp)
                                                .width(32.dp)
                                                .padding(end = 9.dp, bottom = 9.dp)
                                                .clickable {
                                                    if (SharedPreference.get(context).isLogin) {
                                                        viewModel.youMustTryData.value =
                                                            recommedData
                                                        CustomLoader.showLoader(context as Activity)
                                                        viewModel.getRestaurantsCustomizationsItemsApi(
                                                            recommedData?._id ?: ""
                                                        )
                                                        checkedItemIds.clear()
                                                        showBottomSheetR = true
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
                                        .background(color = Color.White)) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Image(
                                            painter = painterResource(
                                                id = when (recommedData?.itemType.toString()) {
                                                    "1" -> R.drawable.veg
                                                    "2" -> R.drawable.non_veg
                                                    else -> R.drawable.radio_btn_active
                                                }),
                                            contentDescription = null,
                                            modifier = Modifier
                                                .padding(end = 5.dp, start = 8.dp)
                                                .height(14.dp)
                                                .width(14.dp))
                                        Text(
                                            text = recommedData?.name ?: "", style = TextStyle(
                                                color = Color(0xFF333333),
                                                fontSize = 13.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "KD ${recommedData?.price.toString()}",
                                        style = TextStyle(
                                            color = Color(0xFF333333),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                        modifier = Modifier.padding(start = 10.dp))
                                    Spacer(modifier = Modifier.height(4.dp))
                                }
                            }
                        }
                    }

                    }
                }
            }
            }

            Spacer(modifier = Modifier.weight(1f))

            /*****************Bottom part********************/
            Divider(
                color = Color(0xFFF6F6F6), // Set a shadow color
                thickness = 3.dp, modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 6.dp, shape = RectangleShape, // No shape for the divider
                        clip = false
                    ))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFFFFF)) // Highlight the background
                    .padding(start = 16.dp, end = 16.dp,
                        bottom =    max(
                            WindowInsets.systemBars
                                .asPaddingValues()
                                .calculateBottomPadding(),
                            16.dp
                        ), top = 16.dp                        )
                    .align(Alignment.CenterHorizontally) // Center align the content horizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {

                    Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                        Text(
                            text = stringResource(R.string.total_amount),
                            color = Color(0xFF9D9D9D),
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            viewModel.totalCartRastuarntAmount.value = cartData?.data?.amount.toString()
                            Text(
                                text = "KD ${cartData?.data?.amount}",
                                color = Color(0xFF051117),
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                           /* Image(
                                painter = painterResource(id = R.drawable.i),
                                contentDescription = "eye_icon",
                                modifier = Modifier.size(14.dp))*/
                        }

                    }
                    Spacer(modifier = Modifier.weight(1f))

                    val scope = rememberCoroutineScope()

                    Button(
                        onClick = {
                            if (isActive == true && isWorkingDays) {
                                navController.navigate("checkout_screen")
                            }else{
                                showAvailablityCart(context, viewModel)
                            }
                        },
                        modifier = Modifier
                            .width(160.dp)
                            .height(50.dp), // Adjust height as needed
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = cartData?.data?.restaurant?.colorCode.toColorSafe())) {
                        Text(
                            text = stringResource(R.string.checkout),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            fontSize = 14.sp,
                            color = Color.White)
                    }
                }
            }
        }
    }
    if (showBottomSheet1) {
        ModalBottomSheet(
            onDismissRequest = {
                showBottomSheet1 = false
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
                    .padding(bottom = 30.dp)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp)) {
                    // Back Button
                    Box(modifier = Modifier
                        .align(Alignment.Start)
                        .size(18.dp)
                        .background(color = Color(0xFFF7F7F7))
                        .clickable {
                            showBottomSheet1 = false
                        }) {
                        Image(painter = painterResource(id = R.drawable.back),
                            contentDescription = "Back Button",
                            modifier = Modifier
                                .fillMaxSize()
                                .clickable {
                                    showBottomSheet1 = false
                                })
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    // Row with Checkbox and Text
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start) {
                        Image(
                            painter = painterResource(id = R.drawable.radio_btn_active),
                            contentDescription = null,
                            modifier = Modifier
                                .height(16.dp)
                                .width(16.dp))

                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = cartData?.data?.items?.find { it?._id == selectedMenu }?.itemDetails?.name.toString(),
                            style = TextStyle(
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                fontSize = 14.sp,
                                color = Color.Black))
                    }

                    Text(
                        text = "KD ${cartData?.data?.items?.find { it?._id == selectedMenu }?.itemDetails?.price}",
                        fontSize = 12.sp,
                        color = Color(0xFF333333),
                        textAlign = TextAlign.Start,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .fillMaxWidth()
                            .padding(bottom = 8.dp, start = 22.dp))
                    Spacer(modifier = Modifier.height(16.dp))

                    // Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Button(
                            onClick = {
                                checkedItemIds.clear()
                                showBottomSheet = true
                            },
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = Color(0XFFD7FFF0)),
                            modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.i_ll_choose),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                color = Color(0XFF33BD8C) // Green text color
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Button(
                            onClick = {
                                val model = AddToCartRequest(cartData?.data?.items?.find { it?._id == selectedMenu }?.itemId.toString(),
                                    (cartData?.data?.items?.find { it?._id == selectedMenu }?.quantity
                                        ?: 0) + 1,
                                    checkedItemIds.toList())

                                CustomLoader.showLoader(
                                    context as Activity)
                                viewModel.addToCartApi(
                                    SharedPreference.get(
                                        context).accessToken, model)
                                showBottomSheet1 = false
                            },
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF33BD8C)),
                            modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.repeat_last),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                color = Color.White)
                        }
                    }
                }
            }
        }
    }


    if (showBottomSheetR) {
        ModalBottomSheet(
            onDismissRequest = {
                showBottomSheetR = false
                scope.launch { sheetState.hide() }
            },
            dragHandle = {},
            sheetState = sheetState,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp)
                    .background(
                        Color.White, shape = RoundedCornerShape(topStart = 19.dp, topEnd = 19.dp)
                    )) {
                Column(modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(bottomScroll)) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        AsyncImage(
                            model = if (customResData?.data?.image.isNullOrEmpty()) R.drawable.bg_rectangle else customResData?.data?.image,
                            contentDescription = null,
                            contentScale = ContentScale.FillBounds,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .clip(RoundedCornerShape(topStart = 19.dp, topEnd = 19.dp))
                                .background(Color.Gray))
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(
                                    start = 22.dp, top = 16.dp, end = 16.dp, bottom = 16.dp
                                )) {
                            var dd: Int? = null
                            if (customResData?.data?.customizeItems?.size == 0) {
                                dd = R.drawable.cross_g
                            } else {
                                dd = R.drawable.cross_w
                            }
                            Image(
                                painter = painterResource(
                                    id = R.drawable.cross_g),
                                contentDescription = "Back Button",
                                modifier = Modifier
                                    .size(32.dp)
                                    .clickable {
                                        // showBottomSheet = false
                                        scope.launch {
                                            if (sheetState.isVisible) {
                                                sheetState.hide()
                                                showBottomSheetR = false
                                            } else {
                                                showBottomSheetR = true
                                                sheetState.show()
                                            }
                                        }
                                    },
                            )
                        }
                    }

                    val checkedItems = remember { mutableStateMapOf<String, Boolean>() }
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(bottom = 10.dp)) {
                        item {
                            Column(
                                modifier = Modifier.padding(
                                    horizontal = 16.dp)) {
                                Spacer(
                                    modifier = Modifier.height(
                                        8.dp))

                                Text(
                                    text = "${customResData?.data?.name}",
                                    fontSize = 16.sp,
                                    color = Color(
                                        0xFF333333),
                                    fontFamily = FontFamily(
                                        Font(
                                            R.font.montserrat_bold)),
                                    modifier = Modifier.padding(
                                        bottom = 8.dp))

                                var cal = customResData?.data?.nutrition?.calories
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
                                        Font(R.font.montserrat_medium)))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "KD ${customResData?.data?.price}",
                                    fontSize = 16.sp,
                                    color = Color(
                                        0xFF333333),
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_bold)))
                                Spacer(
                                    modifier = Modifier.height(
                                        10.dp))
                                Text(
                                    text = "${customResData?.data?.description}",
                                    fontSize = 12.sp,
                                    color = Color(
                                        0xFF9D9D9D),
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_regular)),
                                    modifier = Modifier.padding(
                                        bottom = 8.dp))

                                Spacer(
                                    modifier = Modifier.height(
                                        10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(
                                        12.dp)) {
                                    Text(
                                        text = "#1 Most Liked",
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(
                                            Font(R.font.montserrat_semibold)),
                                        color = Color(
                                            0xFF1D815D))
                                    Text(
                                        text = "|", fontSize = 12.sp, fontFamily = FontFamily(
                                            Font(R.font.montserrat_regular)), color = Color(
                                            0xFF333333))
                                    Row {
                                        Icon(
                                            painter = painterResource(
                                                id = R.drawable.like),
                                            contentDescription = null,
                                            tint = Color(
                                                0xFF000000),
                                            modifier = Modifier.size(
                                                12.dp))
                                        Spacer(
                                            modifier = Modifier.width(
                                                6.dp))
                                        Text(
                                            text = "100% (67)",
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(
                                                Font(
                                                    R.font.montserrat_regular)),
                                            color = Color(
                                                0xFF333333))
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))
                                Divider(
                                    color = Color(0xFFF6F6F6),
                                    thickness = 6.dp,
                                    modifier = Modifier.fillMaxWidth())
                                Spacer(
                                    Modifier.height(
                                        10.dp))
                            }
                        }

                        if ((customResData?.data?.customizeItems?.size ?: 0) > 0) {
                            item {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp)) {
                                    Text(
                                        text = "Customizations",
                                        fontSize = 16.sp,
                                        color = Color(
                                            0xFF333333),
                                        fontFamily = FontFamily(
                                            Font(
                                                R.font.montserrat_semibold)),
                                        modifier = Modifier.padding(bottom = 8.dp))
                                }
                            }

                            items(
                                customResData?.data?.customizeItems?.size ?: 0) { items ->
                                val item = customResData?.data?.customizeItems?.get(items)
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp)) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(end = 16.dp),
                                        verticalAlignment = Alignment.CenterVertically) {

                                        androidx.compose.material3.Checkbox(
                                            checked = checkedItems[item.toString()] ?: false,
                                            onCheckedChange = { isChecked ->
                                                checkedItems[item.toString()] = isChecked
                                                if (isChecked) { checkedItemIds.add(item?._id.toString())
                                                } else {
                                                    checkedItemIds.remove(item?._id.toString())
                                                }
                                            },
                                            colors = CheckboxDefaults.colors(
                                                checkedColor = Color(
                                                    0xFF33BD8C), uncheckedColor = Color(
                                                    0XFF9B9E9F), checkmarkColor = Color.White))
                                        Text(
                                            text = "${item?.name}",
                                            color = Color(
                                                0xFF333333),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_regular)))

                                        Spacer(
                                            modifier = Modifier.weight(
                                                1f))
                                        Text(
                                            text = "KD ${item?.price}",
                                            color = Color(
                                                0xFF333333),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_regular)))
                                    }
                                    Divider(
                                        color = Color(
                                            0xFFF6F6F6), thickness = 1.dp)
                                }
                            }
                        }

                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)) {

                                Spacer(
                                    modifier = Modifier.height(
                                        6.dp))

                                Text(
                                    text = "Add Instruction",
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    color = Color(0xFF333333))
                                Spacer(modifier = Modifier.height(6.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            Color(0xFFF6F6F6), shape = RoundedCornerShape(8.dp)
                                        )) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        if (!insValue.equals("")) {
                                            ins = ins
                                        } else ins = ""
                                        TextField(
                                            value = ins,
                                            onValueChange = {
                                                ins = it
                                                insValue = it
                                            },
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(100.dp),
                                            textStyle = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                color = Color.Black),
                                            shape = RoundedCornerShape(8.dp),
                                            placeholder = {
                                                Text(
                                                    text = "Add Instruction",
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    color = Color(0xFFAEAEAE))
                                            },
                                            keyboardOptions = KeyboardOptions.Default.copy(
                                                imeAction = ImeAction.Done),
                                            colors = TextFieldDefaults.colors(
                                                focusedContainerColor = Color.Transparent,
                                                unfocusedContainerColor = Color.Transparent,
                                                focusedIndicatorColor = Color.Transparent,
                                                unfocusedIndicatorColor = Color.Transparent,
                                                cursorColor = Color.Black))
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
                            .shadow(elevation = 6.dp, shape = RectangleShape, clip = false))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFFFFFF))
                            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 0.dp)
                            .align(Alignment.CenterHorizontally)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(),
                            verticalAlignment = Alignment.CenterVertically) {

                            androidx.compose.material3.Button(onClick = {
                                showBottomSheetR = false
                                val model = AddToCartRequest(viewModel.youMustTryData.value?._id.toString(),
                                    1, checkedItemIds.toList(),
                                    insValue,
                                    CommonUtils.CARTTYPE.PLUS.type,
                                    viewModel.cartTypeDeliveryTakeaway.value)
                                CustomLoader.showLoader(context as Activity)
                                viewModel.addToCartApi(SharedPreference.get(context).accessToken, model)
                                Log.d("TAG", "DetailsScreen: Clicked Recommended--- $model")
                            },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),
                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                    containerColor = Color(
                                        0XFF33BD8C))) {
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
    }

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
                    )) {
                Column(modifier = Modifier.padding(bottom = 20.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = Color(0XFFF7F7F7), shape = RoundedCornerShape(
                                    topEnd = 19.dp, topStart = 19.dp
                                )
                            )) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)) {
                            Image(painter = painterResource(id = R.drawable.back),
                                contentDescription = "",
                                modifier = Modifier
                                    .align(
                                        Alignment.CenterStart
                                    )
                                    .clickable {
                                        //showCustomSheet = false
                                        scope.launch {
                                            if (sheetState.isVisible) {
                                                sheetState.hide() // Close with animation
                                                showCustomSheet = false
                                            } else {
                                                showCustomSheet = true
                                                sheetState.show() // Show with animation
                                            }
                                        }
                                    })
                            Text(
                                text = "Customise Order",
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                color = Color(0XFF333333),
                                modifier = Modifier.align(
                                    Alignment.Center))

                        }
                    }
                    LazyColumn {
                        items(getItemByCart?.data?.size ?: 0) {
                            Spacer(modifier = Modifier.height(15.dp))
                            var qty by remember { mutableStateOf(getItemByCart?.data?.get(it)?.quantity) }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                AsyncImage(
                                    model = getItemByCart?.data?.get(it)?.itemDetails?.image?.toString(),
                                    contentDescription = "",
                                    modifier = Modifier
                                        .size(72.dp)
                                        .clip(
                                            RoundedCornerShape(6.dp)
                                        ),
                                    contentScale = ContentScale.Crop)
                                Column(modifier = Modifier.padding(start = 12.dp)) {

                                    Box(modifier = Modifier.fillMaxWidth()) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Column(
                                                verticalArrangement = Arrangement.spacedBy(
                                                    4.dp)) {
                                                Text(
                                                    text = getItemByCart?.data?.get(it)?.itemDetails?.name.toString(),
                                                    color = Color(0XFF051117),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                    fontSize = 12.sp)
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(
                                                        5.dp)) {
                                                    Text(text = getItemByCart?.data?.get(it)?.customizeDetails?.map { it.name }
                                                        ?.joinToString(", ").toString(),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                        color = Color(0XFF616161))
                                                }
                                                Text(
                                                    text = "KD " + getAmount(
                                                        getItemByCart?.data?.get(
                                                            it)?.amount?.toInt() ?: 0,
                                                        getItemByCart?.data?.get(it)?.quantity?.toInt()
                                                            ?: 0,
                                                        qty ?: 0),
                                                    color = Color(0XFF333333),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                    fontSize = 12.sp)

                                                Text(
                                                    text = "${getItemByCart?.data?.get(it)?.instructions}",
                                                    color = Color(0XFF616161),
                                                    modifier = Modifier.padding(end = 58.dp),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    fontSize = 10.sp)
                                            }
                                        }
                                        Box(
                                            modifier = Modifier.align(Alignment.CenterEnd)) {
                                            Row(verticalAlignment = Alignment.CenterVertically,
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
                                                    .height(28.dp)) {
                                                Image(painter = painterResource(id = R.drawable.subtract),
                                                    contentDescription = "",
                                                    modifier = Modifier
                                                        .padding(top = 4.dp)
                                                        .clickable {
                                                            if ((qty ?: 0) > 1) {
                                                                qty = (qty ?: 0) - 1
                                                                val model = AddToCartRequest(
                                                                    getItemByCart?.data?.get(it)?.itemId.toString(),
                                                                    1,
                                                                    checkedItemIds.toList(),
                                                                    CommonUtils.CARTTYPE.MINUS.type,
                                                                    viewModel.cartTypeDeliveryTakeaway.value.toString()
                                                                )
                                                                CustomLoader.showLoader(context as Activity)
                                                                viewModel.addToCartApi(
                                                                    SharedPreference.get(context).accessToken,
                                                                    model
                                                                )
                                                            } else {
                                                                showCustomSheet = false
                                                                CustomLoader.showLoader(context as Activity)
                                                                viewModel.removeCartResponse(
                                                                    getItemByCart?.data?.get(it)?._id.toString(),
                                                                    "",
                                                                    SharedPreference.get(context).accessToken
                                                                )
                                                                if (cartData?.data?.items?.size == 1) {
                                                                    navController.popBackStack(
                                                                        "detail_food_screen",
                                                                        false
                                                                    )
                                                                }
                                                            }
                                                        })

                                                Text(qty.toString(),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                    color = Color(0XFF616161),
                                                    fontSize = 12.sp)

                                                Image(painter = painterResource(id = R.drawable.add),
                                                    contentDescription = "",
                                                    modifier = Modifier
                                                        .padding(top = 4.dp)
                                                        .clickable {
                                                            showToastC(context, "1")
                                                            qty = (qty ?: 0) + 1
                                                            CustomLoader.showLoader(
                                                                context as Activity
                                                            )
                                                            viewModel.addToCartApi(
                                                                SharedPreference.get(context).accessToken,
                                                                AddToCartRequest(
                                                                    getItemByCart?.data?.get(
                                                                        it
                                                                    )?.itemId.toString(),
                                                                    1,
                                                                    getItemByCart?.data?.get(
                                                                        it
                                                                    )?.customizeDetails?.map { it._id.toString() },
                                                                    CommonUtils.CARTTYPE.PLUS.type,
                                                                    viewModel.cartTypeDeliveryTakeaway.value.toString()
                                                                )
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
    }


    //old
    if (showBottomSheet) {
        var instruction by remember {
            mutableStateOf(
                cartData?.data?.items?.get(showbottomIndex)?.instructions ?: "")
        }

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
                    .height(600.dp)
                    .background(
                        Color.White, shape = RoundedCornerShape(
                            topStart = 19.dp, topEnd = 19.dp
                        )
                    )) {
                Column(modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(bottomScroll)) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        AsyncImage(
                            model = if (cartData?.data?.items?.get(showbottomIndex)?.itemDetails?.image.isNullOrEmpty()) R.drawable.bg_rectangle else cartData?.data?.items?.get(
                                showbottomIndex)?.itemDetails?.image,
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
                                .background(Color.Gray))
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(
                                    start = 22.dp, top = 16.dp, end = 16.dp, bottom = 16.dp
                                )) {
                            var dd: Int? = null
                            if (customResData?.data?.customizeItems?.size == 0) {
                                dd = R.drawable.cross_g
                            } else {
                                dd = R.drawable.cross_w
                            }
                            Image(
                                painter = painterResource(
                                    id = R.drawable.cross_g),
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

                    val checkedItems = remember { mutableStateMapOf<String, Boolean>() }
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(bottom = 10.dp)) {
                        item {
                            Column(
                                modifier = Modifier.padding(
                                    horizontal = 16.dp)) {
                                Spacer(
                                    modifier = Modifier.height(
                                        8.dp))

                                Text(
                                    text = "${customResData?.data?.name}",
                                    fontSize = 16.sp,
                                    color = Color(
                                        0xFF333333),
                                    fontFamily = FontFamily(
                                        Font(
                                            R.font.montserrat_bold)),
                                    modifier = Modifier.padding(
                                        bottom = 8.dp))

                                var cal = customResData?.data?.nutrition?.calories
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
                                        Font(R.font.montserrat_medium)))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "KD ${customResData?.data?.price}",
                                    fontSize = 16.sp,
                                    color = Color(
                                        0xFF333333),
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_bold)))
                                Spacer(
                                    modifier = Modifier.height(
                                        10.dp))
                                Text(
                                    text = "${customResData?.data?.description}",
                                    fontSize = 12.sp,
                                    color = Color(
                                        0xFF9D9D9D),
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_regular)),
                                    modifier = Modifier.padding(
                                        bottom = 8.dp))

                                Spacer(
                                    modifier = Modifier.height(
                                        10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(
                                        12.dp)) {
                                    Text(
                                        text = "#1 Most Liked",
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(
                                            Font(R.font.montserrat_semibold)),
                                        color = Color(
                                            0xFF1D815D))
                                    Text(
                                        text = "|", fontSize = 12.sp, fontFamily = FontFamily(
                                            Font(R.font.montserrat_regular)), color = Color(
                                            0xFF333333))
                                    Row {
                                        Icon(
                                            painter = painterResource(
                                                id = R.drawable.like),
                                            contentDescription = null,
                                            tint = Color(
                                                0xFF000000),
                                            modifier = Modifier.size(
                                                12.dp))
                                        Spacer(
                                            modifier = Modifier.width(
                                                6.dp))
                                        Text(
                                            text = "100% (67)",
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(
                                                Font(
                                                    R.font.montserrat_regular)),
                                            color = Color(
                                                0xFF333333))
                                    }
                                }

                                Spacer(
                                    modifier = Modifier.height(
                                        10.dp))
                                Divider(
                                    color = Color(0xFFF6F6F6),
                                    thickness = 6.dp,
                                    modifier = Modifier.fillMaxWidth())
                                Spacer(
                                    Modifier.height(
                                        10.dp))
                            }
                        }

                        if ((customResData?.data?.customizeItems?.size ?: 0) > 0) {
                            item {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp)) {
                                    Text(
                                        text = "Customizations",
                                        fontSize = 16.sp,
                                        color = Color(
                                            0xFF333333),
                                        fontFamily = FontFamily(
                                            Font(
                                                R.font.montserrat_semibold)),
                                        modifier = Modifier.padding(bottom = 8.dp))
                                }
                            }

                            val selectedItemIds =
                                cartData?.data?.items?.get(showbottomIndex)?.customizeDetails?.map { it._id }

                            items(customResData?.data?.customizeItems?.size ?: 0) { index ->
                                val item = customResData?.data?.customizeItems?.get(index)
                                val isChecked =
                                    checkedItems[item.toString()] ?: selectedItemIds?.contains(item?._id) == true
                                if (isChecked && item?._id != null && !checkedItemIds.contains(item._id.toString())) {
                                    checkedItemIds.add(item._id.toString())
                                }

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp)) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(end = 16.dp),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        androidx.compose.material3.Checkbox(
                                            checked = isChecked, onCheckedChange = { isChecked ->
                                                checkedItems[item.toString()] = isChecked
                                                if (isChecked) {
                                                    item?._id?.let {
                                                        if (!checkedItemIds.contains(it.toString())) {
                                                            checkedItemIds.add(it.toString())
                                                        }
                                                    }
                                                } else {
                                                    item?._id?.let {
                                                        checkedItemIds.remove(it.toString())
                                                    }
                                                }
                                            }, colors = CheckboxDefaults.colors(
                                                checkedColor = Color(0xFF33BD8C),
                                                uncheckedColor = Color(0XFF9B9E9F),
                                                checkmarkColor = Color.White))

                                        Text(
                                            text = "${item?.name}",
                                            color = Color(0xFF333333),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)))

                                        Spacer(modifier = Modifier.weight(1f))

                                        Text(
                                            text = "KD ${item?.price}",
                                            color = Color(0xFF333333),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                    }

                                    Divider(
                                        color = Color(0xFFF6F6F6), thickness = 1.dp)
                                }
                            }
                        }
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)) {

                                Spacer(
                                    modifier = Modifier.height(
                                        6.dp))

                                Text(
                                    text = "Add Instruction",
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    color = Color(0xFF333333))
                                Spacer(modifier = Modifier.height(6.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            Color(0xFFF6F6F6), shape = RoundedCornerShape(8.dp)
                                        )) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        /*if (!instructionValue.equals("")) {
                                            instruction = instruction
                                        } else instruction = ""*/
                                        TextField(
                                            value = instruction,
                                            onValueChange = { newInstruction ->
                                                instruction = newInstruction
                                                instructionValue = newInstruction
                                            },
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(100.dp),
                                            textStyle = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                color = Color.Black),
                                            shape = RoundedCornerShape(8.dp),
                                            placeholder = {
                                                Text(
                                                    text = "Add Instruction",
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    color = Color(0xFFAEAEAE))
                                            },
                                            keyboardOptions = KeyboardOptions.Default.copy(
                                                imeAction = ImeAction.Done),
                                            colors = TextFieldDefaults.colors(
                                                focusedContainerColor = Color.Transparent,
                                                unfocusedContainerColor = Color.Transparent,
                                                focusedIndicatorColor = Color.Transparent,
                                                unfocusedIndicatorColor = Color.Transparent,
                                                cursorColor = Color.Black))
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
                                elevation = 6.dp, shape = RectangleShape, clip = false
                            ))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFFFFFF))
                            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 0.dp)
                            .align(Alignment.CenterHorizontally)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(),
                            verticalAlignment = Alignment.CenterVertically) {

                            androidx.compose.material3.Button(
                                onClick = {
                                    Log.d("TAG", "CartScreen:hhgh ${checkedItemIds.toList()}")
                                    val cartId = cartData?.data?._id.toString()
                                    val itemId =
                                        cartData?.data?.items?.get(showbottomIndex)?.itemId.toString()
                                    val custmoziseId =
                                        cartData?.data?.items?.get(showbottomIndex)?._id.toString()
                                    val instr = instructionValue
                                    Log.d("TAG", "CartScreen: $cartId,$itemId,${checkedItemIds.toList()},$instr")
                                    val model = UpdateCartItemsRequest(
                                        cartId,
                                        custmoziseId,
                                        checkedItemIds.toList(),
                                        instr,
                                        itemId)
                                    viewModel.updateItemApi(
                                        SharedPreference.get(context).accessToken,
                                        model)

                                }, modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),

                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                    containerColor = Color(
                                        0XFF33BD8C))) {
                                Text(
                                    text = stringResource(R.string.add_to_cart),
                                    fontFamily = FontFamily(
                                        Font(
                                            R.font.montserrat_medium)),
                                    fontSize = 14.sp,
                                    color = Color.White)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(30.dp))
                }
            }
        }
    }
}

@Composable
fun CheckWorkingDays(workingDays: List<String?>): Boolean {
    val customFontFamily = FontFamily(Font(R.font.montserrat_semibold))
    val customTextStyle = TextStyle(fontFamily = customFontFamily,
        fontSize = 16.sp,
        color = Color.Green)
    val currentDay = LocalDate.now()
        .dayOfWeek
        .toString()
        .lowercase(Locale.getDefault())
        .replaceFirstChar { it.uppercaseChar() }

    return workingDays.contains(currentDay)
}


@SuppressLint("MissingInflatedId")
fun showAvailablityCart(context: Context, viewModel: M1ViewModel) {
    val dialog = android.app.AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.availability_popup, null)
    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
    }.show()
}
