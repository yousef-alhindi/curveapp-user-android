package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.util.Log
import android.view.LayoutInflater
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.LayoutReviewBinding
import com.fluper.curve_user_android.request.PackageRateOrdersRequest
import com.fluper.curve_user_android.request.RateOrderRequest
import com.fluper.curve_user_android.ui.m4.ItemRating
import com.fluper.curve_user_android.ui.m4.RatingState
import com.fluper.curve_user_android.ui.m4.showDialogRating
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.startActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun PackageRestaurantsRateOrders(navController: NavHostController,
                      foodViewModel: FoodPackageViewModel,
                      context: Activity,
                      viewModel: M1ViewModel) {

    var rateDetails = foodViewModel.ratingObject

    Log.d("TAG", "PackageRateOrders:Detais  REstau ${rateDetails} ")
    val ratingOrderRes by foodViewModel.packageRateOrdersResponse.observeAsState()
    if (ratingOrderRes?.success == true) {
        ratingOrderRes?.success = false
        showDialogRatingDisplay1(context, navController)
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {
        val scroll = rememberScrollState()

        BackHandler {
            (context as BottomNavigationActivity).showBottom()
            navController.popBackStack()
        }

        Column(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier
                .padding(top = 40.dp)
                .background(color = Color.White)) {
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
                                (context as BottomNavigationActivity).showBottom()
                                navController.popBackStack()
                            })

                    Row(modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text(text = "Rate Order",
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .padding(bottom = 20.dp)
                        .fillMaxWidth()
                        .background(color = Color.White)) {
                    items(1) { index ->
                        val getRateData = rateDetails?.restaurentCartId?.restId
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .heightIn(max = 2000.dp)
                                .verticalScroll(rememberScrollState())
                                .background(color = Color.White))
                        {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = getRateData?.resName ?: "",
                                        fontSize = 18.sp,
                                        color = Color(0xFF333333),
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = stringResource(R.string.tapping_on_star_rate_the_seller_service),
                                        fontSize = 12.sp,
                                        color = Color(0xFF333333),
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                                    Spacer(modifier = Modifier.height(16.dp))

                                    var rating by remember { mutableStateOf(0) }
                                    Row(
                                        horizontalArrangement = Arrangement.Center,
                                        modifier = Modifier.fillMaxWidth()) {
                                        for (i in 1..5) {
                                            Image(painter = painterResource(
                                                id = if (i <= rating) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                                contentDescription = "rating star",
                                                modifier = Modifier
                                                    .size(24.dp)
                                                    .clickable {
                                                        rating = i
                                                        getRateData?.star = rating
                                                        getRateData?.restId =
                                                            getRateData?._id.toString()
                                                    })
                                            Spacer(modifier = Modifier.width(6.dp))
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(16.dp))
                                    Divider(thickness = 1.dp, color = Color(0xFFF6F6F6))
                                    Spacer(modifier = Modifier.height(16.dp))

                                    Text(
                                        text = stringResource(R.string.write_a_review),
                                        fontSize = 18.sp,
                                        color = Color(0xFF333333),
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                                    Spacer(modifier = Modifier.height(16.dp))

                                    var review by remember { mutableStateOf("") }

                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(
                                                Color(0xFFF6F6F6), shape = RoundedCornerShape(8.dp))) {
                                        TextField(
                                            value = review,
                                            onValueChange = {
                                                review = it
                                                getRateData?.review = review
                                            },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(100.dp),
                                            textStyle = TextStyle(
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                                color = Color.Black),
                                            shape = RoundedCornerShape(8.dp),
                                            placeholder = {
                                                Text(
                                                    text = stringResource(R.string.write_something_that_you_loved_most),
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
                }
                

                Spacer(modifier = Modifier.weight(2f))
                Button(onClick = {
                        var itemsRating = ArrayList<PackageRateOrdersRequest.Rating>()
                       // rateDetails?.restaurants?.forEach {
                            itemsRating.add(PackageRateOrdersRequest.Rating(rateDetails?.restaurentCartId?.restId?._id?:"0", rateDetails?.restaurentCartId?.restId?.star, rateDetails?.restaurentCartId?.restId?.review))
                        //}
                        println(itemsRating)

                    val model = PackageRateOrdersRequest(foodViewModel.packageOrderID.value,itemsRating,SharedPreference.get(context).userID)
                    foodViewModel.packageRateOrders(SharedPreference.get(context).accessToken,model)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 20.dp)
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0XFF33BD8C)),
                    contentPadding = PaddingValues(10.dp)) {
                    Text(
                        text = stringResource(R.string.submit),
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 5.dp),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                }
            }
            Spacer(modifier = Modifier.height(70.dp))
        }

    }
}

fun showDialogRatingDisplay1(context: Context, navHostController: NavHostController) {
    val binding = LayoutReviewBinding.inflate(LayoutInflater.from(context))
    val mBuilder = AlertDialog.Builder(context).setView(binding.root).create()
    mBuilder.window?.setBackgroundDrawable(ColorDrawable(android.graphics.Color.TRANSPARENT))
    mBuilder.setCancelable(false)
    mBuilder.show()

    CoroutineScope(Dispatchers.Main).launch {
        delay(3000)
        mBuilder.dismiss()
        navHostController.popBackStack()
    }
}