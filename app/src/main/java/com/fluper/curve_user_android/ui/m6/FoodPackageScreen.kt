package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import android.content.Context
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel

@Composable
fun FoodPackageTabScreen(navHostController: NavHostController, viewModel: FoodPackageViewModel,context:Activity,orderviewmodel:M1ViewModel) {
    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {

        var selectedTab by remember { mutableStateOf(0) }

        Column(modifier = Modifier.background(color = Color.White)) {
            ActivePastTabs(selectedTab = selectedTab) { tab ->
                selectedTab = tab

            }

            Spacer(modifier = Modifier.height(16.dp))

            when (selectedTab) {
                0 -> ActiveScreen(navHostController,viewModel,context)
                1 -> PastScreen(navHostController,viewModel,orderviewmodel,context)
            }
        }
    }
}

@Composable
fun ActivePastTabs(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    val tabTitles = listOf(stringResource(R.string.active), stringResource(R.string.past))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp)
            .background(Color(0xFFEEEEEE), shape = RoundedCornerShape(8.dp))
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        tabTitles.forEachIndexed { index, title ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(2.dp))
                    .background(
                        if (index == selectedTab) Color(0xFFFFFFFF) else Color.Transparent
                    )
                    .clickable { onTabSelected(index) }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = title,
                    color = if (index == selectedTab) Color(0xFF333333) else Color(0xFF333333).copy(alpha = 0.6f),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
            }
        }
    }
}
