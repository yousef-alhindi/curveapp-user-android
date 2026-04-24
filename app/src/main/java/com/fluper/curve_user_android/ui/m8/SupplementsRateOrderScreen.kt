package com.fluper.curve_user_android.ui.m8

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.LayoutDeleteAccountBinding
import com.fluper.curve_user_android.databinding.LayoutReviewBinding
import com.fluper.curve_user_android.request.RateOrderRequest
import com.fluper.curve_user_android.request.SupplementRateOrderRequest
import com.fluper.curve_user_android.ui.m4.RatingState
import com.fluper.curve_user_android.ui.registration.LoginActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.systemuicontroller.SystemUiController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplementsRateOrderScreen(navHostController: NavHostController,
                    viewModel: M1ViewModel,
                    context: Activity) {
    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))) {
        var instruction by remember { mutableStateOf("") }

        val scroll = rememberScrollState()
        val itemOrderData by viewModel.getSupplementRateOrderResponse.observeAsState()
        val ratingOrderRes by viewModel.rateOrderResponse.observeAsState()
        if(ratingOrderRes?.success==false){
//           Toast.makeText(context,"${ratingOrderRes?.message}",Toast.LENGTH_SHORT).show()
        }

        if (ratingOrderRes?.success == true) {
            ratingOrderRes?.success = false
            showDialogRating(context, navHostController)
        }

        LaunchedEffect(key1 = Unit) {
            CustomLoader.showLoader(context)
            viewModel.getSupplementRateOrder(SharedPreference.get(context).accessToken,viewModel.orderByID.value)
        }

        BackHandler {
            navHostController.popBackStack()
        }

        Column(modifier = Modifier
            .padding(bottom = 60.dp)
            .fillMaxSize()
            .background(Color.White))
        {
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color(0xFFF7F7F7))
                .padding(top = 40.dp, bottom = 10.dp)) {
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
                                navHostController.popBackStack()
                            })

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = stringResource(R.string.rate_order),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            val scroll = rememberScrollState()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .heightIn(max = 2000.dp)
                    .verticalScroll(scroll)
                    .background(color = Color.White))
            {
                Box(modifier = Modifier.fillMaxSize())
                {
                    var reviewDriver by remember { mutableStateOf("") }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = stringResource(R.string.delivery_rating),
                            fontSize = 18.sp,
                            color = Color(0xFF333333),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.how_was_your_experience_with_delivery_person),
                            fontSize = 12.sp,
                            color = Color(0xFF333333),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                        Spacer(modifier = Modifier.height(16.dp))
                        var rating by remember { mutableStateOf(0) }
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()) {
                            for (i in 1..5) {
                                Image(painter = painterResource(id = if (i <= rating) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                    contentDescription = "rating star",
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clickable { rating = i })

                                Spacer(modifier = Modifier.width(6.dp))
                            }
                        }


                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = stringResource(R.string.write_a_review_for_delivery),
                            fontSize = 18.sp,
                            color = Color(0xFF333333),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        Spacer(modifier = Modifier.height(16.dp))


                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Color(0xFFF6F6F6),
                                shape = RoundedCornerShape(8.dp)
                            ))
                        {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically) {

                                TextField(
                                    value = reviewDriver,
                                    onValueChange = {
                                        reviewDriver = it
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

                        Divider(thickness = 1.dp, color = Color(0xFFF6F6F6))

                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Seller Rating",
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

                        var rating2 by remember { mutableStateOf(0) }
                        Row(
                            horizontalArrangement = Arrangement.Center, // Center stars horizontally
                            modifier = Modifier.fillMaxWidth()) {
                            for (i in 1..5) {
                                Image(painter = painterResource(id = if (i <= rating2) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                    contentDescription = "rating star",
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clickable { rating2 = i })
                                Spacer(modifier = Modifier.width(6.dp))
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Divider(
                            thickness = 1.dp, color = Color(0xFFF6F6F6))

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = stringResource(R.string.supplement_rating),
                            fontSize = 18.sp,
                            color = Color(0xFF333333),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        Spacer(modifier = Modifier.height(12.dp))


                        var rating3 by remember { mutableStateOf(0) }

                        val items = itemOrderData?.data?.orEmpty()
                        val itemRatings = remember {
                            mutableStateListOf<ItemRating>().apply {
                                if (items?.isNotEmpty() == true && items?.size?:0 > 0) {
                                    items?.forEach { item ->
                                        add(ItemRating(itemId = item._id, rating = 0, review =""))
                                    }
                                }
                            }
                        }

                        LaunchedEffect(itemOrderData) {
                            // This block will run whenever itemOrderData changes
                            if (itemOrderData != null) {
                                val items = itemOrderData?.data?.orEmpty()
                                itemRatings.clear()
                                items?.forEach { item ->
                                    itemRatings.add(ItemRating(itemId = item._id, rating = 0, review = ""))
                                }
                            }
                        }


                        Log.d("TAG", "RateOrderScreen: $itemRatings")
                        var review3 by remember { mutableStateOf("") }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            items?.forEachIndexed { index, item ->
                                val itemRating = itemRatings.getOrNull(index)
                                Log.d("TAG", "RateOrderScreen: RatingIndex $itemRating")

                                if (itemRating != null) {
                                    Text(
                                        text = item.name ?: "",
                                        fontSize = 12.sp,
                                        color = Color(0xFF333333),
                                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_medium))))

                                    Spacer(modifier = Modifier.height(16.dp))

                                    Row(
                                        horizontalArrangement = Arrangement.Center,
                                        modifier = Modifier.fillMaxWidth()) {
                                        for (i in 1..5) {
                                            Image(painter = painterResource(id = if (itemRating.rating >= i) R.drawable.rating_star_yellow_fill else R.drawable.rating_star_grey),
                                                contentDescription = "rating star",
                                                modifier = Modifier
                                                    .size(24.dp)
                                                    .clickable {
                                                        itemRatings[index] =
                                                            itemRating.copy(rating = i)
                                                    })
                                            Spacer(modifier = Modifier.width(6.dp))
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(16.dp))


                                    Box(modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            Color(0xFFF6F6F6),
                                            shape = RoundedCornerShape(8.dp)
                                        ))
                                    {

                                        Row(modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically) {

                                            TextField(
                                                value = itemRating.review,
                                                onValueChange = {
                                                    itemRatings[index] = itemRating.copy(review = it)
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

                                Spacer(modifier = Modifier.height(16.dp))
                                Divider(
                                    thickness = 1.dp, color = Color(0xFFF6F6F6))
                                Spacer(modifier = Modifier.height(16.dp))
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Write a Review
                        Text(
                            text = stringResource(R.string.write_a_review_for_supplement_seller),
                            fontSize = 18.sp,
                            color = Color(0xFF333333),
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                        Spacer(modifier = Modifier.height(16.dp))

                        var review by remember { mutableStateOf("") }

                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Color(0xFFF6F6F6),
                                shape = RoundedCornerShape(8.dp)
                            ))
                        {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically) {

                                TextField(
                                    value = review,
                                    onValueChange = {
                                        review = it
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

                        Button(onClick = {
                                val updatedRatings = itemRatings.map { itemRating ->
                                    mapOf(
                                        "itemId" to itemRating.itemId,
                                        "rating" to itemRating.rating,
                                        "review" to itemRating.review)
                                }

                                if (review.equals("")) {
                                    showToastC(context, context.getString(R.string.please_add_reviews))
                                }
                                else {
                                    val rateModel = SupplementRateOrderRequest(itemRatings =updatedRatings.map { rating-> SupplementRateOrderRequest.ItemRating(
                                        itemId = rating["itemId"] as String,
                                        rating = rating["rating"] as Int,
                                        review = rating["review"] as String
                                    ) },
                                        viewModel.orderByID.value,
                                        rating,
                                        reviewDriver,
                                        rating2,
                                        review)

                                    CustomLoader.showLoader(context)
                                    viewModel.supplementRateOrder(SharedPreference.get(context).accessToken, rateModel)
                                }
                                //  showDialogRating(context, navHostController)
                            },
                            modifier = Modifier
                                .padding(bottom = 16.dp, top = 16.dp)
                                .fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0XFF33BD8C),
                            ),
                            contentPadding = PaddingValues(10.dp)) {
                            Text(
                                text = stringResource(R.string.submit),
                                color = Color.White,
                                modifier = Modifier.padding(vertical = 5.dp),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                        }
                    }
                }
            }
        }
    }
}


data class ItemRating(val itemId: String, var rating: Int,var review:String)

fun showDialogRating(context: Context, navHostController: NavHostController) {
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