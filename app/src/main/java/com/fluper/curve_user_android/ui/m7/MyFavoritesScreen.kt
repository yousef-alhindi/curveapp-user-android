package com.fluper.curve_user_android.ui.m7

import android.app.Activity
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.m3.lineView
import com.fluper.curve_user_android.ui.m8.GymFavScreen
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.fluper.curve_user_android.viewmodel.SupplementsViewModel

@Composable
fun MyFavouritesScreen(
    foodPackageViewModel: FoodPackageViewModel,
    navController: NavHostController,
    viewModel: M1ViewModel,
    supplementsViewModel: SupplementsViewModel,
    gymViewModel: GymViewModel
) {
    val context = LocalContext.current
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        (context as Activity).window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
        )
    } else {
        @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    (context as Activity).window.statusBarColor =
        ContextCompat.getColor(context as Activity, R.color.hhhh)

    BackHandler {
        navController.popBackStack()
    }
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFF6F6F6))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xFFF6F6F6))
        ) {
            Column(
                modifier = Modifier
                    .padding(top = 40.dp)
                    .fillMaxWidth()
                    .background(color = Color(0xFFF6F6F6))
            )
            {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.back_btn),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .clickable {
                                navController.popBackStack()
                            }
                            .height(34.dp)
                            .width(34.dp)

                    )
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = stringResource(R.string.favorites),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                        )
                    }
                }
            }

            CustomPackageTabs(
                navController,
                foodPackageViewModel,
                context,
                viewModel,
                supplementsViewModel,
                gymViewModel
            )
        }
    }
}

@Composable
fun CustomPackageTabs(
    navHostController: NavHostController,
    viewModel: FoodPackageViewModel,
    context: Activity,
    orderViewModel: M1ViewModel,
    supplementsViewModel: SupplementsViewModel,
    gymViewModel: GymViewModel
) {
    var selectedType = 1
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabTitles = listOf(stringResource(R.string.foods),stringResource(R.string.supplements), stringResource(R.string.gym_membership), stringResource(R.string.food_package) /*"Groceries"*/)
    var selectedPos by remember { mutableStateOf(0) }

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF6F6F6))
    ) {
        itemsIndexed(tabTitles) { pos, title ->
            Column(
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .clickable {
                        selectedPos = pos
                        selectedType = pos
                    },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                androidx.compose.material.Text(
                    text = title,
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(vertical = 15.dp),
                    color = if (selectedPos == pos) Color(0XFF333333) else Color(0XFF333333).copy(
                        alpha = 0.3f
                    ),
                    fontFamily = FontFamily(Font(R.font.montserrat_medium))
                )
                if (selectedPos == pos) {
                    HorizontalDivider(
                        thickness = 2.dp,
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .width(40.dp)
                            .height(4.dp),
                        color = Color(0XFF33BD8C)
                    )
                }
            }
        }
    }

    when (selectedPos) {
        0 -> FoodFavScreen(navHostController, viewModel, context, orderViewModel)
        1 -> SupplementsFavScreen(
            navHostController,
            viewModel,
            context,
            orderViewModel,
            supplementsViewModel
        )

        2 -> GymFavScreen(navHostController, viewModel, context, orderViewModel, gymViewModel)
        3 -> FoodPackageFavScreen(navHostController, viewModel, context, orderViewModel)
        4 -> GymFavScreen(navHostController, viewModel, context, orderViewModel, gymViewModel)
    }
}
