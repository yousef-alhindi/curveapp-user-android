package com.fluper.curve_user_android.ui.foodOrderDetails


import android.content.Intent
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Divider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.bottom_sheet.AddItemBottomSheet
import com.fluper.curve_user_android.ui.registration.bottom.Screen
import com.fluper.curve_user_android.ui.composable.TextComposable
import com.vickyneji.curvedemoui.ui.components.AppetizerComposable
import com.vickyneji.curvedemoui.ui.components.RecommendedItem
import com.vickyneji.curvedemoui.ui.dialog.MenuDialog

class FoodOrderDetails : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
                Surface(
                    modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
                )
                {
                    FoodOrderDetailsContent()


            }
        }
    }
}

@Preview()
@Composable
fun FoodOrderDetailsContent() {
    val context = LocalContext.current
    val showDialog = remember {
        mutableStateOf(false)
    }
    val showBottomSheet = remember {
        mutableStateOf(false)
    }
    if (showBottomSheet.value) {
        AddItemBottomSheet(setShowBottomSheet = {
            showBottomSheet.value = it
        })
    }
    if (showDialog.value)
    {
        MenuDialog() {
            showDialog.value = it
        }
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)

    ) {

        Column {
            Spacer(modifier = Modifier.height(1.dp))
            Divider(
                color = Color.Black, modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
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
                    textValue = stringResource(R.string.detail),
                    colorValue = Color.Black,
                    fontsize = 14.sp,
                    fontWeight = FontWeight.Bold

                )

                Row {
                    Icon(
                        Icons.Default.ExitToApp,
                        tint = Color.Green,
                        contentDescription = null,
                        modifier = Modifier
                            .height(22.dp)
                            .width(22.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Icon(
                        Icons.Default.Search,
                        tint = Color.Green,
                        contentDescription = null,
                        modifier = Modifier
                            .height(22.dp)
                            .width(22.dp)
                    )
                }

            }


            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .weight(1f, false)
            ) {


                Box(
                    modifier = Modifier.fillMaxWidth()

                ) {
                    Image(
                        painterResource(
                            id = R.drawable.image_restaurant,
                        ),
                        contentDescription = null,
                        modifier = Modifier
                            .height(200.dp)
                            .fillMaxWidth(),
                        contentScale = ContentScale.FillBounds
                    )

                    Icon(
                        Icons.Default.FavoriteBorder,
                        tint = Color.Gray,
                        contentDescription = null,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp)
                            .height(30.dp)
                            .width(30.dp)
                            .background(
                                color = Color.White, shape = RoundedCornerShape(60.dp)
                            )
                            .padding(3.dp)
                            .clickable(enabled = true, onClick = {
                                showBottomSheet.value = true
                            })


                    )


                }

                Spacer(modifier = Modifier.height(13.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    TextComposable(
                        textValue = stringResource(R.string.amuse_cafe),
                        colorValue = Color.Black,
                        fontsize = 14.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.weight(1f))

                    Icon(
                        Icons.Default.Star, tint = Color.Green, contentDescription = null
                    )

                    TextComposable(
                        textValue = "4.0",
                        colorValue = Color.Green,
                        fontsize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )

                    TextComposable(
                        textValue = "|",
                        colorValue = Color.Gray,
                        fontsize = 20.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(horizontal = 5.dp)
                    )

                    TextComposable(
                        textValue = "10k+ Ratings",
                        colorValue = Color.Black,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )

                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    TextComposable(
                        textValue = stringResource(R.string.north_indian),
                        colorValue = Color.Gray,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal
                    )
                    TextComposable(
                        textValue = "|",
                        colorValue = Color.Gray.copy(alpha = .5f),
                        fontsize = 16.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(horizontal = 5.dp)
                    )
                    TextComposable(
                        textValue = stringResource(R.string.fast_food),
                        colorValue = Color.Gray,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal
                    )
                    TextComposable(
                        textValue = "|",
                        colorValue = Color.Gray.copy(alpha = .5f),
                        fontsize = 16.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(horizontal = 5.dp)
                    )
                    TextComposable(
                        textValue = stringResource(R.string.deserts),
                        colorValue = Color.Gray,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextComposable(
                        textValue = stringResource(R.string.delivery),
                        colorValue = Color.Black.copy(alpha = .6f),
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier
                            .background(
                                color = Color.Gray.copy(alpha = .3f),
                                shape = RoundedCornerShape(25.dp)
                            )
                            .padding(vertical = 5.dp, horizontal = 12.dp)
                    )

                    TextComposable(
                        textValue = stringResource(R.string.takeaway),
                        colorValue = Color.Black.copy(alpha = .6f),
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .background(
                                color = Color.Gray.copy(alpha = .3f),
                                shape = RoundedCornerShape(25.dp)
                            )
                            .padding(vertical = 5.dp, horizontal = 12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        Icons.Default.LocationOn, contentDescription = null, tint = Color.Green,
                        modifier = Modifier
                            .width(18.dp)
                            .height(25.dp)
                    )

                    TextComposable(
                        textValue = stringResource(R.string.indrapuram),
                        colorValue = Color.Black,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier.padding(
                            start = 8.dp,
                            end = 5.dp

                        )
                    )
                    TextComposable(
                        textValue = "|",
                        colorValue = Color.Gray.copy(alpha = .5f),
                        fontsize = 16.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(end = 5.dp)
                    )
                    TextComposable(
                        textValue = "2.0 kms",
                        colorValue = Color.Black,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal
                    )

                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color.Green.copy(alpha = .1f))
                        .height(50.dp), verticalAlignment = Alignment.CenterVertically

                ) {
                    Image(
                        painterResource(id = R.drawable.back_btn),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 22.dp, end = 10.dp)
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(60.dp)
                            )
                            .height(30.dp)
                            .width(30.dp)
                            .padding(5.dp)

                    )

                    TextComposable(
                        textValue = stringResource(R.string.get_free_delivery_order_above_kd_200),
                        colorValue = Color.Black.copy(alpha = .7f),
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal
                    )
                }

                Spacer(modifier = Modifier.height(125.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),

                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextComposable(
                        textValue = stringResource(R.string.recommended),
                        colorValue = Color.Black,
                        fontsize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))
                LazyRow(
                    modifier = Modifier.padding(start = 10.dp)
                ) {
                    items(count = 5) { index ->
                        RecommendedItem() {
                            context.startActivity(Intent(context, Screen.Home::class.java))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Divider(
                    color = Color.Gray.copy(alpha = .1f), modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                )
                Spacer(modifier = Modifier.height(20.dp))
                TextComposable(
                    textValue = stringResource(R.string.appetizers),
                    colorValue = Color.Black,
                    fontsize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 20.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .heightIn(max = 2000.dp)
                ) {
                    items(count = 5) { index ->
                        AppetizerComposable()
                    }
                }


            }
        }

        FloatingActionButton(
            onClick = {
                showDialog.value = true
            },
            modifier = Modifier
                .padding(bottom = 20.dp)
                .align(Alignment.BottomCenter),
            shape = RoundedCornerShape(30.dp),
            containerColor = Color.Green.copy(alpha = .7f),
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 4.dp
            )
        ) {
            Icon(Icons.Default.Send, contentDescription = null, tint = Color.White)
        }
    }
}

