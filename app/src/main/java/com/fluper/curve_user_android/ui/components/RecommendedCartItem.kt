package com.vickyneji.curvedemoui.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R

@Preview
@Composable
fun RecommendedCartItem() {
    Card(
        modifier = Modifier
            .padding(end = 12.dp)
            .width(150.dp)
            .wrapContentHeight()
            .background(
                color = Color.White,
                shape = RoundedCornerShape(
                    size = 10.dp
                )
            )
            , elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()

        ) {

            Box() {

                Image(
                    painter = painterResource(id = R.drawable.image_restaurant),
                    contentDescription = null,
                    modifier = Modifier
                        .height(150.dp)
                        .clip(
                            RoundedCornerShape(
                                topStart = 9.dp,
                                topEnd = 9.dp
                            )
                        ),
                    contentScale = ContentScale.Crop
                )

                Image(
                    painter = painterResource(id = R.drawable.add_profile),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .height(28.dp)
                        .width(28.dp)
                        .padding(end = 5.dp, bottom = 5.dp)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .background(color = Color.White)

            ) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.radio_active),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(end = 5.dp, start = 8.dp)
                            .height(14.dp)
                            .width(14.dp)


                    )
                    Text(
                        text = "Matar Panner",
                        style = TextStyle(
                            color = Color.Black,
                            fontSize = 12.sp
                        )
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "KWD 210",
                    style = TextStyle(
                        color = Color.Black,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold
                    ), modifier = Modifier.padding(start = 10.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))


            }


        }


    }

}