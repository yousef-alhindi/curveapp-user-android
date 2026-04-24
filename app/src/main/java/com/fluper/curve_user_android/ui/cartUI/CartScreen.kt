package com.fluper.curve_user_android.ui.cartUI


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.composable.TextComposable
import com.fluper.curve_user_android.ui.bottom_sheet.OrderInfoBotSheet
import com.vickyneji.curvedemoui.ui.components.CartItem
import com.vickyneji.curvedemoui.ui.components.RecommendedCartItem


class CartScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CartScreenContent()
                }
            }

    }
}

@Preview()
@Composable
fun CartScreenContent() {

    // for order type
    val radioOptions = listOf("Order Now", "Schedule", "Pickup")

    // for edittext instruction
    val instructionText = remember {
        mutableStateOf("")
    }

    // for info bottom sheet
    val showInfoBottomSheet = remember {
        mutableStateOf(false)
    }

    if (showInfoBottomSheet.value) {
        OrderInfoBotSheet() {
            showInfoBottomSheet.value = it
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .clip(
                        shape = RoundedCornerShape(
                            bottomStart = 12.dp,
                            bottomEnd = 12.dp
                        )
                    )
                    .background(color = Color.Gray.copy(alpha = .2f))
                    .verticalScroll(rememberScrollState())
                    .weight(1f, false)


            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {
                    Image(
                        painter = painterResource(id = R.drawable.back_btn),
                        contentDescription = null,
                        modifier = Modifier
                            .height(22.dp)
                            .width(22.dp)

                    )


                    TextComposable(
                        textValue = stringResource(R.string.cart),
                        colorValue = Color.Black,
                        fontsize = 14.sp,
                        fontWeight = FontWeight.SemiBold

                    )

                    TextComposable(
                        textValue = "",
                        colorValue = Color.Black,
                        fontsize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )


                }

                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.LocationOn, contentDescription = null,
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    TextComposable(
                        textValue = stringResource(R.string.home),
                        colorValue = Color.Black,
                        fontsize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    TextComposable(
                        textValue = "|",
                        colorValue = Color.Gray.copy(alpha = .5f),
                        fontsize = 16.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(horizontal = 10.dp)
                    )

                    TextComposable(
                        textValue = stringResource(R.string.c_142_c_block_noida_sec_62),
                        colorValue = Color.Black,
                        fontsize = 12.sp,
                        fontWeight = FontWeight.Normal
                    )
                    Spacer(modifier = Modifier.weight(1f))

                    Icon(
                        Icons.Default.KeyboardArrowDown,
                        tint = Color.Green, contentDescription = null
                    )

                }

                Spacer(modifier = Modifier.height(12.dp))

            }

            Spacer(modifier = Modifier.height(25.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 32.dp, end = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween

            ) {
                TextComposable(
                    textValue = stringResource(R.string.amuse_cafe),
                    colorValue = Color.Black,
                    fontsize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .background(
                            color = Color.Gray.copy(alpha = .3f),
                            shape = RoundedCornerShape(25.dp)
                        )
                        .padding(horizontal = 10.dp)

                ) {
                    Text(
                        text = stringResource(R.string.add_items),
                        style = TextStyle(
                            color = Color.Black,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp)
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.padding(horizontal = 32.dp)
            ) {
                items(count = 2) { index ->
                    CartItem()
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                TextField(
                    value = instructionText.value, onValueChange = {
                        instructionText.value = it
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding()
                        .clip(RoundedCornerShape(10.dp)),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        focusedContainerColor = Color.Gray.copy(alpha = .3f),
                        unfocusedContainerColor = Color.Gray.copy(alpha = .3f),
                        disabledContainerColor = Color.Gray.copy(alpha = .3f),
                        errorContainerColor = Color.Gray.copy(alpha = .3f),
                    )

                )

                TextComposable(
                    textValue = stringResource(R.string.save),
                    colorValue = Color.Black,
                    fontsize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 17.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Divider(
                color = Color.Gray.copy(alpha = .1f), modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )

            TextComposable(
                textValue = stringResource(R.string.you_must_try),
                colorValue = Color.Black,
                fontsize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 12.dp)
            )


            LazyRow(
                modifier = Modifier.padding(start = 20.dp)
            ) {
                items(5) { index ->
                    RecommendedCartItem()
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Divider(
                color = Color.Gray.copy(alpha = .1f), modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )

            TextComposable(
                textValue = stringResource(R.string.select_order_type),
                colorValue = Color.Black,
                fontsize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(
                    start = 20.dp,
                    top = 20.dp
                )
            )

        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)
                .background(color = Color.White)
                .align(Alignment.BottomCenter),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            )

        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    verticalArrangement = Arrangement.Center
                ) {
                    TextComposable(
                        textValue = stringResource(R.string.total_amount),
                        colorValue = Color.Gray.copy(alpha = .7f),
                        fontsize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier.padding(start = 23.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(
                                start = 23.dp,
                                top = 4.dp
                            )
                    ) {
                        TextComposable(
                            textValue = "KWD 170",
                            colorValue = Color.Black,
                            fontsize = 16.sp,
                            fontWeight = FontWeight.SemiBold,

                            )

                        Icon(Icons.Default.Info,
                            contentDescription = null,
                            tint = Color.Gray.copy(alpha = .8f),
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .height(18.dp)
                                .width(18.dp)
                                .clickable {
                                    showInfoBottomSheet.value = true
                                }

                        )
                    }
                }

                Button(
                    onClick = {

                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Green
                    ),
                    modifier = Modifier
                        .width(180.dp)
                        .height(50.dp)
                        .padding(end = 16.dp)
                ) {
                    TextComposable(
                        textValue = stringResource(R.string.schedule_order),
                        colorValue = Color.White,
                        fontsize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

    }
}



