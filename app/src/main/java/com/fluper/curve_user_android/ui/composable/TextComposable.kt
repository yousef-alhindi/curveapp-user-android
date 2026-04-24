package com.fluper.curve_user_android.ui.composable


import android.graphics.fonts.FontFamily
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text

@Composable
fun TextComposable(
    textValue: String, modifier: Modifier?=Modifier,
    colorValue: Color,
    fontsize: TextUnit,
    fontWeight: FontWeight,
    lineHeight:TextUnit=16.sp
) {
    if (modifier != null) {
        Text(text = textValue,
            color = colorValue,
            fontSize=fontsize,
            modifier = modifier,
            fontWeight = fontWeight,
            lineHeight = lineHeight
        )
    }
}
