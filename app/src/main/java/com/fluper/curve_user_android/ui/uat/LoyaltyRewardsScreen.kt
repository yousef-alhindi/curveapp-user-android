package com.fluper.curve_user_android.ui.uat

import android.app.Activity
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.LoyaltyPointResponse
import com.fluper.curve_user_android.ui.registration.ui.login.CommonBackButton1
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.removeZero
import com.fluper.curve_user_android.util.toDateFormat
import com.fluper.curve_user_android.util.toDateFormatWithTime
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import kotlin.let

class LoyaltyRewardsScreen : ComponentActivity() {

    private val viewModel: M1ViewModel by viewModels()
    private val gymViewModel: GymViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LoyaltyRewards(this) }
    }


    /* ---------------------------------------------------------
   MAIN SCREEN
---------------------------------------------------------- */

    @Composable
    fun LoyaltyRewards(context: Context) {
        val systemUiController = rememberSystemUiController()
        val isDarkTheme = isSystemInDarkTheme()
        SideEffect {
            systemUiController.setStatusBarColor(
                color = Color.White, darkIcons = true
            )
        }



        LaunchedEffect(key1 = Unit) {
            CustomLoader.showLoader(context as Activity)
            gymViewModel.loyaltyHistory(
                accessToken = SharedPreference.get(context).accessToken,
                userId = SharedPreference.get(context).userID
            )
        }

        val historyResponseData by gymViewModel.historyResponse.observeAsState()




        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {

            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 13.dp)
            ) {



                Image(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back Icon",
                    modifier = Modifier
                        .size(26.dp)
                        .clickable {
                            (context as LoyaltyRewardsScreen).finish()
                        }
                )

                Text(
                    text = stringResource(R.string.loyalty_rewards),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        fontSize = 16.sp, fontFamily = FontFamily(Font(R.font.montserrat_bold))
                    )
                )
            }

            /* ---------------------------------------------------------
           POINTS CARD BANNER
        ---------------------------------------------------------- */
            Spacer(Modifier.height(30.dp))
            PointsCard(historyResponseData)

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = stringResource(R.string.history), modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp), style = TextStyle(
                    fontSize = 18.sp, fontFamily = FontFamily(Font(R.font.montserrat_bold))
                )
            )

            /* ---------------------------------------------------------
           ORDER LIST
        ---------------------------------------------------------- */

            val orders = historyResponseData?.data?.orders ?: emptyList()
            if (orders.isNullOrEmpty()) Text(
                stringResource(R.string.no_data_found),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 50.dp),
                textAlign = TextAlign.Center,
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color.Black.copy(alpha = 0.4f),
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                )
            )


            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(orders) { item ->
                    OrderCard(
                        orderId = item?.orderId.toString(),
                        status = if (item?.credit ?: false) true else false,
                        date = item?.createdAt.toString(),      // or whatever field name is in your model
                        coins = item?.totalAmount?.removeZero().toString()
                    )
                }
            }

        }
    }

    /* ---------------------------------------------------------
   POINTS CARD COMPOSABLE
---------------------------------------------------------- */

    @Composable
    fun PointsCard(historyResponseData: LoyaltyPointResponse?) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .padding(horizontal = 16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.myearn_bg),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            val point = historyResponseData?.data?.balanceValue?.removeZero()
                ?.let { if ((it) > "1") stringResource(R.string.points) else  stringResource(R.string.points) }
            Text(
                "${historyResponseData?.data?.balanceValue?.removeZero() ?: 0} $point",
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 30.dp, start = 30.dp),
                style = TextStyle(
                    fontSize = 24.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )

            /*    Image(
                    painter = painterResource(id = R.drawable.offer_batch),
                    contentDescription = null,
                    modifier = Modifier
                        .size(70.dp)
                        .align(Alignment.TopEnd)
                        .padding(end = 30.dp, top = 30.dp)
                )*/

            Text(
                stringResource(R.string.available_balance),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp),
                style = TextStyle(
                    fontSize = 18.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.4f)
                )
            )
        }
    }

    /* ---------------------------------------------------------
   ORDER CARD
---------------------------------------------------------- */

    @Composable
    fun OrderCard(orderId: String, status: Boolean, date: String, coins: String) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .clip(RoundedCornerShape(16.dp))
                .border(
                    width = 1.dp, color = Color(0xFFBFEED6), shape = RoundedCornerShape(16.dp)
                )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE4F8EC))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {
                    Text(stringResource(R.string.order_id), color = Color.Gray, fontSize = 12.sp)
                    Text(
                        "#$orderId",
                        color = Color(0xFF33BD8C),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = if (status) stringResource(R.string.credit) else stringResource(R.string.debit),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(
                            if (status) Color(0xFF00A86B).copy(alpha = .1f) else Color.Red.copy(
                                alpha = .1f
                            )
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    color = if (status) Color(0xFF00A86B) else Color.Red.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {
                    Text(stringResource(R.string.date_time), color = Color(0xff787878), fontSize = 10.sp)
                    Text(
                        date.toDateFormatWithTime(),
                        fontSize = 14.sp,
                        color = Color(0xff051117),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.coin),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        coins,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }
    }
}/* ---------------------------------------------------------
   PREVIEW
---------------------------------------------------------- */


