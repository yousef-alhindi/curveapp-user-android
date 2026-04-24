package com.fluper.curve_user_android.util

import android.app.Activity
import android.icu.text.ListFormatter.Width
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R

@Composable
 fun topUi(title:String,context:Activity) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Color(0xFF24553B)),
        verticalAlignment = Alignment.CenterVertically // Vertically center align the contents of the row
    )
    {
        Image(
            modifier = Modifier
                .padding(start = 30.dp)
                .clickable {
                    context.finish()
                },
            painter = painterResource(id = R.drawable.back_btn),
            contentDescription = "back"
        )
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            style = TextStyle(
                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                fontSize = 16.sp,
                color = Color(0xFFFFC82B)
            ),
            textAlign = TextAlign.Center // Center the text horizontally within the space it occupies
        )

    }


}

@Composable
fun RatingBars(
    rating: Float,
    maxRating: Int = 5,
    iconResId: Int,
    iconSize: Dp
) {
    Row {
        repeat(maxRating) { index ->
           if (index < rating) {

                Image(
                    painter = painterResource(id = iconResId),
                    contentDescription = null, // You can provide a meaningful description
                    modifier = Modifier.size(iconSize)
                )
               Spacer(modifier =Modifier.width(5.dp))
            }

        }
    }
}

@Composable
fun dottedLine() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
    ) {
        val dashLength = 4.dp.toPx()
        val gapLength = 6.dp.toPx()
        val pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashLength, gapLength), 0f)
        drawLine(
            color = Color(0xFFF6F6F6),
            start = Offset(0f, 0f),
            end = Offset(size.width, 0f),
            pathEffect = pathEffect,
            strokeWidth = 2.dp.toPx()
        )
    }
}

@Composable
fun VerticalDashedLine() {
    Canvas(
        modifier = Modifier
            .width(1.dp) // This is the line width; adjust if necessary
            .height(40.dp)
    ) { // Height of the line
        val dashLength = 4.dp.toPx()
        val gapLength = 6.dp.toPx()
        val pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashLength, gapLength), 0f)
        drawLine(
            color = Color(0x80ffffff),
            start = Offset(size.width / 2, 0f), // Start in the middle at the top
            end = Offset(
                size.width / 2,
                size.height
            ), // Draw to the middle at the bottom, making it vertical
            pathEffect = pathEffect,
            strokeWidth = 1.dp.toPx() // This is the stroke width of the dash
        )
    }
}

