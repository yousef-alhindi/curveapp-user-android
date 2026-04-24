package com.fluper.curve_user_android.ui.m7

import android.app.Activity
import android.os.Build
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.TabRowDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.AddToCartRequest
import com.fluper.curve_user_android.request.SupplementAddToCartRequest
import com.fluper.curve_user_android.ui.AnimatedShimmerDetail
import com.fluper.curve_user_android.ui.dialog.CommonUtils
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.getAmount
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplementProductDetailScreen(context: Activity,
                                  navController: NavHostController,
                                  supplementsViewModel: SupplementsViewModel) {

    val scrollState = rememberScrollState()
    var isRefreshing by remember { mutableStateOf(false) }
    var refreshStatus by remember { mutableStateOf(false) }
    val scrollOffset = with(LocalDensity.current) { 190.dp.toPx() }
    val selectedIndex = remember { mutableStateOf(-1) }
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    var selectedId = if (context is OrderFoodActivity) (context as OrderFoodActivity).selectedIdSupplement else (context as RastaurantBannerOfferScreen).selectedId
    val selectedCartResponse  by supplementsViewModel.supplementSelectedCartResponse.observeAsState()
    val addToCartResponse by supplementsViewModel.supplementAddToCartResponse.observeAsState()


    if(addToCartResponse?.success==true){
        addToCartResponse?.success=false
        supplementsViewModel.getSupplementProductDetail(SharedPreference.get(context).accessToken,supplementsViewModel.suppProductId)
        supplementsViewModel.supplementSelectedCart(SharedPreference.get(context).accessToken,selectedId)
    }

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

    val suppProductDetailData by supplementsViewModel.supplementProductDetailResponse.observeAsState()

    LaunchedEffect(key1 = Unit) {
        supplementsViewModel.getSupplementProductDetail(SharedPreference.get(context).accessToken,supplementsViewModel.suppProductId)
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

            val isLoading =  suppProductDetailData?.data == null
            if (isLoading) {
                Column {
                    repeat(5) {
                        AnimatedShimmerDetail()
                    }
                }
            } else {
                Box(modifier = Modifier
                    .zIndex(2f)
                    .padding(bottom = 10.dp, top = 12.dp)
                    .fillMaxWidth()
                    .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent))
                {
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween)
                    {
                        Box(modifier = Modifier
                            .padding(top = 10.dp)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) { backDispatcher?.onBackPressed() }
                            .clip(CircleShape)
                            .background(Color(0xFF333333).copy(alpha = 0.3f))
                            .padding(8.dp)) {

                            Image(
                                painter = painterResource(id = R.drawable.back),
                                contentDescription = "Back Button",
                                modifier = Modifier.size(18.dp))
                        }

                        Text(
                            text = "",
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 10.dp),
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }

                Column(modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White)) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Column(modifier = Modifier.verticalScroll(scrollState))
                        {
                            Box(modifier = Modifier
                                .zIndex(2f)
                                .padding(bottom = 10.dp)
                                .fillMaxWidth()
                                .background(color = if (scrollState.value > scrollOffset) Color.White else Color.Transparent))
                            {
                                if(suppProductDetailData?.data?.images?.size?:0>0) {
                                    AsyncImage(
                                        model = if (suppProductDetailData?.data?.images?.get(0).isNullOrEmpty()) R.drawable.supplement else suppProductDetailData?.data?.images?.get(0),
                                        contentDescription = null,
                                        contentScale = ContentScale.FillBounds,
                                        modifier = Modifier
                                            .height(250.dp)
                                            .fillMaxWidth()
                                            .background(color = Color(0xFFD5D0D0)))
                                }else{
                                    AsyncImage(
                                        model =R.drawable.supplement,
                                        contentDescription = null,
                                        contentScale = ContentScale.FillBounds,
                                        modifier = Modifier
                                            .height(250.dp)
                                            .fillMaxWidth()
                                            .background(color = Color(0xFFD5D0D0)))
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
                                    text = suppProductDetailData?.data?.brandName?:"",
                                    color = Color(0xFF000000),
                                    modifier = Modifier
                                        .background(
                                            color = Color(0xFFEEEEEE),
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                        .padding(10.dp),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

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
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = suppProductDetailData?.data?.name?:"",
                                color = Color(0xFF333333),
                                fontSize = 16.sp,
                                modifier = Modifier.padding(start = 20.dp, top = 8.dp),
                                textAlign = TextAlign.Center,
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                            Text(text = suppProductDetailData?.data?.description?:"",
                                color = Color(0xFF9D9D9D),
                                fontSize = 12.sp,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(start = 20.dp, top = 12.dp, end = 20.dp),
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                            if(supplementsViewModel.selectedSupplementRoute.value.equals("supplementBundle")){
                                Text(
                                    text = "Quantity: ${supplementsViewModel?.selectedQuantityThrughBundle.toString()} Kg",
                                    color = Color(0xFF9D9D9D),
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(start = 20.dp, top = 12.dp),
                                    textAlign = TextAlign.Center,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                            }else{
                                Text(
                                    text = stringResource(R.string.select_quantity),
                                    color = Color(0xFF333333),
                                    fontSize = 16.sp,
                                    modifier = Modifier.padding(start = 20.dp, top = 12.dp),
                                    textAlign = TextAlign.Center,
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            if(!supplementsViewModel.selectedSupplementRoute.value.equals("supplementBundle")) {
                                LazyRow(modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 20.dp, top = 10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(suppProductDetailData?.data?.stock?.size ?: 0) { index ->
                                        val suppProductData = suppProductDetailData?.data?.stock?.get(index)

                                        Column(modifier = Modifier
                                            .size(
                                                width = 60.dp, height = 42.dp
                                            )
                                            .background(
                                                color = if (selectedIndex.value == index) Color(
                                                    0xFFF5FFFB
                                                )
                                                else Color(0xFFEEEEEE),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .border(
                                                width = 1.dp,
                                                color = if (selectedIndex.value == index) Color(
                                                    0xFF33BD8C
                                                ) else Color(0xFF333333),
                                                shape = RoundedCornerShape(8.dp)
                                            )

                                            .clickable {
                                                selectedIndex.value = index
                                                if ((suppProductDetailData?.data?.stock?.get(
                                                        selectedIndex.value
                                                    )?.addedQuantity ?: 0) > 0
                                                ) {
                                                    supplementsViewModel.showAddItem.value = false
                                                } else {
                                                    supplementsViewModel.showAddItem.value = true
                                                }
                                            }
                                            .padding(6.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center) {

                                            Text(
                                                text = "${suppProductData?.size} Kg",
                                                color = if (selectedIndex.value == index) Color(
                                                    0xFF33BD8C) else Color.Black,
                                                fontSize = 11.sp,
                                                textAlign = TextAlign.Center,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                            Text(
                                                text = "KD ${suppProductData?.sellingPrice}",
                                                color = if (selectedIndex.value == index) Color(
                                                    0xFF33BD8C) else Color(0xFF333333),
                                                fontSize = 12.sp,
                                                textAlign = TextAlign.Center,
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                        }
                                    }
                                }
                            }

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 10.dp)
                                    .background(
                                        color = Color(0xFFF8F8F8),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .padding(8.dp), )
                            {

                                Text(
                                    text = stringResource(R.string.supplement_type),
                                    color = Color(0xFF333333),
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(start = 10.dp, top = 8.dp),
                                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(modifier = Modifier.padding(start = 10.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.weight_gain),
                                        contentDescription = null,
                                        modifier = Modifier.size(35.dp))

                                    Text(
                                        text = stringResource(R.string.weight_gain),
                                        color = Color(0xFF333333),
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(start = 10.dp, top = 8.dp),
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                    Spacer(modifier = Modifier.weight(1f))
                                    Image(
                                        painter = painterResource(id = R.drawable.weight_loss),
                                        contentDescription = null,
                                        modifier = Modifier.size(35.dp))

                                    Text(
                                        text = stringResource(R.string.weight_loss),
                                        color = Color(0xFF333333),
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(
                                            start = 10.dp,
                                            top = 8.dp,
                                            end = 10.dp),
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                                }
                            }

                            Text(
                                text = stringResource(R.string.rating),
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                modifier = Modifier.padding(
                                    start = 20.dp,
                                    top = 8.dp,
                                    end = 10.dp),
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                            Spacer(modifier = Modifier.height(8.dp))

                                LazyColumn(modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 2000.dp))
                                {
                                    items(suppProductDetailData?.data?.reviews?.size?:0){index->
                                        val reviewList = suppProductDetailData?.data?.reviews?.get(index)
                                        Column(modifier = Modifier
                                            .background(color = Color.White)
                                            .fillMaxWidth()
                                            .padding(
                                                start = 30.dp, top = 10.dp, end = 20.dp
                                            )) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding()) {

                                                if(reviewList?.userId?.profileImage?.isNullOrEmpty() == true) {
                                                    AsyncImage(model = if(reviewList?.userId?.profileImage.isNullOrEmpty()) reviewList?.userId?.profileImage else R.drawable.banner_percent,
                                                        placeholder = painterResource(id = R.drawable.place_holder),
                                                        contentDescription = "Image",
                                                        contentScale = ContentScale.Crop,
                                                        modifier = Modifier
                                                            .size(37.dp)
                                                            .clip(CircleShape)
                                                            .background(
                                                                color = Color.White,
                                                                shape = CircleShape
                                                            ))
                                                }else{
                                                    AsyncImage(model = R.drawable.banner_percent,
                                                        placeholder = painterResource(id = R.drawable.place_holder),
                                                        contentDescription = "Image",
                                                        contentScale = ContentScale.Crop,
                                                        modifier = Modifier
                                                            .size(37.dp)
                                                            .clip(CircleShape)
                                                            .background(
                                                                color = Color.White,
                                                                shape = CircleShape
                                                            ))
                                                }

                                                Spacer(modifier = Modifier.width(8.dp))

                                                Column(modifier = Modifier.align(Alignment.CenterVertically),
                                                    verticalArrangement = Arrangement.spacedBy(4.dp)) {

                                                    var rating2 by remember { mutableStateOf(reviewList?.rating?:0) }
                                                    Text(text = reviewList?.userId?.fullName?:"",
                                                        style = TextStyle(
                                                            fontSize = 12.sp,
                                                            color = Color(0xFF051117),
                                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

                                                    if(rating2>0) {
                                                        Row(
                                                            horizontalArrangement = Arrangement.Start,
                                                            modifier = Modifier) {
                                                            for (i in 1..5) {
                                                                Image(
                                                                    painter = painterResource(id = if (i <= rating2) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                                                    contentDescription = "rating star",
                                                                    modifier = Modifier.size(15.dp))
                                                                Spacer(modifier = Modifier.width(6.dp))
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            Text(
                                                text = reviewList?.review?:"",
                                                color = Color(0xFF9D9D9D),
                                                fontSize = 12.sp,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.padding(
                                                    top = 8.dp,
                                                    end = 20.dp),
                                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))


                                            Divider(thickness = 1.dp,
                                                color = Color(0xFFF9F9F9),
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(top = 8.dp, bottom = 8.dp))
                                        }
                                }
                            }
                        }

                        if(!supplementsViewModel.selectedSupplementRoute.value.equals("supplementBundle")){
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter))
                        {
                            TabRowDefaults.Divider(
                                color = Color(0xFFF6F6F6),
                                thickness = 3.dp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .shadow(elevation = 6.dp, shape = RectangleShape, clip = false))

                            Log.d("TAG", "SupplementProductDetailScreen: Value ${supplementsViewModel.showAddItem.value}")
                            if(suppProductDetailData?.data?.quantity==0  || supplementsViewModel.showAddItem.value==true) {
                                Box(modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFFFFFF))
                                    .padding(start = 4.dp, top = 16.dp, bottom = 16.dp, end = 4.dp)
                                    .align(Alignment.CenterHorizontally)) {
                                    Button(
                                        onClick = {
                                            if(selectedIndex.value>-1) {
                                                supplementsViewModel.showAddItem.value=false
                                                val modelData = SupplementAddToCartRequest(supplementsViewModel.deliveryOption, suppProductDetailData?.data?._id ?: "", 1, suppProductDetailData?.data?.stock?.get(selectedIndex.value)?._id ?: "", 1,"","supplement")
                                                supplementsViewModel.supplementAddToCart(SharedPreference.get(context).accessToken, modelData)
                                            }else{
                                                showToastC(context,"Please select stock quantity")
                                            }
                                        },
                                        colors = ButtonDefaults.buttonColors(colorResource(id = R.color.green)),
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(56.dp)
                                            .padding(horizontal = 16.dp)) {

                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(text = stringResource(R.string.add_item),
                                                color = Color.White,
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            )
                                        }
                                    }
                                }
                            }else {
                                Box(modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFFFFFF))
                                    .padding(start = 4.dp, top = 16.dp, bottom = 16.dp, end = 4.dp)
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
}