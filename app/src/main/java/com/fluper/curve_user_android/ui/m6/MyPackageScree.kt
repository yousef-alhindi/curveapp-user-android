package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.m3.lineView
import com.fluper.curve_user_android.ui.m8.GroceryScreen
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel

@Composable
fun MyPackageScree(foodPackageViewModel: FoodPackageViewModel, navController: NavHostController,viewModel: M1ViewModel,gymViewModel: GymViewModel) {

    val context = LocalContext.current
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        (context as Activity).window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }
    (context as Activity).window.statusBarColor = ContextCompat.getColor(context as Activity, R.color.hhhh)
    viewModel.showBottomBar.value=true
    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {
        Column(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)) {
            Column(
                modifier = Modifier
                    .padding(top = 40.dp)
                    .fillMaxWidth()
                    .background(color = Color.White)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text(text = stringResource(R.string.my_package),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                    }
                }
            }

            CustomPackageTabs(navController,foodPackageViewModel,context,viewModel,gymViewModel)
        }
    }
}

@Composable
fun CustomPackageTabs(navHostController: NavHostController, viewModel: FoodPackageViewModel, context: Activity,orderViewModel: M1ViewModel,gymViewModel: GymViewModel) {
    var selectedType = 1
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabTitles = listOf(stringResource(R.string.food_package), stringResource(R.string.gym_package))
    var selectedPos by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)) {
            tabTitles.forEachIndexed { pos, title ->
                Column(modifier = Modifier
                    .weight(1f)
                    .clickable {
                        selectedPos = pos
                        selectedType = pos
                        viewModel.selectedPackageScreen.value = pos
                    },
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    androidx.compose.material.Text(
                        text = title,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(vertical = 15.dp),
                        color = if (viewModel.selectedPackageScreen.value == pos) Color(0XFF333333) else Color(0XFF333333).copy(alpha = 0.3f),
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)))

                    if (viewModel.selectedPackageScreen.value == pos) {
                        HorizontalDivider(modifier = Modifier.fillMaxWidth(0.5f),
                            thickness = 2.dp,
                            color = Color(0XFF33BD8C))
                    }
                }
            }
        }

        lineView(modifier1 = Modifier.fillMaxWidth(), 1.dp)
        when (viewModel.selectedPackageScreen.value) {
            0 -> FoodPackageTabScreen(navHostController,viewModel,context,orderViewModel)
            1 -> GymPackageScreen(navHostController,viewModel,gymViewModel)
        }
    }
}
