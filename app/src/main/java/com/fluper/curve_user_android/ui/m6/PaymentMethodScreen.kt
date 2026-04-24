package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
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
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel

@Composable
fun PaymentMethodScreen(context: Activity,
                        navController: NavHostController,
                        foodpackageViewmodel: FoodPackageViewModel
) {

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        context.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") context.window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    context.window.statusBarColor = ContextCompat.getColor(context, R.color.hhhh)

    androidx.compose.material3.Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFF7F7F7))
            .padding(top = 40.dp)) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        var instruction by remember { mutableStateOf("") }
        val scroll = rememberScrollState()
        var selectedOption by remember { mutableStateOf("Credit") }
        var totamAmountPay = 0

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
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 10.dp),
                        horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = stringResource(R.string.payment_method),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .padding(start = 16.dp, top = 16.dp, end = 16.dp)
                    .background(color = Color(0xFFF6F6F6), shape = RoundedCornerShape(8.dp))) {

                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Image(painter = painterResource(id = R.drawable.card),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = stringResource(R.string.credit),
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        modifier = Modifier.clickable { selectedOption = "Credit" },
                        style = TextStyle(color = Color(0xFF333333)))

                    Spacer(modifier = Modifier.weight(1f))

                    Image(painter = painterResource(
                        id = if (selectedOption == "Credit") R.drawable.radio_btn_active
                        else R.drawable.radio_btn_inactive),
                        contentDescription = null,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { selectedOption = "Credit" })
                }

                Spacer(modifier = Modifier.height(8.dp))
                Divider(thickness = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color(0xFFE1E1E1)))

                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Spacer(modifier = Modifier.width(8.dp))

                    Image(
                        painter = painterResource(id = R.drawable.card),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = stringResource(R.string.debit),
                        modifier = Modifier.clickable { selectedOption = "Debit" },
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        style = TextStyle(color = Color(0xFF333333)))
                    Spacer(modifier = Modifier.weight(1f))
                    Image(painter = painterResource(
                        id = if (selectedOption == "Debit") R.drawable.radio_btn_active
                        else R.drawable.radio_btn_inactive),
                        contentDescription = null,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { selectedOption = "Debit" })
                }

            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier
                    .padding(top = 8.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
                    .fillMaxWidth()
                    .clickable(indication = null,
                        interactionSource = remember { MutableInteractionSource() }) {
                    },
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 5.dp), colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF6F6F6), ),
                shape = RoundedCornerShape(8.dp)) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.card),
                        contentDescription = "Left Icon",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(24.dp))

                    Text(text = stringResource(R.string.loyalty_points_232),
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        modifier = Modifier
                            .padding(start = 16.dp, end = 16.dp)
                            .weight(1f), fontSize = 12.sp)

                    Image(painter = painterResource(id =R.drawable.toggle_active) ,
                        contentDescription = "Right Icon",
                        modifier = Modifier.size(24.dp))
                }
            }

        }
    }
}