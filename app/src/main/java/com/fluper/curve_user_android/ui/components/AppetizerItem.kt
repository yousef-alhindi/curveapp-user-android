package com.vickyneji.curvedemoui.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.fluper.curve_user_android.ui.composable.TextComposable

@Preview
@Composable
fun AppetizerComposable(
) {
    Card(
        shape = RoundedCornerShape(6.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        ), colors = CardDefaults.cardColors(
            containerColor = Color.White
        ), modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(top = 10.dp)


    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
        ) {

            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = 12.dp, top = 10.dp
                        ),

                    ) {
                    Image(
                        painter = painterResource(id = R.drawable.radio_active),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(end = 6.dp)
                            .height(16.dp)
                            .width(16.dp)
                    )
                    TextComposable(
                        textValue = stringResource(R.string.matar_panner),
                        colorValue = Color.Black,
                        fontsize = 12.sp,
                        fontWeight = FontWeight.SemiBold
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
                            text = stringResource(R.string._1_most_liked), style = TextStyle(
                                color = Color.Black, fontSize = 8.sp
                            ), modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))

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
                            text = "100% (67)", style = TextStyle(
                                color = Color.Black, fontSize = 8.sp
                            ), modifier = Modifier.padding(
                                top = 5.dp, bottom = 5.dp, end = 8.dp, start = 4.dp
                            )
                        )
                    }

                }

                Spacer(modifier = Modifier.height(8.dp))
                TextComposable(
                    textValue = "KWD 120",
                    colorValue = Color.Black,
                    fontsize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 8.dp)
                ) {
                    TextComposable(
                        textValue = stringResource(R.string.protein),
                        colorValue = Color.Gray,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Light
                    )

                    TextComposable(
                        textValue = "14g",
                        colorValue = Color.Black.copy(alpha = .7f),
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier.padding(start = 2.dp)
                    )

                    TextComposable(
                        textValue = "|",
                        colorValue = Color.Gray.copy(alpha = .5f),
                        fontsize = 16.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(horizontal = 5.dp)
                    )

                    TextComposable(
                        textValue = stringResource(R.string.carbs),
                        colorValue = Color.Gray,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Light
                    )

                    TextComposable(
                        textValue = "32g",
                        colorValue = Color.Black.copy(alpha = .7f),
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier.padding(start = 2.dp)
                    )

                    TextComposable(
                        textValue = "|",
                        colorValue = Color.Gray.copy(alpha = .5f),
                        fontsize = 16.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(horizontal = 5.dp)
                    )

                    TextComposable(
                        textValue = stringResource(R.string.fat),
                        colorValue = Color.Gray,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Light
                    )

                    TextComposable(
                        textValue = "14g",
                        colorValue = Color.Black.copy(alpha = .7f),
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier.padding(start = 2.dp)
                    )


                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = 8.dp, bottom = 5.dp)
                ) {
                    TextComposable(
                        textValue = stringResource(R.string.more),
                        colorValue = Color.Black,
                        fontsize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        )

                    Icon(
                        Icons.Default.KeyboardArrowRight, contentDescription = null,
                        modifier = Modifier
                            .height(18.dp)
                            .width(18.dp)
                            .padding(top = 2.dp),
                    )
                }
            }

            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.image_restaurant),
                    contentDescription = null,
                    modifier = Modifier
                        .height(80.dp)
                        .width(80.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    contentScale = ContentScale.Crop,
                    )
                Image(painter = painterResource(id = R.drawable.add_profile)
                    , contentDescription =null,
                    modifier= Modifier
                        .align(Alignment.BottomCenter)
                        .height(28.dp)
                        .width(28.dp)
                        .offset(y = 12.dp)
                    )
            }
        }
    }
}