package com.fluper.curve_user_android.ui.m5

import android.app.Activity
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.IconButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.res.stringResource
import com.fluper.curve_user_android.request.SurveyModelRequest
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import kotlinx.coroutines.launch


@Composable
fun SurveyThirdStepScreen(context: Activity, navHostController: NavHostController,viewModel: FoodPackageViewModel) {
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    var height by remember { mutableStateOf(5) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(top = 40.dp)) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween) {
            Box(modifier = Modifier
                .clickable {
                    backDispatcher?.onBackPressed()
                }
                .padding()) {
                Image(painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back Button",
                    modifier = Modifier.size(18.dp))
            }

            Text(text = stringResource(R.string.survey),
                color = Color(0xFF333333),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

            Text(text = "",
                color = Color(0xFF333333),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

        }

        Divider(modifier = Modifier
            .fillMaxWidth()
            .height(1.dp), color = Color.White)

        Column(modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp, start = 16.dp, end = 16.dp)) {
            Text(
                text = stringResource(R.string.physical_information),
                color = Color(0xFF33BD8C),
                fontSize = 20.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                horizontalArrangement = Arrangement.Absolute.SpaceBetween,
                modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.let_s_get_to_know_you_better),
                    color = Color(0xFF9D9D9D),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                Text(
                    text = stringResource(R.string.step_3_5),
                    color = Color(0xFF33BD8C),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
            }
            Spacer(modifier = Modifier.height(15.dp))
            Image(painter = painterResource(id = R.drawable.stage_three), contentDescription = null)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.Absolute.SpaceBetween,
                modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.my_height),
                    color = Color(0xFF33BD8C),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                Box(
                    modifier = Modifier
                        .width(50.dp)
                        .height(30.dp)
                        .background(color = Color(0xFFF6F6F6))) {
                    Text(
                        text = "cm",
                        color = Color(0xFF33BD8C),
                        fontSize = 10.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.align(Alignment.Center),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            ScrollableRulerScaleInCm(modifier = Modifier.padding(start = 8.dp, end = 8.dp), minValue = 100, maxValue = 300){newWeight->
                height=newWeight
            }

            Spacer(modifier = Modifier.weight(1f))
            Row(modifier = Modifier
                .padding(top = 8.dp, bottom = 8.dp, start = 16.dp, end = 16.dp)
                .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {backDispatcher?.onBackPressed()
                    },
                    modifier = Modifier
                        .width(150.dp)
                        .weight(1f),
                    shape = RoundedCornerShape(20.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = Color(0XFFEEEEEE)),
                    contentPadding = PaddingValues(10.dp)) {
                    Text(text = stringResource(R.string.back),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color.Black)
                }

                Button(
                    onClick = {
                        viewModel.surveyHeight.value = height.toString()
                        if(!viewModel.surveyHeight.value.isNullOrEmpty()) {
                            navHostController.navigate("survey_fourth_screen")
                        }else{
                            showToastC(context, context.getString(R.string.please_add_height))
                        }
                    },
                    modifier = Modifier
                        .width(150.dp)
                        .weight(1f),
                    shape = RoundedCornerShape(20.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = Color(0XFF33BD8C)),
                    contentPadding = PaddingValues(10.dp)) {
                    Text(text = stringResource(R.string.next),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color.White)
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ScrollableRulerScaleInCm(modifier: Modifier = Modifier,
                             minValue: Int = 10,
                             maxValue: Int = 300,
                             step: Int = 1,
                             onWeightChange: (Int) -> Unit ) {
    val lazyListState = rememberLazyListState(initialFirstVisibleItemIndex = (maxValue - minValue) / 2)
    var currentWeight by remember { mutableStateOf((maxValue + minValue) / 2) }
    val coroutineScope = rememberCoroutineScope()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(460.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Image(painter = painterResource(id = R.drawable.minus), contentDescription = null,
            modifier= Modifier
                .padding(bottom = 18.dp)
                .align(Alignment.CenterVertically)
                .clickable {
                    coroutineScope.launch {
                        lazyListState.animateScrollToItem(
                            (lazyListState.firstVisibleItemIndex - 1).coerceAtLeast(0)
                        )
                    }
                })

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .align(Alignment.CenterVertically)
                .padding(bottom = 18.dp)) {
            Text(
                text = "${currentWeight} cm",
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                color = Color(0xFF33BD8C)
            )
        }


        Image(painter = painterResource(id = R.drawable.plus), contentDescription =null,
            modifier= Modifier
                .padding(bottom = 18.dp)
                .align(Alignment.CenterVertically)
                .clickable {
                    coroutineScope.launch {
                        lazyListState.animateScrollToItem(
                            (lazyListState.firstVisibleItemIndex + 1).coerceAtMost((maxValue - minValue) / step)
                        )
                    }
                })
        Box(modifier = Modifier
            .fillMaxHeight()
            .width(80.dp)) {
            Box(modifier = Modifier
                .align(Alignment.CenterEnd)
                .height(2.dp)
                .width(30.dp)
                .background(Color(0xFF33BD8C)))

            LazyColumn(state = lazyListState,
                contentPadding = PaddingValues(vertical = 210.dp),
                modifier = Modifier.align(Alignment.CenterEnd)) {
                items((maxValue - minValue) / step + 1) { index ->
                    val value = minValue + (index * step)
                    Log.d("TAG", "ScrollableRulerScaleInCm: $value")
                    val isCenter = (lazyListState.firstVisibleItemIndex == index)

                    LaunchedEffect(lazyListState.firstVisibleItemIndex) {
                        if (lazyListState.firstVisibleItemIndex == index) {
                            Log.d("TAG", "ScrollableRulerScaleInCm: Weight $value,$currentWeight")
                            currentWeight = value
                            onWeightChange(currentWeight)
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .padding(vertical = 4.dp)
                            .width(60.dp)) {
                        Canvas(modifier = Modifier.size(width = 30.dp, height = 2.dp)) {
                            val lineWidth = when {
                                value % 5 == 0 -> size.width // Longer line for multiples of 5
                                else -> size.width * 0.5f // Normal line for other values
                            }

                            val color = if (isCenter) Color(0xFF33BD8C) else Color(0xFF33BD8C)
                            drawLine(
                                color = color,
                                start = Offset(0f, 0f),
                                end = Offset(lineWidth, 0f),
                                strokeWidth = if (isCenter) 6f else 3f
                            )
                        }

                        if (value % 5 == 0) {
                            Text(text = "$value",
                                fontSize = 10.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                color = if (isCenter) Color(0xFF33BD8C) else Color(0xFF33BD8C))
                        }
                    }
                }
            }
        }
    }
}

