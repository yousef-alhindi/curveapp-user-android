package com.fluper.curve_user_android.ui.m8

import android.app.Activity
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m7.selectedProduct
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel

@Composable
fun GroceryScreen(
    context: Activity,
    navController: NavHostController,
    foodpackageViewmodel: FoodPackageViewModel,
    gymViewModel: GymViewModel) {

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFF7F7F7))
        .padding(top = 40.dp)) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        var selectedCategory by remember { mutableStateOf<String?>(null) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
        )
        {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color(0xFFF7F7F7))
            )
            {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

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
                        horizontalArrangement = Arrangement.Center
                    ) {
                        androidx.compose.material3.Text(
                            text =selectedCategory?:"Fruits",
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                        )
                    }
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color = Color.White)
                        .padding(top = 10.dp, bottom = 70.dp)
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .padding(bottom = 25.dp)
                            .weight(0.25f)
                            .fillMaxHeight()
                            .background(Color.White)
                    ) {
                        items(categories) { category ->
                            Column(
                                modifier = Modifier
                                    .clickable { selectedCategory = category }
                                    .padding(start = 12.dp, end = 8.dp)
                                    .fillMaxWidth()
                                    .fillMaxHeight()
                                    .background(Color.White),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(top = 8.dp)
                                        .fillMaxWidth()
                                        .height(85.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            color = if (selectedCategory == category) Color(
                                                0xFFEEEEEE
                                            ).copy(alpha = 0.5f) else Color.White,
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                        .clickable { selectedCategory = category }
                                ) {
                                    AsyncImage(model = R.drawable.grocery,
                                        contentDescription = null,
                                        contentScale = ContentScale.FillBounds,
                                        modifier = Modifier
                                            .size(width = 80.dp, height = 85.dp)
                                            .padding(8.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .clickable {
                                                selectedCategory = category
                                            })
                                }

                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    androidx.compose.material3.Text(
                                        text = category,
                                        style = TextStyle(
                                            color = if (selectedCategory == category) Color(0xFF33BD8C) else Color(0xFF333333),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                            textAlign = TextAlign.Center
                                        ),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 0.dp)
                                    )
                                }
                            }
                        }
                    }

                    Divider(
                        color = Color(0xFFF6F6F6),
                        modifier = Modifier
                            .width(3.dp)
                            .fillMaxHeight()
                            .shadow(
                                elevation = 4.dp, shape = RectangleShape,
                                clip = false
                            ))

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier
                            .weight(0.75f)
                            .fillMaxHeight()
                            .background(Color.White)
                    ) {
                        items(products) { product ->
                            Column(modifier = Modifier
                                .clickable {
                                }
                                .padding(start = if (0 == 0) 8.dp else 8.dp, end = 8.dp)
                                .width(181.dp)
                                .height(200.dp)
                                .background(
                                    color = Color.White, shape = RoundedCornerShape(
                                        topStart = 10.dp, topEnd = 10.dp
                                    )
                                ))
                            {
                                Box(modifier = Modifier
                                    .fillMaxWidth()
                                    .height(120.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        color = Color.White,
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = Color(0xFFECECEC),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .clickable {
                                    })
                                {
                                    AsyncImage(model = R.drawable.grocery,
                                        contentDescription = null,
                                        contentScale = ContentScale.FillBounds,
                                        modifier = Modifier
                                            .size(width = 130.dp, height = 120.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .clickable {
                                                navController.navigate("grocery_detail_add_cart_screen")
                                            })
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 0.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(start = 8.dp)
                                    ) {
                                        androidx.compose.material3.Text(
                                            text = product, style = TextStyle(
                                                color = Color(0xFF333333),
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold))
                                            ),
                                            modifier = Modifier.padding(
                                                start = 0.dp,
                                                top = 8.dp
                                            )
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))

                                        androidx.compose.material3.Text(
                                            text = stringResource(id = R.string.kg_,"3"),
                                            style = TextStyle(
                                                color = Color(0xFF9D9D9D), fontSize = 10.sp
                                            ),
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                            modifier = Modifier.padding()
                                        )
                                    }
                                    if ((0 ?: 0) > 0) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .background(
                                                    color = Color(0xFFFFFFFF),
                                                    shape = RoundedCornerShape(8.dp)
                                                )
                                                .border(
                                                    width = 1.dp,
                                                    color = Color(0xFFF5F5F5),
                                                    shape = RoundedCornerShape(
                                                        8.dp
                                                    )
                                                )
                                                .height(28.dp)
                                        ) {
                                            Image(painter = painterResource(
                                                id = R.drawable.subtract
                                            ),
                                                contentDescription = "subtract",
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .size(25.dp)
                                                    .clickable {

                                                    })

                                            androidx.compose.material3.Text(
                                                text = "3",//qty.toString(),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(
                                                    Font(R.font.montserrat_semibold)
                                                ),
                                                color = Color(0xFF333333),
                                                modifier = Modifier
                                            )

                                            Image(painter = painterResource(id = R.drawable.add),
                                                contentDescription = "add",
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .size(25.dp)
                                                    .clickable {

                                                    })
                                        }
                                    } else {
                                        Image(
                                            painter = painterResource(id = R.drawable.add_cart),
                                            contentDescription = "Add to cart",
                                            modifier = Modifier
                                                .padding(top = 8.dp)
                                                .size(25.dp)
                                                .clickable { /* Handle click */ }
                                        )
                                    }

                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 4.dp, start = 8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    androidx.compose.material3.Text(
                                        text = stringResource(id = R.string.kd_,"200".toString()),
                                        style = TextStyle(
                                            color = Color(0xFF333333),
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                        ),
                                        modifier = Modifier
                                    )
                                    Box(contentAlignment = Alignment.Center) {
                                        androidx.compose.material3.Text(
                                            text = stringResource(id = R.string.kd_,"400".toString()),
                                            style = TextStyle(
                                                color = Color(0xFF999999),
                                                fontSize = 10.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                            ),
                                            modifier = Modifier
                                        )
                                        Canvas(modifier = Modifier.matchParentSize()) {
                                            val textWidth = size.width
                                            val textHeight = size.height
                                            drawLine(
                                                color = Color(0xFF999999),
                                                start = Offset(0f, textHeight / 2),
                                                end = Offset(textWidth, textHeight / 2),
                                                strokeWidth = 1.dp.toPx()
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .padding(bottom = 25.dp)
                        .fillMaxWidth()
                        .height(56.dp)
                        .align(Alignment.BottomCenter),
                    contentAlignment = Alignment.Center
                ) {
                    androidx.compose.material3.Button(
                        onClick = {

                        },
                        colors = ButtonDefaults.buttonColors(colorResource(id = R.color.green)),
                        shape = CircleShape,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .padding(horizontal = 16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            androidx.compose.material3.Text(
                                text = stringResource(id = R.string.items_kd,"2","1000"),
                                color = Color.White,
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                modifier = Modifier.padding(start = 12.dp)
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(end = 12.dp)
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.view_cart),
                                    contentDescription = "Cart Icon",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                // Text "View Cart"
                                androidx.compose.material3.Text(
                                    text = stringResource(id = R.string.view_cart),
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                )
                            }
                        }
                    }
                }
            }

        }
    }
}


// Sample data for categories and products
val categories = listOf("Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices",
    "Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices","Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices",
    "Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices","Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices"
,"Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices")
val products = listOf("Lady Finger", "Tomato", "Cucumber", "Potato", "Onion",
    "Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices",
    "Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices",
    "Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices",
    "Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices",
    "Fresh Fruits", "Vegetables", "Herbs", "Sprouts", "Juices")
