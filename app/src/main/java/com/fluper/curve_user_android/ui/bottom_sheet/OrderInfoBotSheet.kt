package com.fluper.curve_user_android.ui.bottom_sheet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.composable.TextComposable

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun OrderInfoBotSheet(setInfoBotSheet: (shouldShow: Boolean) -> Unit) {

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false,
    )
    ModalBottomSheet(
        onDismissRequest = {
            setInfoBotSheet(false)
        },
        dragHandle = null,
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White,
        sheetState = sheetState,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(color = Color.Gray.copy(alpha = .2f))
            , verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                Icons.Default.KeyboardArrowLeft, contentDescription = null,
                tint = Color.Black,
                modifier = Modifier
                    .padding(start = 32.dp)
                    .height(25.dp)
                    .width(25.dp)
            )
            TextComposable(
                textValue = stringResource(R.string.billing_details),
                colorValue = Color.Black,
                fontsize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )

            TextComposable(
                textValue = "",
                colorValue = Color.Black,
                fontsize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(20.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 5.dp,

            ),
            shape = RoundedCornerShape(5.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier= Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextComposable(
                    textValue = stringResource(R.string.item_total),
                    colorValue = Color.Gray.copy(alpha = .8f),
                    fontsize = 12.sp,
                    fontWeight = FontWeight.Normal
                )

                TextComposable(
                    textValue = "KWD 400",
                    colorValue = Color.Black,
                    fontsize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier= Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextComposable(
                    textValue = stringResource(R.string.discount),
                    colorValue = Color.Gray.copy(alpha = .8f),
                    fontsize = 12.sp,
                    fontWeight = FontWeight.Normal
                )

                TextComposable(
                    textValue = "-KWD 40",
                    colorValue = Color.Red.copy(alpha = .7f),
                    fontsize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier= Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextComposable(
                    textValue = stringResource(R.string.delivery_fee),
                    colorValue = Color.Gray.copy(alpha = .8f),
                    fontsize = 12.sp,
                    fontWeight = FontWeight.Normal
                )

                TextComposable(
                    textValue = "KWD 10",
                    colorValue = Color.Black,
                    fontsize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Divider(
                thickness = 1.dp,
                color = Color.Gray.copy(alpha = .6f),
                modifier = Modifier.padding(vertical = 8.dp)

            )

            Row(
                modifier= Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, end = 12.dp, bottom = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextComposable(
                    textValue = stringResource(R.string.amount_to_pay),
                    colorValue = Color.Gray.copy(alpha = .8f),
                    fontsize = 12.sp,
                    fontWeight = FontWeight.Normal
                )

                TextComposable(
                    textValue = "KWD 370",
                    colorValue = Color.Black,
                    fontsize = 12.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

        }

    }
}