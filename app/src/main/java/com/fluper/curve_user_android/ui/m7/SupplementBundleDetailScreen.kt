package com.fluper.curve_user_android.ui.m7

import android.app.Activity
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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.TabRowDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.SupplementAddToCartRequest
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel

@Composable
fun SupplementBundleDetailScreen(context: Activity,
                                 navController: NavHostController,
                                 supplementsViewModel: SupplementsViewModel) {

    val selectedCartResponse  by supplementsViewModel.supplementSelectedCartResponse.observeAsState()
    var selectedId = if (context is OrderFoodActivity) (context as OrderFoodActivity).selectedIdSupplement else (context as RastaurantBannerOfferScreen).selectedId

    val addToCartResponse by supplementsViewModel.supplementAddToCartResponse.observeAsState()

    if(addToCartResponse?.success==true){
        addToCartResponse?.success=false
        supplementsViewModel.getSupplementBundleDetail(SharedPreference.get(context).accessToken,supplementsViewModel.suppBundleId)
        supplementsViewModel.supplementSelectedCart(SharedPreference.get(context).accessToken,selectedId)
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))
        .padding(top = 40.dp)) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        val scrollState = rememberScrollState()

        val suppBundleDetailData by supplementsViewModel.supplementBundleDetailResponse.observeAsState()

        LaunchedEffect(key1 = Unit) {
            supplementsViewModel.getSupplementBundleDetail(SharedPreference.get(context).accessToken,supplementsViewModel.suppBundleId)
            supplementsViewModel.supplementSelectedCart(SharedPreference.get(context).accessToken,selectedId)
        }

        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)) {
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color(0xFFF7F7F7))) {
                Row(
                    modifier = Modifier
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
                            text = stringResource(R.string.supplement_bundle),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.White)) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.verticalScroll(scrollState))
                    {
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp, start = 16.dp)
                            .clickable {})
                        {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 8.dp))
                            {
                                Text(
                                    text = suppBundleDetailData?.data?.name?:"", style = TextStyle(
                                        color = Color(0xFF333333),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(
                                            Font(R.font.montserrat_semibold))))

                                Spacer(modifier = Modifier.height(8.dp))

                                var isExpanded by remember { mutableStateOf(false) }
                                Text(
                                    text = buildAnnotatedString {
                                        if (isExpanded) {
                                            append(suppBundleDetailData?.data?.description?:"")
                                            append("   ")
                                            withStyle(style = SpanStyle(
                                                    color = Color(0xFF33BD8C),
                                                    fontFamily = FontFamily(
                                                        Font(R.font.montserrat_semibold)))) {
                                                append("See Less")
                                            }
                                        } else {
                                            val truncatedText = suppBundleDetailData?.data?.description?.take(80)
                                            append(truncatedText)
                                            if (suppBundleDetailData?.data?.description?.length?:0 > truncatedText?.length?:0) {
                                                append("...")
                                                append("   ")
                                                withStyle(style = SpanStyle(color = Color(0xFF33BD8C),
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)))) {
                                                    append("See More")
                                                }
                                            }
                                        }
                                    },
                                    fontSize = 10.sp,
                                    color = Color(0xFF9D9D9D),
                                    fontFamily = FontFamily(
                                        Font(R.font.montserrat_regular)),
                                    maxLines = if (isExpanded) Int.MAX_VALUE else 3,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier
                                        .padding(end = 120.dp, bottom = 8.dp)
                                        .clickable { isExpanded = !isExpanded }
                                )
                                Spacer(modifier = Modifier.height(6.dp))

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
                                        text = "Product",
                                        style = TextStyle(
                                            color = Color(0xFF8F8F8F),
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_regular))))

                                    Text(
                                        modifier = Modifier.clickable {},
                                        text = suppBundleDetailData?.data?.products?.size.toString()?:"0",
                                        style = TextStyle(
                                            color = Color(0xFF333333),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(
                                                Font(R.font.montserrat_semibold))))

                                }

                                Spacer(modifier = Modifier.height(2.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.padding(bottom = 12.dp)) {
                                    Text(
                                        text = "KD ${suppBundleDetailData?.data?.price}",
                                        style = TextStyle(
                                            color = Color(0xFF333333),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                        modifier = Modifier)

                                }
                                Spacer(modifier = Modifier.height(6.dp))
                            }

                            Box(
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .padding(end = 12.dp)) {

                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box {
                                        AsyncImage(model = if(suppBundleDetailData?.data?.image.isNullOrEmpty()) R.drawable.supplement else suppBundleDetailData?.data?.image,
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

                        Spacer(modifier = Modifier.height(12.dp))
                        Divider(color = Color(0xFFF6F6F6), thickness = 1.dp, modifier = Modifier
                            .fillMaxWidth()
                            .shadow(elevation = 0.dp, shape = RectangleShape, clip = false))

                        Spacer(modifier = Modifier.height(12.dp))

                        LazyVerticalGrid(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 10.dp, bottom = 70.dp)
                                .heightIn(max = 2000.dp),
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp))
                        {

                            items(suppBundleDetailData?.data?.products?.size?:0) { index ->
                                val suppBundleProduct = suppBundleDetailData?.data?.products?.get(index)
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            supplementsViewModel.selectedSupplementRoute.value =
                                                "supplementBundle"
                                            supplementsViewModel.suppProductId =
                                                suppBundleProduct?._id.toString()
                                            supplementsViewModel.selectedQuantityThrughBundle =
                                                suppBundleProduct?.data?.stock?.size.toString()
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
                                        )) {


                                    Box(modifier = Modifier.fillMaxWidth()) {

                                        if(suppBundleProduct?.data?.images?.size?:0>0) {
                                            AsyncImage(model = if (suppBundleProduct?.data?.images?.get(0)
                                                    .isNullOrEmpty()) R.drawable.supplement else suppBundleProduct?.data?.images?.get(
                                                0),
                                                contentDescription = null,
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .height(150.dp)
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .clickable {
                                                        supplementsViewModel.selectedSupplementRoute.value =
                                                            "supplementBundle"
                                                        supplementsViewModel.suppProductId =
                                                            suppBundleProduct?._id.toString()
                                                        supplementsViewModel.selectedQuantityThrughBundle =
                                                            suppBundleProduct?.data?.stock?.size.toString()
                                                        navController.navigate("supplement_product_detail_screen")
                                                    })
                                        }else{
                                            AsyncImage(model = R.drawable.supplement,
                                                contentDescription = null,
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .height(150.dp)
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .clickable {
                                                        supplementsViewModel.selectedSupplementRoute.value =
                                                            "supplementBundle"
                                                        supplementsViewModel.suppProductId =
                                                            suppBundleProduct?._id.toString()
                                                        supplementsViewModel.selectedQuantityThrughBundle =
                                                            suppBundleProduct?.data?.stock?.size.toString()
                                                        navController.navigate("supplement_product_detail_screen")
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
                                            text = "${suppBundleProduct?.data?.name?:""}", style = TextStyle(
                                                color = Color(0xFF333333),
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))))
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "${suppBundleProduct?.data?.stock?.size}Kg",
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
                                                text = "KD ${suppBundleProduct?.data?.stock?.sellingPrice}",
                                                style = TextStyle(
                                                    color = Color(0xFF333333),
                                                    fontSize = 10.sp,
                                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                modifier = Modifier)

                                            Box(contentAlignment = Alignment.Center) {
                                                Text(text = "KD ${suppBundleProduct?.data?.stock?.mrp}", style = TextStyle(color = Color(0xFF999999),
                                                        fontSize = 8.sp,
                                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                                    modifier = Modifier)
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

                    }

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

                        if(suppBundleDetailData?.data?.quantity==0){
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFFFFFF))
                                    .padding(start = 16.dp, end = 16.dp,
                                        bottom = max(
                                                WindowInsets.systemBars
                                                    .asPaddingValues()
                                                    .calculateBottomPadding(),
                                        16.dp
                                    ),
                                        top = 16.dp
                                    )
                                    .align(Alignment.CenterHorizontally)) {
                                Button(
                                    onClick = {
                                        val modelData = SupplementAddToCartRequest(supplementsViewModel.deliveryOption,
                                            "",1,"",1,suppBundleDetailData?.data?._id,"bundle")
                                        supplementsViewModel.supplementAddToCart(SharedPreference.get(context).accessToken,modelData)
                                    },
                                    colors = ButtonDefaults.buttonColors(colorResource(id = R.color.green)),
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(56.dp)
                                        .padding(horizontal = 16.dp)) {

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = stringResource(R.string.add_bundle),
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        )
                                    }
                                }
                            }

                        }else{
                            Box(modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFFFFFFF))
                                .padding(start = 16.dp, end = 16.dp,
                                    bottom =    max(
                                        WindowInsets.systemBars
                                            .asPaddingValues()
                                            .calculateBottomPadding(),
                                        16.dp
                                    ), top = 16.dp
                                )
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

                      /*
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFFFFFFF))
                                .padding(start = 4.dp, top = 16.dp, bottom = 16.dp, end = 4.dp)
                                .align(Alignment.CenterHorizontally))
                        {
                            Button(
                                onClick = {
                                    navController.navigate("supplements_cart_screen")
                                },
                                colors = ButtonDefaults.buttonColors(colorResource(id = R.color.green)),
                                shape = CircleShape,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .padding(horizontal = 16.dp))
                            {
                                Row(verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()) {
                                    Box(modifier = Modifier)
                                    {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .background(
                                                    color = Color.White, shape = RoundedCornerShape(
                                                        8.dp))
                                                .border(
                                                    width = 1.dp, color = Color(
                                                        0xFFF5F5F5), shape = RoundedCornerShape(
                                                        8.dp))
                                                .height(28.dp))
                                        {
                                            Image(painter = painterResource(
                                                id = R.drawable.subtract),
                                                contentDescription = "subtract",
                                                modifier = Modifier
                                                    .padding(
                                                        top = 4.dp)
                                                    .size(32.dp)
                                                    .clickable {

                                                    })

                                            Text(
                                                text = selectedCartResponse?.data?.,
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
                                                        top = 4.dp)
                                                    .size(32.dp)
                                                    .clickable {

                                                    })
                                        }
                                    }

                                    Text(
                                        text = "| KD 200",
                                        color = Color.White,
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        modifier = Modifier.padding(start = 2.dp))

                                    Row(verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(end = 12.dp)) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.view_cart),
                                            contentDescription = "Cart Icon",
                                            tint = Color.White,
                                            modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        // Text "View Cart"
                                        Text(
                                            text = "View Cart",
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        )
                                    }
                                }
                            }
                        }*/

                    }
                }
            }

        }
    }
}
