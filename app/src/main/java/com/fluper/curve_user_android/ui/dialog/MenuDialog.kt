package com.vickyneji.curvedemoui.ui.dialog

import android.view.Gravity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogWindowProvider
import com.fluper.curve_user_android.ui.composable.TextComposable


@Composable()
fun MenuDialog(setShowDialog: (Boolean) -> Unit) {
    Dialog(onDismissRequest = {
        setShowDialog(false)
    },

    ) {
        (LocalView.current.parent as DialogWindowProvider).apply {
            window.setGravity(Gravity.BOTTOM)
            window.attributes = window.attributes.apply {
                y = 50
            }
        }
        Box(
            modifier = Modifier
                .background(color = Color.White)
                .width(190.dp)
                .wrapContentHeight()
                .clip(shape = RoundedCornerShape(12.dp))
                .padding(end = 12.dp)


            ,


        ) {

            LazyColumn {
                items(count = 10) { index ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                start = 12.dp,
                                end = 12.dp,
                                top = 8.dp
                            ),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TextComposable(
                            textValue = "Maggie",
                            colorValue = Color.Black.copy(alpha = .7f),
                            fontsize = 12.sp,
                            fontWeight = FontWeight.Normal
                        )
                        TextComposable(
                            textValue = "3",
                            colorValue = Color.Black.copy(alpha = .7f),
                            fontsize = 12.sp,
                            fontWeight = FontWeight.Normal
                        )


                    }
                }
            }

        }
    }
}