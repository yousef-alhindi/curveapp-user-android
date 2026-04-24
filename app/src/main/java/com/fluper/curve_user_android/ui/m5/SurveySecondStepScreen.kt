package com.fluper.curve_user_android.ui.m5

import android.annotation.SuppressLint
import android.app.Activity
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.SurveyModelRequest
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import kotlinx.coroutines.launch

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun SurveySecondStepScreen(context: Activity, navHostController: NavHostController,viewModel: FoodPackageViewModel) {
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    var male by remember { mutableStateOf(true) }
    var female by remember { mutableStateOf(false) }
    var selectedAge by remember { mutableStateOf(26) }

    Column(modifier = Modifier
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
                Image(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back Button",
                    modifier = Modifier.size(18.dp))
            }

            Text(
                text = stringResource(R.string.survey),
                color = Color(0xFF333333),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))

            Text(
                text = "",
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
                text = stringResource(R.string.my_gender),
                color = Color(0xFF33BD8C),
                fontSize = 20.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                horizontalArrangement = Arrangement.Absolute.SpaceBetween,
                modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.let_s_get_to_know_you_better),
                    color = Color(0xFF9D9D9D),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                Text(
                    text = stringResource(R.string.step_2_5),
                    color = Color(0xFF33BD8C),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
            }
            Spacer(modifier = Modifier.height(15.dp))
            Image(painter = painterResource(id = R.drawable.stage_two), contentDescription = null)
            Spacer(modifier = Modifier.height(15.dp))
            Row(modifier = Modifier
                .padding(top = 8.dp, bottom = 8.dp, start = 0.dp, end = 0.dp)
                .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp))
            {
                Column(modifier = Modifier
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true
                    ) {
                        male = true
                        female = false
                    }
                    .weight(1f)
                    .height(120.dp)
                    .background(
                        color = if (male == true) Color(0xFFE8F8F2) else Color(0xFFF6F6F6),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .border(
                        width = 0.5.dp,
                        color = if (male == true) Color(0xFF33BD8C26) else Color(0xFFEBEBEB),
                        shape = RoundedCornerShape(12.dp)
                    ),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally) {

                    Image(painter = painterResource(id = R.drawable.male), contentDescription = null,
                        modifier = Modifier.size(30.dp))
                    Text(text = "Male", color = if(male==true)Color(0xFF33BD8C) else Color(0xFF333333), fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                }

                Column(modifier = Modifier
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true
                    ) {
                        male = false
                        female = true
                    }
                    .weight(1f)
                    .height(120.dp)
                    .background(
                        color = if (female == true) Color(0xFFE8F8F2) else Color(0xFFF6F6F6),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .border(
                        width = 0.5.dp,
                        color = if (female == true) Color(0xFF33BD8C26) else Color(0xFFEBEBEB),
                        shape = RoundedCornerShape(12.dp)
                    ),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally) {

                    Image(painter = painterResource(id = R.drawable.female), contentDescription = null,
                        modifier = Modifier.size(30.dp))
                    Text(text = "Female", color = if(female==true)Color(0xFF33BD8C) else Color(0xFF333333), fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.my_age),
                color = Color(0xFF33BD8C),
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
            Spacer(modifier = Modifier.height(10.dp))
//            AgePicker(selectedAge = selectedAge,
//                onAgeSelected = { newAge -> selectedAge = newAge })

            var selectedValue by remember { mutableStateOf(21) }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(330.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                VerticalNumberPicker(
                    minValue = 18,
                    maxValue = 100,
                    selectedValue = selectedValue,
                    onValueChange = { newValue -> selectedValue = newValue })
                Text(text = "Selected value: $selectedValue")
            }

            Spacer(modifier = Modifier.weight(1f))
            Row(
                modifier = Modifier
                    .padding(
                        top = 8.dp, bottom = 8.dp, start = 16.dp, end = 16.dp
                    )
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        backDispatcher?.onBackPressed()
                    },
                    modifier = Modifier
                        .width(150.dp)
                        .weight(1f),
                    shape = RoundedCornerShape(20.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = Color(0XFFEEEEEE)),
                    contentPadding = PaddingValues(10.dp)) {
                    Text(
                        text = stringResource(R.string.back),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color.Black)
                }

                Button(
                    onClick = {
                        var gender=""
                        if(male==true){
                            gender="men"
                        }else if(female==true){
                            gender="women"
                        }
                        viewModel.surveyGender.value=gender
                        viewModel.surveyAge.value=selectedValue.toString()
                        if(!viewModel.surveyGender.value.isNullOrEmpty()) {
                            navHostController.navigate("survey_third_screen")
                        }else{
                            showToastC(context,"Select Gender")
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


@Composable
fun VerticalNumberPicker(
    minValue: Int = 18,
    maxValue: Int = 100,
    selectedValue: Int,
    onValueChange: (Int) -> Unit
) {
    val list = (minValue..maxValue).toList()
    val listState = rememberLazyListState(
        initialFirstVisibleItemIndex = list.indexOf(selectedValue)
    )
    val coroutineScope = rememberCoroutineScope()
    val itemHeight = 50.dp

    // Get the density to convert Dp to Px
    val density = LocalDensity.current

    // Observe the selected index based on the centered position
    val centeredIndex = remember {
        derivedStateOf {
            val visibleItems = listState.layoutInfo.visibleItemsInfo
            if (visibleItems.isNotEmpty()) {
                val centerOffset = with(density) { itemHeight.toPx() / 2 }
                val centerItem = visibleItems.minByOrNull {
                    kotlin.math.abs(it.offset + it.size / 2 - listState.layoutInfo.viewportEndOffset / 2)
                }
                centerItem?.index ?: listState.firstVisibleItemIndex
            } else {
                listState.firstVisibleItemIndex
            }
        }
    }

    // Update the selected value based on the current centered index
    LaunchedEffect(centeredIndex.value) {
        val newSelectedValue = list[centeredIndex.value]
        if (newSelectedValue != selectedValue) {
            onValueChange(newSelectedValue)
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            items(list) { number ->
                Box(
                    modifier = Modifier
                        .height(itemHeight)
                        .fillMaxWidth()
                        .background(
                            if (number == selectedValue) Color(0xFFF6F6F6) else Color.Transparent,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable {
                            coroutineScope.launch {
                                val index = list.indexOf(number)
                                // Convert Dp to Px using density for centering
                                val halfItemHeightPx = with(density) { itemHeight.toPx() / 2 }
                                listState.animateScrollToItem(index, -halfItemHeightPx.toInt())
                                onValueChange(number)
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = number.toString())
                }
            }
        }

        Box(
            modifier = Modifier
                .height(itemHeight)
                .fillMaxWidth()
                .align(Alignment.Center)
                .background(Color.Transparent)
        )
    }
}





