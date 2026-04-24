package com.fluper.curve_user_android.ui.m7

import android.app.Activity
import android.content.Intent
import android.util.Log
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.AddToCartRequest
import com.fluper.curve_user_android.request.SupplementAddToCartRequest
import com.fluper.curve_user_android.request.UpdateCartItemsRequest
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.getAmount
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.github.fengdai.compose.pulltorefresh.PullToRefresh
import com.github.fengdai.compose.pulltorefresh.rememberPullToRefreshState
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.ui.unit.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplementsCartScreen(viewModel: SupplementsViewModel, context: Activity, navController: NavHostController,foodViewModel: M1ViewModel) {
    //val cartData by viewModel.responseGetCartByRes.observeAsState()
    val cartData  by viewModel.supplementCartScreenResponse.observeAsState()
    val recommendedListData by viewModel.supplementSuggesstionListResponse.observeAsState()
    val addToCartResponse by viewModel.supplementAddToCartResponse.observeAsState()
    val removeSingleQuantityResponse  by viewModel.removeBundleSingleQuantityResponse.observeAsState()

    if(removeSingleQuantityResponse?.success==true){
        removeSingleQuantityResponse?.success=false
        viewModel.supplementCartScreen(SharedPreference.get(context).accessToken,(context as OrderFoodActivity).supplementCartId)
        viewModel.supplementSuggestionList(SharedPreference.get(context).accessToken,(context as OrderFoodActivity).selectedIdSupplement, SharedPreference.get(context).userID)
    }

    if(addToCartResponse?.success==true){
        addToCartResponse?.success=false
        viewModel.supplementCartScreen(SharedPreference.get(context).accessToken,(context as OrderFoodActivity).supplementCartId)
        viewModel.supplementSuggestionList(SharedPreference.get(context).accessToken,(context as OrderFoodActivity).selectedIdSupplement, SharedPreference.get(context).userID)
    }

    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(activity = context)
        viewModel.supplementCartScreen(SharedPreference.get(context).accessToken,(context as OrderFoodActivity).supplementCartId)
        viewModel.supplementSuggestionList(SharedPreference.get(context).accessToken,(context as OrderFoodActivity).selectedIdSupplement, SharedPreference.get(context).userID)
    }

    var refreshing by remember { mutableStateOf(false) }
    LaunchedEffect(refreshing) {
        if (refreshing) {
            refreshing = false
        }
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))
        .padding(top = 40.dp)) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White))
        {
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color(0xFFF7F7F7)))
            {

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

                    Row(modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text(text = stringResource(R.string.cart),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            val scroll = rememberScrollState()

            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {

                PullToRefresh(state = rememberPullToRefreshState(isRefreshing = refreshing),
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
                        .padding(bottom = 70.dp)) {

                        Column(
                            modifier = Modifier
                                .padding(horizontal = 30.dp, vertical = 5.dp)
                                .fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween) {

                                Text(
                                    text = cartData?.data?.supplementSeller?.name.toString(),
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
                                        .padding(
                                            start = 10.dp, end = 10.dp, top = 7.dp, bottom = 7.dp
                                        )
                                        .clickable {
                                            (context as OrderFoodActivity).supplementPackageId =
                                                cartData?.data?.supplementSeller?._id.toString()
                                            (context as OrderFoodActivity).selectedIdSupplement =
                                                cartData?.data?.supplementSeller?._id.toString()
                                            navController.navigate("supplements_detail_screen")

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
                                .heightIn(max = 2000.dp)) {
                                items(cartData?.data?.supplements?.size ?: 0) { index ->
                                    var cartDataShow = cartData?.data?.supplements?.get(index)
                                    Row(
                                        modifier = Modifier
                                            .padding(top = 12.dp)
                                            .fillMaxWidth()
                                            .height(100.dp)
                                            .background(
                                                color = Color(0xFFF6F6F6),
                                                shape = RoundedCornerShape(8.dp)
                                            ),
                                        verticalAlignment = Alignment.CenterVertically)
                                    {

                                        if (cartDataShow?.data?.images?.size ?: 0 > 0) {
                                            AsyncImage(
                                                model = if (cartDataShow?.data?.images?.get(0).isNullOrEmpty()) R.drawable.supplement else cartDataShow?.data?.images?.get(
                                                    0),
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .padding(start = 8.dp)
                                                    .height(72.dp)
                                                    .width(72.dp)
                                                    .clip(RoundedCornerShape(12.dp)),
                                                contentScale = ContentScale.Crop)
                                        } else {
                                            AsyncImage(
                                                model = R.drawable.supplement,
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .padding(start = 8.dp)
                                                    .height(72.dp)
                                                    .width(72.dp)
                                                    .clip(RoundedCornerShape(12.dp)),
                                                contentScale = ContentScale.Crop)
                                        }

                                        Column(modifier = Modifier
                                            .clickable {}
                                            .padding(start = 12.dp)
                                            .weight(1f)) {
                                            Text(
                                                text = cartDataShow?.data?.name ?: "",
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0xFF333333))


                                            Text(
                                                text = "${cartDataShow?.data?.stock?.size ?: ""} Kg",
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                color = Color(0xFF616161))

                                            Row {
                                                Text(
                                                    text = "KD ${cartDataShow?.data?.stock?.sellingPrice}",
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                    color = Color(0xFF9D9D9D))
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Box(contentAlignment = Alignment.Center) {
                                                    Text(
                                                        text = "KD ${cartDataShow?.data?.stock?.mrp}",
                                                        style = TextStyle(
                                                            color = Color(0xFF999999),
                                                            fontSize = 10.sp,
                                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                        modifier = Modifier.padding(top = 0.dp))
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

//                                Spacer(modifier = Modifier.weight(1f))
                                        /*************display add cart customization sheet***************/

                                        val items = listOf(
                                            "Extra Gravy" to "KD 10",
                                            "Cheese" to "KD 8",
                                            "Raita" to "KD 20")

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.border(
                                                width = 1.dp,
                                                color = Color(0xFFF5F5F5),
                                                shape = RoundedCornerShape(8.dp))) {

                                            Image(painter = painterResource(id = R.drawable.subtract),
                                                contentDescription = "subtract",
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .size(32.dp)
                                                    .clickable {
                                                        if (cartDataShow?.quantity?.toInt() ?: 0 > 1) {
                                                            val modelData =
                                                                SupplementAddToCartRequest(
                                                                    viewModel.deliveryOption,
                                                                    cartDataShow?.itemId ?: "",
                                                                    1,
                                                                    cartDataShow?.data?.stock?._id.toString(),
                                                                    2,
                                                                    "",
                                                                    "supplement"
                                                                )
                                                            viewModel.supplementAddToCart(
                                                                SharedPreference.get(context).accessToken,
                                                                modelData
                                                            )
                                                        } else {
                                                            viewModel.removeBundleSingleQuantity(
                                                                SharedPreference.get(context).accessToken,
                                                                cartDataShow?._id.toString() ?: "",
                                                                "supplement"
                                                            )

                                                            if (cartData?.data?.supplements?.size == 1) {
                                                                (context as OrderFoodActivity).supplementPackageId =
                                                                    cartData?.data?.supplementSeller?._id.toString()
                                                                (context as OrderFoodActivity).selectedIdSupplement =
                                                                    cartData?.data?.supplementSeller?._id.toString()
                                                                navController.popBackStack(
                                                                    "supplements_detail_screen",
                                                                    false
                                                                )
                                                            }
                                                        }
                                                    })

                                            Text(
                                                text = cartDataShow?.quantity.toString() ?: "0",
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0xFF333333),
                                                modifier = Modifier)

                                            Image(painter = painterResource(id = R.drawable.add),
                                                contentDescription = "add",
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .size(32.dp)
                                                    .clickable {
                                                        val modelData = SupplementAddToCartRequest(
                                                            viewModel.deliveryOption,
                                                            cartDataShow?.itemId ?: "",
                                                            1,
                                                            cartDataShow?.data?.stock?._id.toString(),
                                                            1,
                                                            "",
                                                            "supplement"
                                                        )
                                                        viewModel.supplementAddToCart(
                                                            SharedPreference.get(
                                                                context
                                                            ).accessToken, modelData
                                                        )
                                                    })
                                        }

                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            LazyColumn(modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 2000.dp)) {
                                items(cartData?.data?.bundles?.size ?: 0) { index ->
                                    var cartDataShow = cartData?.data?.bundles?.get(index)
                                    Row(
                                        modifier = Modifier
                                            .padding(top = 12.dp)
                                            .fillMaxWidth()
                                            .height(100.dp)
                                            .background(
                                                color = Color(0xFFF6F6F6),
                                                shape = RoundedCornerShape(8.dp)
                                            ),
                                        verticalAlignment = Alignment.CenterVertically)
                                    {

                                        AsyncImage(model = R.drawable.supplement,
                                            contentDescription = null,
                                            modifier = Modifier
                                                .padding(start = 8.dp)
                                                .height(72.dp)
                                                .width(72.dp)
                                                .clip(RoundedCornerShape(12.dp)),
                                            contentScale = ContentScale.Crop)

                                        Column(modifier = Modifier
                                            .clickable {}
                                            .padding(start = 12.dp)
                                            .weight(1f)) {
                                            Text(
                                                text = cartDataShow?.data?.name ?: "",
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0xFF333333))

                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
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
                                                        color = Color(0xFF8F8F8F),
                                                        fontSize = 10.sp,
                                                        fontFamily = FontFamily(
                                                            Font(R.font.montserrat_regular))))

                                                Text(
                                                    modifier = Modifier.clickable {},
                                                    text = cartDataShow?.data?.products?.size.toString()
                                                        ?: "0",
                                                    style = TextStyle(
                                                        color = Color(0xFF333333),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(
                                                            Font(R.font.montserrat_semibold))))

                                            }
                                            Text(
                                                text = "KD ${cartDataShow?.amount?.toString()}",
                                                style = TextStyle(
                                                    color = Color(0xFF999999),
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                modifier = Modifier)

                                        }

//                                Spacer(modifier = Modifier.weight(1f))
                                        /*************display add cart customization sheet***************/

                                        val items = listOf(
                                            "Extra Gravy" to "KD 10",
                                            "Cheese" to "KD 8",
                                            "Raita" to "KD 20")

                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.border(
                                                width = 1.dp,
                                                color = Color(0xFFF5F5F5),
                                                shape = RoundedCornerShape(8.dp))) {

                                            Image(painter = painterResource(id = R.drawable.subtract),
                                                contentDescription = "subtract",
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .size(32.dp)
                                                    .clickable {
                                                        if (cartDataShow?.quantity?.toInt() ?: 0 > 1) {
                                                            val modelData =
                                                                SupplementAddToCartRequest(
                                                                    viewModel.deliveryOption,
                                                                    "",
                                                                    1,
                                                                    "",
                                                                    2,
                                                                    cartDataShow?.data?._id.toString(),
                                                                    "bundle"
                                                                )
                                                            viewModel.supplementAddToCart(
                                                                SharedPreference.get(context).accessToken,
                                                                modelData
                                                            )
                                                        } else {
                                                            viewModel.removeBundleSingleQuantity(
                                                                SharedPreference.get(context).accessToken,
                                                                cartDataShow?._id.toString() ?: "",
                                                                "bundle"
                                                            )

                                                            if (cartData?.data?.bundles?.size == 1 && cartData?.data?.supplements?.size == 0) {
                                                                (context as OrderFoodActivity).supplementPackageId =
                                                                    cartData?.data?.supplementSeller?._id.toString()
                                                                (context as OrderFoodActivity).selectedIdSupplement =
                                                                    cartData?.data?.supplementSeller?._id.toString()
                                                                navController.popBackStack(
                                                                    "supplements_detail_screen",
                                                                    false
                                                                )
                                                            }
                                                        }
                                                    })

                                            Text(
                                                text = cartDataShow?.quantity.toString() ?: "0",
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0xFF333333),
                                                modifier = Modifier)

                                            Image(painter = painterResource(id = R.drawable.add),
                                                contentDescription = "add",
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .size(32.dp)
                                                    .clickable {
                                                        if (SharedPreference.get(context).isLogin) {
                                                            val modelData =
                                                                SupplementAddToCartRequest(
                                                                    viewModel.deliveryOption,
                                                                    "",
                                                                    1,
                                                                    "",
                                                                    1,
                                                                    cartDataShow?.data?._id.toString(),
                                                                    "bundle"
                                                                )
                                                            viewModel.supplementAddToCart(
                                                                SharedPreference.get(context).accessToken,
                                                                modelData
                                                            )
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
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))
                        /********message instrcution**********/

                        if (recommendedListData?.data?.size ?: 0 > 0) {
                            Divider(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .height(4.dp)
                                    .background(color = Color(0xFFF6F6F6)))
                            Spacer(modifier = Modifier.height(20.dp))
                            Column(modifier = Modifier
                                .padding(start = 30.dp)
                                .fillMaxWidth()) {

                                Text(
                                    text = stringResource(R.string.you_must_try),
                                    fontSize = 14.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                    color = Color(0xFF333333))

                                Spacer(modifier = Modifier.height(10.dp))
                                LazyRow(
                                    modifier = Modifier
                                        .padding(end = 8.dp)
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(recommendedListData?.data?.size ?: 0) { index ->
                                        val recommedData = recommendedListData?.data?.get(index)/*var qty by remember { mutableStateOf(recommedData?.quantity) }
                                    qty = recommedData?.quantity*/
                                        Column(
                                            modifier = Modifier
                                                .width(130.dp)
                                                .height(210.dp)
                                                .background(
                                                    color = Color.White, shape = RoundedCornerShape(
                                                        topStart = 10.dp, topEnd = 10.dp
                                                    )
                                                )) {

                                            Box(modifier = Modifier
                                                .fillMaxWidth()
                                                .height(160.dp)
                                                .clipToBounds()
                                                .clickable {

                                                }) {

                                                if (recommedData?.images?.size ?: 0 > 0) {
                                                    AsyncImage(
                                                        model = if (recommedData?.images?.get(0)
                                                                .isNullOrEmpty()) R.drawable.bg_rectangle else recommedData?.images?.get(
                                                            0),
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
                                                            ))
                                                } else {
                                                    AsyncImage(
                                                        model = R.drawable.supplement,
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
                                                            ))
                                                }

                                                if ((0 ?: 0) > 0) {
                                                    Box(
                                                        modifier = Modifier
                                                            .align(Alignment.BottomEnd)
                                                            .padding(end = 9.dp, bottom = 12.dp)
                                                            .offset(y = 6.dp)) {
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
                                                                        /*getItemByCart?.data?.clear()
                                                                    viewModel.youMustTryData.value =
                                                                        recommedData
                                                                    viewModel.httpGetItemByCart(
                                                                        SharedPreference.get(context).accessToken,
                                                                        recommedData?._id.toString(),
                                                                        "")
                                                                    showCustomSheet = true
                                                                    qty = recommedData?.quantity*/
                                                                    })


                                                            Text(
                                                                text = "1",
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
                                                                        /*checkedItemIds.clear()
                                                                    viewModel.youMustTryData.value =
                                                                        recommedData
                                                                    if (SharedPreference.get(context).isLogin) {
                                                                        viewModel.youMustTryData.value =
                                                                            recommedData
                                                                        CustomLoader.showLoader(
                                                                            context as Activity)
                                                                        viewModel.getRestaurantsCustomizationsItemsApi(
                                                                            recommedData?._id.toString())
                                                                        checkedItemIds.clear()
                                                                        showBottomSheetR = true
                                                                    } else {
                                                                        NumberLoginActivity.moveToRes =
                                                                            true
                                                                        val intent = Intent(
                                                                            context,
                                                                            NumberLoginActivity::class.java)
                                                                        context.startActivity(intent)
                                                                    }*/
                                                                    })
                                                        }
                                                    }
                                                } else {
                                                    Image(painter = painterResource(id = R.drawable.add_cart),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .align(Alignment.BottomEnd)
                                                            .size(32.dp)
                                                            .padding(bottom = 9.dp, end = 12.dp)
                                                            .offset(y = 4.dp)
                                                            .clickable {
                                                                if (SharedPreference.get(context).isLogin) {
                                                                    val modelData =
                                                                        SupplementAddToCartRequest(
                                                                            viewModel.deliveryOption,
                                                                            recommedData?._id ?: "",
                                                                            1,
                                                                            recommedData?.stock?.get(
                                                                                0
                                                                            )?._id.toString(),
                                                                            1,
                                                                            "",
                                                                            "supplement"
                                                                        )
                                                                    viewModel.supplementAddToCart(
                                                                        SharedPreference.get(context).accessToken,
                                                                        modelData
                                                                    )
                                                                } else {
                                                                    NumberLoginActivity.moveToRes =
                                                                        true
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
                                                    .padding(start = 8.dp)
                                                    .background(color = Color.White)) {
                                                Spacer(modifier = Modifier.height(10.dp))
                                                Text(
                                                    text = recommedData?.name ?: "",
                                                    style = TextStyle(
                                                        color = Color(0xFF333333),
                                                        fontSize = 12.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                                Spacer(modifier = Modifier.height(4.dp))
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(top = 4.dp),
                                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                                    verticalAlignment = Alignment.CenterVertically) {

                                                    Text(
                                                        text = "${recommedData?.stock?.get(0)?.size} Kg",
                                                        style = TextStyle(
                                                            color = Color(0xFF9D9D9D),
                                                            fontSize = 10.sp),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                        modifier = Modifier.padding())

                                                    Text(
                                                        text = "|",
                                                        style = TextStyle(
                                                            color = Color(0xFFECECEC),
                                                            fontSize = 10.sp,
                                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                        modifier = Modifier)

                                                    Text(
                                                        text = "KD ${recommedData?.stock?.get(0)?.sellingPrice}",
                                                        style = TextStyle(
                                                            color = Color(0xFF333333),
                                                            fontSize = 10.sp,
                                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                        modifier = Modifier)

                                                    Box(contentAlignment = Alignment.Center) {
                                                        Text(
                                                            text = "KD ${recommedData?.stock?.get(0)?.mrp}",
                                                            style = TextStyle(
                                                                color = Color(0xFF999999),
                                                                fontSize = 8.sp,
                                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                            modifier = Modifier)
                                                        Canvas(modifier = Modifier.matchParentSize()) {
                                                            val textWidth = size.width
                                                            val textHeight = size.height
                                                            drawLine(
                                                                color = Color(0xFF999999),
                                                                start = Offset(0f, textHeight / 2),
                                                                end = Offset(
                                                                    textWidth,
                                                                    textHeight / 2),
                                                                strokeWidth = 1.dp.toPx())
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


//                Spacer(modifier = Modifier.weight(1f))

                /*****************Bottom part********************/

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFFFFF))
                        .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom =  max(
                            WindowInsets.navigationBars
                                .asPaddingValues()
                                .calculateBottomPadding(),
                            16.dp
                        ),)
                        .align(Alignment.BottomCenter)) {



                    Divider(
                        color = Color(0xFFF6F6F6),
                        thickness = 3.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(
                                elevation = 4.dp, shape = RectangleShape, clip = false
                            ))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                top = 10.dp,
                            ),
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
                                 foodViewModel.totalCartRastuarntAmount.value = cartData?.data?.totalAmount.toString()
                                Text(
                                    text = "KD ${cartData?.data?.totalAmount}",
                                    color = Color(0xFF051117),
                                    fontSize = 16.sp,
                                    textAlign = TextAlign.Center,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                              /*  Image(
                                    painter = painterResource(id = R.drawable.i),
                                    contentDescription = "eye_icon",
                                    modifier = Modifier.size(14.dp))*/
                            }

                        }
                        Spacer(modifier = Modifier.weight(1f))

                        val scope = rememberCoroutineScope()

                        androidx.compose.material3.Button(
                            onClick = {
                                navController.navigate("supplements_checkout_screen")
                            },
                            modifier = Modifier
                                .width(160.dp)
                                .height(50.dp), // Adjust height as needed
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = Color(0XFF33BD8C))) {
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
    }
}

