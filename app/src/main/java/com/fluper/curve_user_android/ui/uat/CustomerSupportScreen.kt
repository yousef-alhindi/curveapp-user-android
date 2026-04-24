package com.fluper.curve_user_android.ui.uat


import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.startActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.toDateFormat
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection


class CustomerScreen : ComponentActivity() {

    private val viewModel: GymViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Customer(this, viewModel) }
    }
}

@Composable
fun Customer(context: CustomerScreen, viewModel: GymViewModel) {

    val systemUiController = rememberSystemUiController()
    val isDarkTheme = isSystemInDarkTheme()
    SideEffect {
        systemUiController.setStatusBarColor(
            color = Color.White,
            darkIcons = true
        )
    }


    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    LaunchedEffect(key1 = Unit) {
        CustomLoader.showLoader(context as Activity)
        viewModel.CustomerSupport(
            SharedPreference.get(context).accessToken,
            service = "1",
        )
    }

    val data by viewModel.customerSupportResponse.observeAsState()


    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)

    ) {


        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .background(color = Color.White)
                .verticalScroll(rememberScrollState())
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                Image(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back Button",
                    modifier = Modifier
                        .padding(8.dp)
                        .size(18.dp)
                        .graphicsLayer {
                            scaleX = if (isRtl) -1f else 1f
                        }
                        .clickable {
                            backDispatcher?.onBackPressed()
                        }
                )


                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {

                    Text(
                        text = stringResource(R.string.customer_support),
                        color = Color(0xFF333333),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                    )
                }
            }







            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {


                Text(
                    text = stringResource(R.string.support_tickets),
                    color = Color(0xFF333333),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                )


                Row(
                    modifier = Modifier.clickable {
                        startActivity(context, RaiseComplaint::class)
                    },
                    verticalAlignment = Alignment.CenterVertically,
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.plus),
                        contentDescription = "Back Button",
                        modifier = Modifier
                    )


                    Spacer(modifier = Modifier.width(20.dp))
                    Text(
                        text = stringResource(R.string.add_tickets),
                        color = Color(0xFF33BD8C),
                        fontSize = 14.sp,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                    )

                }


            }

            val outerBorderColor = Color(0xFF2EB58E)
            val topMint = Color(0xFFEFFBF7)
            val idColor = Color(0xFF33BD8C)
            val pendingBg = Color(0xFFFFF8DE)
            val pendingText = Color(0xFFFFCC00)
            val grayText = Color(0xFF787878)

            val corner = 16.dp
            val borderWidth = 1.dp


            data?.data?.list?.forEach { data ->

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .border(
                            width = borderWidth,
                            color = outerBorderColor,
                            shape = RoundedCornerShape(corner)
                        )
                        .clip(RoundedCornerShape(corner))
                        .background(Color.White)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {

                        // ----- TOP MINT HEADER (this overlays the outer border top to hide top border) -----
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(64.dp)
                                // Move header upward slightly so it covers the top border line
                                .offset(y = (-borderWidth))
                                .zIndex(1f) // ensure header is drawn above border
                                .clip(
                                    RoundedCornerShape(
                                        topStart = corner,
                                        topEnd = corner,
                                        bottomStart = 0.dp,
                                        bottomEnd = 0.dp
                                    )
                                )
                                .background(topMint)
                                .padding(horizontal = 14.dp, vertical = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column {
                                    Text(
                                        text = stringResource(R.string.ticket_id),
                                        fontSize = 12.sp,
                                        color = Color(0xFF787878),
                                        fontFamily = FontFamily(
                                            Font(R.font.montserrat_regular)
                                        )

                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = data?.ticketId ?: "",
                                        fontSize = 14.sp,
                                        color = idColor,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))

                                    )
                                }

                                Box(
                                    modifier = Modifier
                                        .wrapContentWidth()
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(
                                            if (data?.supportStatus == 1) Color(0xFFFFF8DE) else if (data?.supportStatus == 2) Color(
                                                0xFFE7FFE5
                                            ) else Color.Red.copy(alpha = 0.1f),
                                        )
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {//1 pending //2 resolved //3 rejected
                                    Text(
                                        text = if (data?.supportStatus == 1) stringResource(R.string.pending) else if (data?.supportStatus == 2) stringResource(
                                            R.string.resolved
                                        ) else stringResource(R.string.rejected),
                                        fontSize = 12.sp,
                                        color = if (data?.supportStatus == 1) Color(0xFFFFCC00) else if (data?.supportStatus == 2) Color(
                                            0xFF0C8D02
                                        ) else Color.Red,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))

                                    )
                                }
                            }
                        }

                        // Small spacer after header (so content doesn't go under it)
                        Spacer(modifier = Modifier.height(6.dp))

                        // ----- Middle row (Submission Date + Service Type) -----
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        text = stringResource(R.string.submission_date),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        color = Color(0xFF787878)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = data?.createdAt.toDateFormat(),
                                        fontSize = 11.sp,
                                        color = Color(0xFF051117),
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))

                                    )
                                }

                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = stringResource(R.string.service_type), fontSize = 12.sp,

                                        color = grayText
                                    )


                                    Spacer(modifier = Modifier.height(4.dp))


                                    val serviceText = when (data?.item) {
                                        1 -> "Food Order"
                                        2 -> "Food Package"
                                        3 -> "Supplement Order"
                                        4 -> "Gym Package"
                                        else -> ""
                                    }


                                    Text(
                                        text = serviceText, fontSize = 12.sp,

                                        color = grayText
                                    )
                                }
                            }

                            // Divider-like thin line (subtle)
                            DottedDivider()

                            Spacer(modifier = Modifier.height(10.dp))

                            // ----- Description -----
                            Text(
                                modifier = Modifier.padding(end = 14.dp), // small right padding like image
                                text = data?.query ?: "",
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                color = Color(0xFF9D9D9D),
                            )

                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }

                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (data?.data?.list.isNullOrEmpty())
                Text(
                    stringResource(R.string.no_data_found),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 50.dp),
                    textAlign = TextAlign.Center,


                    style = TextStyle(
                        color = Color.Black.copy(alpha = .5f),
                        fontSize = 13.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                    )

                )


        }

    }


}


@Composable
fun DottedDivider(
    color: Color = Color(0x11000000), dashWidth: Float = 10f, dashGap: Float = 10f
) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
    ) {
        drawLine(
            color = color,
            start = Offset(0f, size.height / 2),
            end = androidx.compose.ui.geometry.Offset(size.width, size.height / 2),
            strokeWidth = size.height,
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(dashWidth, dashGap), 0f
            )
        )
    }
}



