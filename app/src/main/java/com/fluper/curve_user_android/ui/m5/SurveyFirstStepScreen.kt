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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.SurveyModelRequest
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun SurveyFirstStepScreen(context: Activity, navHostController: NavHostController,viewModel: FoodPackageViewModel) {
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

    var loseWeight by remember { mutableStateOf(true) }
    var MaintainWeight by remember { mutableStateOf(false) }
    var GainWeight by remember { mutableStateOf(false) }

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
                text = stringResource(R.string.what_is_your_fitness_goal),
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
                    text = stringResource(R.string.step_1_5),
                    color = Color(0xFF33BD8C),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
            }
            Spacer(modifier = Modifier.height(15.dp))
            Image(
                painter = painterResource(id = R.drawable.stage_one), contentDescription = null)
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier = Modifier
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true
                    ) {
                        loseWeight = true
                        MaintainWeight = false
                        GainWeight = false
                    }
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                        color = if (loseWeight == true) Color(0xFFE8F8F2) else Color(
                            0xFFF6F6F6
                        ), shape = RoundedCornerShape(12.dp)
                    )
                    .border(
                        width = 0.5.dp,
                        color = if (loseWeight == true) Color(0xFF33BD8C) else Color(0xFFEBEBEB),
                        shape = RoundedCornerShape(12.dp)
                    ),
                verticalAlignment = Alignment.CenterVertically) {

                AsyncImage(
                    model = R.drawable.lose_weight_1,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .height(45.dp)
                        .width(45.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop)

                Column(modifier = Modifier
                    .padding(start = 30.dp)
                    .weight(1f)) {
                    Text(text = stringResource(R.string.lose_weight),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        color = Color(0xFF333333))

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(modifier = Modifier,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(text = stringResource(R.string.my_main_goal_is_to_shed_the_extra_weight_in_a_healthy_way),
                            fontSize = 10.sp,
                            modifier = Modifier.padding(end = 16.dp),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            color = Color(0xFF9D9D9D)) }
                }
            }

            Row(modifier = Modifier
                .clickable(
                    interactionSource = MutableInteractionSource(),
                    indication = null,
                    enabled = true
                ) {
                    loseWeight = false
                    MaintainWeight = true
                    GainWeight = false
                }
                .padding(top = 8.dp)
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    color = if (MaintainWeight == true) Color(0xFFE8F8F2) else Color(
                        0xFFF6F6F6
                    ), shape = RoundedCornerShape(12.dp)
                )
                .border(
                    width = 0.5.dp,
                    color = if (MaintainWeight == true) Color(0xFF33BD8C) else Color(0xFFEBEBEB),
                    shape = RoundedCornerShape(12.dp)
                ),
                verticalAlignment = Alignment.CenterVertically) {

                AsyncImage(
                    model = R.drawable.maintain_weight_1,//for seleceted lose_weight_d
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .height(45.dp)
                        .width(45.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop)

                Column(modifier = Modifier
                    .padding(start = 30.dp)
                    .weight(1f)) {
                    Text(
                        text = stringResource(R.string.maintain_weight),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        color = Color(0xFF333333))

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = stringResource(R.string.my_main_goal_is_to_shed_the_extra_weight_in_a_healthy_way),
                            fontSize = 10.sp,
                            modifier = Modifier.padding(end = 16.dp),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            color = Color(0xFF9D9D9D))
                    }
                }

            }

            Row(
                modifier = Modifier
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null,
                        enabled = true
                    ) {
                        loseWeight = false
                        MaintainWeight = false
                        GainWeight = true
                    }
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                        color = if (GainWeight == true) Color(0xFFE8F8F2) else Color(
                            0xFFF6F6F6
                        ), shape = RoundedCornerShape(12.dp)
                    )
                    .border(
                        width = 0.5.dp,
                        color = if (GainWeight == true) Color(0xFF33BD8C) else Color(0xFFEBEBEB),
                        shape = RoundedCornerShape(12.dp)
                    ),
                verticalAlignment = Alignment.CenterVertically) {

                AsyncImage(
                    model = R.drawable.gain_weight_1,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .height(45.dp)
                        .width(45.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop)

                Column(modifier = Modifier
                    .padding(start = 30.dp)
                    .weight(1f)) {
                    Text(
                        text = stringResource(R.string.gain_weight),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        color = Color(0xFF333333))

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = stringResource(R.string.my_main_goal_is_to_shed_the_extra_weight_in_a_healthy_way),
                            fontSize = 10.sp,
                            modifier = Modifier.padding(end = 16.dp),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            color = Color(0xFF9D9D9D))
                    }
                }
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
                    onClick = {backDispatcher?.onBackPressed()
                    },
                    modifier = Modifier
                        .width(150.dp)
                        .weight(1f),
                    shape = RoundedCornerShape(20.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = Color(0XFFEEEEEE)),
                    contentPadding = PaddingValues(10.dp)) {
                    Text(
                        text = "Back",
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color.Black)
                }

                Button(
                    onClick = {
                        var weight =""
                        if(loseWeight==true){
                            weight="weightLoss"
                        }else if(MaintainWeight==true){
                            weight="maintenance"
                        }else if(GainWeight==true){
                            weight="weightGain"
                        }

                        viewModel.surveyFitnessGoal.value = weight
                        if(!viewModel.surveyFitnessGoal.value.isNullOrEmpty()){
                            navHostController.navigate("survey_second_screen")
                        }else{
                            showToastC(context,"Select Fitness Goal")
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