package com.vickyneji.curvedemoui.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.composable.TextComposable

@Preview()
@Composable
fun CartItem() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(color = Color.White),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.image_restaurant),
            contentDescription = null,
            modifier = Modifier
                .height(72.dp)
                .width(72.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop


        )

        Column(
            modifier = Modifier.padding(start = 12.dp)

        ) {
            TextComposable(
                textValue = "Matar Paneer",
                colorValue = Color.Black,
                fontsize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextComposable(
                    textValue = stringResource(R.string.customize),
                    colorValue = Color.Gray,
                    fontsize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier.padding(top = 5.dp, end = 8.dp, bottom = 5.dp)
                )
                Icon(
                    Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.Green
                )

            }

            TextComposable(
                textValue = "KD 200",
                colorValue = Color.Black,
                fontsize = 12.sp,
                fontWeight = FontWeight.Bold
            )

        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(start = 20.dp)
                .border(
                    width = 1.dp, color = Color.Gray.copy(alpha = .2f),
                    shape = RoundedCornerShape(5.dp)
                )

        ) {
            TextComposable(
                textValue = "-",
                colorValue = Color.White,
                fontsize = 20.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .padding(
                        top = 7.dp,
                        bottom = 7.dp, start = 6.dp
                    )
                    .background(color = Color.Green)
                    .padding(horizontal = 5.dp)


            )

            TextComposable(
                textValue = "1",
                colorValue = Color.Black,
                fontsize = 20.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(horizontal = 10.dp)
            )

            TextComposable(
                textValue = "+",
                colorValue = Color.White,
                fontsize = 20.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .padding(
                        top = 7.dp,
                        bottom = 7.dp, end = 6.dp
                    )
                    .background(color = Color.Green)
                    .padding(horizontal = 5.dp)

            )
        }



    }
}