package com.fluper.curve_user_android.ui.m5

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.material3.Text
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.fluper.curve_user_android.R

@Composable
fun PhysicalInformationScreen(){
    ScrollableRulerScale(
        modifier = Modifier.padding(16.dp),
        minValue = 10,
        maxValue = 200
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ScrollableRulerScale(
    modifier: Modifier = Modifier,
    minValue: Int = 10,
    maxValue: Int = 200,
    step: Int = 1
) {
    val lazyListState = rememberLazyListState(initialFirstVisibleItemIndex = (maxValue - minValue) / 2)
    var currentWeight by remember { mutableStateOf((maxValue + minValue) / 2) }
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(250.dp).background(color = Color.White).padding(top = 40.dp)
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .height(80.dp)
                .width(2.dp)
                .background(Color(0xFF33BD8C)))


        LazyRow(
            state = lazyListState,
            contentPadding = PaddingValues(horizontal = 150.dp),
            modifier = Modifier.align(Alignment.Center)
        ) {

            items((maxValue - minValue) / step + 1) { index ->
                val value = minValue + (index * step)

                val isCenter = (lazyListState.firstVisibleItemIndex == index ||
                        lazyListState.firstVisibleItemIndex == index)//i remove +1

                // Detect the center item and update the current weight
                LaunchedEffect(lazyListState.firstVisibleItemIndex) {
                    if (lazyListState.firstVisibleItemIndex == index) {
                        Log.d("TAG", "ScrollableRulerScale:Weight $currentWeight")
                        currentWeight = value
                    }
                }


                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(horizontal = 8.dp)) {

                  /*  Canvas(modifier = Modifier.size(width = 5.dp, height = 30.dp)) {
                        val lineHeight = if (isCenter) size.height else size.height * 0.5f
                        val color = if (isCenter) Color(0xFF33BD8C) else Color(0xFF33BD8C)
                        drawLine(
                            color = color,
                            start = androidx.compose.ui.geometry.Offset(0f, 0f),
                            end = androidx.compose.ui.geometry.Offset(0f, lineHeight),
                            strokeWidth = if (isCenter) 6f else 3f
                        )
                    }*/

                    Canvas(modifier = Modifier.size(width = 0.dp, height = 30.dp)) {
                        val lineHeight = when {
                            value % 5 == 0 -> size.height// Increase height for multiples of 5
                            isCenter -> size.height * 0.8f // Slightly longer height for the center line
                            else -> size.height * 0.5f // Normal line height for other values
                        }

                        val color = if (isCenter) Color(0xFF33BD8C) else Color(0xFF33BD8C)
                        drawLine(
                            color = color,
                            start = androidx.compose.ui.geometry.Offset(0f, 0f),
                            end = androidx.compose.ui.geometry.Offset(0f, lineHeight),
                            strokeWidth = if (isCenter) 6f else 3f)
                    }

                    if (isCenter) {
                        Text(text = "$value",
                            fontSize = 10.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            color = Color(0xFF33BD8C))
                    } else {
                        Text(text = "$value",
                            fontSize = 10.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            color = Color(0xFF33BD8C))
                    }

                    if(isCenter) {
                        Image(painter = painterResource(id = R.drawable.pointer_v),
                            contentDescription = null)
                    }
                }
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp)
        ) {

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$currentWeight kg",
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                color = Color(0xFF33BD8C)
            )
        }
    }
}