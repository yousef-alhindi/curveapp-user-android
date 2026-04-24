package com.fluper.curve_user_android.ui.m5

import android.app.Activity
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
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
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.FILTERSURVEY
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.calories
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity.Companion.goalKey
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurveyFivethStepScreen(context: Activity,
                           navHostController: NavHostController,
                           viewModel: FoodPackageViewModel
){
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    var isPopupVisible by remember { mutableStateOf(false) }
    var activitylevel by remember { mutableStateOf(0) }

    val itemList = listOf("I barely exercise or don't at all" to R.drawable.one_l,
        "I exercise 1 to 3 times a week" to R.drawable.two_l,
        "I exercise 4 to 6 times a week" to R.drawable.three_l,
        "I do daily intense workouts" to R.drawable.four_l)

    var selectedIndex by remember { mutableStateOf(0) }
    var  surveyI =""
    val surveyResponse by viewModel.surveyResponse.observeAsState()

    if (surveyResponse?.success==true){
        surveyResponse?.success=false
        isPopupVisible=true
        viewModel.caloricIntake.value= surveyResponse?.data?.caloricIntake.toString()?:""
        viewModel.goalKey.value= surveyResponse?.data?.goal.toString()?:""

        calories = surveyResponse?.data?.caloricIntake.toString()?:""
        goalKey= surveyResponse?.data?.goal.toString()?:""
        viewModel.mathcingPlans.value= surveyResponse?.data?.totalPackages.toString()?:""
    }

    if (isPopupVisible) {
        AlertDialog(
            onDismissRequest = { isPopupVisible = false },
            properties = DialogProperties(dismissOnClickOutside = false)) {
            Surface(modifier = Modifier
                .fillMaxWidth()
                .width(380.dp)
                .height(450.dp)
                .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color.White) {
                Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                    Box(modifier = Modifier.weight(1f)) {
                        Column(modifier = Modifier
                            .fillMaxWidth()
                            .padding()
                            .clickable { isPopupVisible = true },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(text = "Your ideal daily caloric intake",
                                color = Color(0xFF33BD8C),
                                fontSize = 18.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_bold)))
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = stringResource(R.string.here_s_what_we_think),
                                color = Color(0xFF333333),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                            )
                            Text(
                                text = stringResource(R.string.based_on_the_information_you_provided_you_should_not_exceed_the_below_daily_calorie_limit_to_reach_your_goals),
                                color = Color(0xFF9D9D9D),
                                fontSize = 11.sp,
                                modifier = Modifier.padding(start = 16.dp, end = 16.dp),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))
                            )
                            Spacer(modifier = Modifier
                                .height(10.dp)
                                .padding(start = 16.dp, end = 16.dp))

                            Row(
                                modifier = Modifier
                                    .padding(top = 8.dp, bottom = 8.dp, start = 16.dp, end = 16.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(120.dp)
                                        .background(
                                            color = Color(0xFFE8F8F2),
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .border(
                                            width = 0.5.dp,
                                            color = Color(0xFF33BD8C26),
                                            shape = RoundedCornerShape(12.dp)
                                        ),
                                    verticalArrangement = Arrangement.Center,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    Text(
                                        text = "${String.format("%.2f", surveyResponse?.data?.caloricIntake?:"0")}",
                                        color = Color(0xFF33BD8C),
                                        fontSize = 25.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                    )
                                    Text(text = "Cal/day",
                                        color = Color(0xFF33BD8C),
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = {
                                    isPopupVisible=false
                                    SharedPreference.get(context).selectType="calculated"
                                    SharedPreference.get(context).isLogin

                                    navHostController.navigate("food_screen") {
                                        popUpTo("food_screen") {
                                            inclusive = true
                                        }
                                    }
                                  //  navHostController.navigate("food_screen")
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(36.dp)
                                    .padding(start = 16.dp, end = 16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0XFF33BD8C))) {
                                Text(text = "Show all Restaurant", textAlign = TextAlign.Center,
                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                    fontSize = 14.sp,
                                    color = Color.White)
                            }
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(
                                text = "Explore ${String.format("%.2f", surveyResponse?.data?.caloricIntake?:"0")} Cal/day meal plans",
                                Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                color = Color(0xFF33BD8C),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 12.sp)
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding()
                            .height(20.dp)
                            .background(color = Color(0xFFF6F6F6))
                    ) {
                        Text(
                            text = "Matching Plans(${viewModel.mathcingPlans.value})",
                            textAlign = TextAlign.Center,
                            color = Color(0xFF9D9D9D),
                            fontSize = 12.sp,
                            modifier = Modifier
                                .padding(bottom = 8.dp)
                                .align(alignment = Alignment.Center),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular))
                        )
                    }
                }
            }
        }
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)
        .padding(top = 40.dp)) {
        Row(
            modifier = Modifier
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
                text = stringResource(R.string.tell_us_about_your_physical_activity),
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
                    text = stringResource(R.string.step_5_5),
                    color = Color(0xFF33BD8C),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
            }
            Spacer(modifier = Modifier.height(15.dp))
            Image(painter = painterResource(id = R.drawable.stage_five), contentDescription = null)
            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(modifier = Modifier.fillMaxWidth()){
                items(itemList.size) { index ->
                    val item =itemList.get(index)

                    if(index==0){
                        surveyI="lightlyActive"
                    }else if(index==1){
                        surveyI="moderatelyActive"
                    }else if(index==2){
                        surveyI ="veryActive"
                    }else {
                        surveyI="superActive"
                    }
                    val backgroundColor = if (selectedIndex == index) Color(0xFFE8F8F2) else Color(0xFFF6F6F6)
                    val borderColor = if (selectedIndex == index) Color(0xFF33BD8C) else Color(0xFFEBEBEB)

                    Row(
                        modifier = Modifier
                            .clickable {
                                selectedIndex = index
                            }
                            .padding(top = 8.dp)
                            .fillMaxWidth()
                            .height(100.dp)
                            .background(backgroundColor, shape = RoundedCornerShape(12.dp))
                            .border(
                                width = 0.5.dp,
                                color = borderColor,
                                shape = RoundedCornerShape(12.dp)
                            ),
                        verticalAlignment = Alignment.CenterVertically) {

                        AsyncImage(
                            model = item.second,
                            contentDescription = null,
                            modifier = Modifier
                                .padding(start = 16.dp)
                                .height(55.dp)
                                .width(45.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop)

                        Column(modifier = Modifier
                            .padding(start = 30.dp)
                            .weight(1f)) {
                            Text(
                                text = item.first,
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                color = Color(0xFF333333))

                        }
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
                    Text(text = "Back",
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = Color.Black)
                }

                Button(onClick = {
                    viewModel.surveyActivitylevel.value=surveyI
                    CustomLoader.showLoader(context)
                    viewModel.surveyCalculation(viewModel.surveyGender.value,viewModel.surveyAge.value,
                        viewModel.surveyHeight.value, viewModel.surveyWeight.value,
                        surveyI,viewModel.surveyFitnessGoal.value,BottomNavigationActivity.lng.toString(),BottomNavigationActivity.lat.toString(),SharedPreference.get(context).accessToken)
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
