package com.vickyneji.curvedemoui.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R


@Composable
fun RecommendedItem(onAddClicked:()->Unit) {
    Card(
        modifier = Modifier
            .padding(end = 12.dp)
            .width(190.dp)
            .height(250.dp)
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
                .fillMaxSize()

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
                        .clickable {
                            onAddClicked()
                        }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .fillMaxSize()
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

                Row {


                    Row(
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .background(
                                color = Color.Gray.copy(alpha = .3f),
                                shape = RoundedCornerShape(25.dp)
                            )

                    ) {
                        Text(
                            text = stringResource(R.string._1_most_liked),
                            style = TextStyle(
                                color = Color.Black,
                                fontSize = 8.sp
                            ),
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .background(
                                color = Color.Gray.copy(alpha = .3f),
                                shape = RoundedCornerShape(25.dp)
                            ), verticalAlignment = Alignment.CenterVertically

                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.match_request_dislike),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .height(11.dp)
                                .width(11.dp)

                        )
                        Text(
                            text = "100% (67)",
                            style = TextStyle(
                                color = Color.Black,
                                fontSize = 8.sp
                            ),
                            modifier = Modifier.padding(
                                top = 5.dp,
                                bottom = 5.dp,
                                end = 8.dp,
                                start = 4.dp
                            )
                        )
                    }

                }

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "KWD 210",
                    style = TextStyle(
                        color = Color.Black,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold
                    ), modifier = Modifier.padding(start = 10.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Lorem ipsum delor Lorem ipsum de...  ",
                        style = TextStyle(
                            color = Color.Gray,
                            fontSize = 8.sp
                        ),

                        )

                    Text(
                        text = stringResource(R.string.more), style = TextStyle(
                            color = Color.Black,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }


            }


        }


    }

}