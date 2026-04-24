package com.fluper.curve_user_android.ui.m8

import android.app.Activity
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import com.fluper.curve_user_android.request.GymRateOrderRequest
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GymRateOrderScreen(navHostController: NavHostController,
                    viewModel: M1ViewModel,
                    context: Activity,gymViewModel: GymViewModel) {
    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))) {
        var instruction by remember { mutableStateOf("") }

        val scroll = rememberScrollState()
        val itemOrderData by viewModel.getSupplementRateOrderResponse.observeAsState()
        val ratingOrderRes by gymViewModel.gymRateOrderResponse.observeAsState()
        var rating by remember { mutableStateOf(0) }
        var reviewDriver by remember { mutableStateOf("") }


        if (ratingOrderRes?.success == true) {
            ratingOrderRes?.success = false
           showDialogRating(context, navHostController)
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
                            text = stringResource(R.string.rate),
                            color = Color(0xFF33BD8C),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            val scroll = rememberScrollState()

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color.White)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = 50.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = stringResource(R.string.gym_rating),
                                fontSize = 18.sp,
                                color = Color(0xFF333333),
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = stringResource(R.string.how_was_your_experience_with_gym),
                                fontSize = 12.sp,
                                color = Color(0xFF333333),
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_regular))))
                            Spacer(modifier = Modifier.height(16.dp))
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
                                text = stringResource(R.string.write_a_review_for_gym),
                                fontSize = 18.sp,
                                color = Color(0xFF333333),
                                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                            Spacer(modifier = Modifier.height(16.dp))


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

                        }
                    }
                }

                Button(
                    onClick = {
                        val model = GymRateOrderRequest(rating,reviewDriver,gymViewModel.subscriptionId.value)
                        gymViewModel.rateOrderGymResponse(SharedPreference.get(context).accessToken,model)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0XFF33BD8C)
                    ),
                    contentPadding = PaddingValues(10.dp)
                ) {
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

