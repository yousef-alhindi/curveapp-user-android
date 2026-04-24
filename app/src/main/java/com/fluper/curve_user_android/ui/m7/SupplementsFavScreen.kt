package com.fluper.curve_user_android.ui.m7

import android.app.Activity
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel

@Composable
fun SupplementsFavScreen(navHostController: NavHostController,
                         viewModel: FoodPackageViewModel,
                         context: Activity,
                         orderViewModel: M1ViewModel,
                         supplementsViewModel: SupplementsViewModel
) {
    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {
        WishlistScreenSupplements(context,supplementsViewModel,navHostController)
    }
}

@Composable
fun WishlistScreenSupplements(context:Activity,viewModel: SupplementsViewModel,navHostController: NavHostController) {
    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context as Activity)
        viewModel.getWishlistSupplement(SharedPreference.get(context).accessToken,BottomNavigationActivity.lng.toString(),
            BottomNavigationActivity.lat.toString()
        )
    }
    val data by viewModel.getWishlistResponseSupplement.observeAsState()
    val addWishList  by viewModel.addWishListSupplementResponse.observeAsState()

    if(addWishList?.success==true){
        addWishList?.success=false
        viewModel.getWishlistSupplement(SharedPreference.get(context).accessToken,BottomNavigationActivity.lng.toString(),
            BottomNavigationActivity.lat.toString()
        )
    }
    /*val cartResponse by viewModel.addWishlistResponse.observeAsState()
    if (cartResponse?.success == true) {
        viewModel.getWishListApi(SharedPreference.get(context).accessToken)
        cartResponse?.success=false
    }
*/

    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {

        if (data?.data.isNullOrEmpty()) {
            // item {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.no_supplements_products),
                    color = Color.Gray,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium))
                )
            }
            //  }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 2000.dp)
            ) {
                data?.data?.let { list ->
                    items(list.size) { item ->
                        val itemData = list[item]
                        Column(
                            modifier = Modifier
                                .fillMaxWidth() // Adjust width to fill available space
                                .padding(16.dp) // Add padding for separation between items
                                .background(
                                    Color.White,
                                    RoundedCornerShape(12.dp)) // Optional: Background and shape
                                .clickable {

                                }
                        ) {
                            Box(modifier = Modifier.height(145.dp)) {
                                AsyncImage(
                                    model = if (itemData.addressDetails?.supLogo.isNullOrEmpty()) R.drawable.bg_rectangle else itemData.addressDetails?.supLogo,
                                    contentDescription = "",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .clip(
                                            RoundedCornerShape(
                                                topStart = 12.dp,
                                                topEnd = 12.dp
                                            )
                                        )
                                        .background(color = Color(0xFFD5D0D0))
                                        .height(149.dp)
                                )

                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .background(
                                            Color.Red.copy(alpha = 0.3f),
                                            shape = RoundedCornerShape(25.dp)
                                        )
                                        .padding(
                                            top = 7.dp,
                                            start = 10.dp,
                                            end = 10.dp,
                                            bottom = 7.dp
                                        )
                                        .align(Alignment.TopStart)
                                ) {
                                    Text(
                                        text = stringResource(R.string.exclusive),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color.White
                                    )
                                }

                                val icon = if (itemData.isWishlist == true) {
                                    painterResource(id = R.drawable.faavourite_active)
                                } else {
                                    painterResource(id = R.drawable.faavourite_inactive)
                                }

                                Image(painter = icon,
                                    contentDescription = "",
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(10.dp)
                                        .background(
                                            shape = CircleShape,
                                            color = Color.White.copy(alpha = 0.2f))
                                        .padding(5.dp)
                                        .clickable {
                                            viewModel.addWishlistSupplment(SharedPreference.get(context).accessToken,itemData._id.toString(),SharedPreference.get(context).userID)
                                        }
                                )
                            }

                            Spacer(modifier = Modifier.height(5.dp))

                            Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                                //  if (restaurant.resName.toString().isNotEmpty()){
                                Text(
                                    text = "${itemData.name}",
                                    color = Color(0xFF000000),
                                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.height(5.dp))
                                // }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(top = 5.dp)
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.rating_star),
                                        contentDescription = "",
                                        modifier = Modifier.size(12.dp)
                                    )

                                    Text(
                                        text = "4.3",
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(start = 5.dp),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        color = Color(0xFF1D815D)
                                    )

                                    VerticalDivider(
                                        thickness = 0.5.dp,
                                        color = Color(0xFF707070),
                                        modifier = Modifier
                                            .height(12.dp)
                                            .padding(horizontal = 8.dp))

                                    Text(
                                        text ="${
                                            String.format(
                                                "%.2f", itemData?.distanceInKm?.toDouble())
                                        }  kms\"",
                                        color = Color(0xFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }

                        Divider(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(color = Color(0xFFF6F6F6))
                                .padding(start = 16.dp, end = 16.dp)
                        )

                    }
                }

            }
        }
    }
}