package com.fluper.curve_user_android.ui.bottom_sheet

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentEnforcement
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.util.Constant
import com.fluper.curve_user_android.ui.composable.TextComposable

@OptIn(ExperimentalMaterial3Api::class)
@Composable()
fun AddItemBottomSheet(setShowBottomSheet: (Boolean) -> Unit) {

    val booleanStateList = remember {
        mutableStateListOf<Boolean>().apply {
            repeat(Constant.items.size) { add(false) }
        }
    }

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false,


    )
    ModalBottomSheet(
        onDismissRequest = {
            setShowBottomSheet(false)

        },
        dragHandle = null,
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White,
        sheetState = sheetState,

        )
    {
        Box(
            modifier = Modifier
                .background(color = Color.White)
                .fillMaxWidth()
                .wrapContentHeight()
        ) {
            Image(
                painter = painterResource(id = R.drawable.image_restaurant),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .height(214.dp)
                    .fillMaxWidth()
            )

            Icon(Icons.Default.KeyboardArrowLeft,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(
                        start = 16.dp, top = 10.dp
                    )
                    .width(25.dp)
                    .height(25.dp)
                    .clickable {
                        setShowBottomSheet(false)
                    }


            )
        }
        Spacer(modifier = Modifier.height(19.dp))
        TextComposable(
            textValue = stringResource(R.string.matar_paneer),
            colorValue = Color.Black,
            fontsize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 20.dp)

        )
        Spacer(modifier = Modifier.height(6.dp))

        TextComposable(
            textValue = stringResource(R.string._650_cal),
            colorValue = Color.Gray.copy(alpha = .5f),
            fontsize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(start = 20.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))

        TextComposable(
            textValue = stringResource(R.string.kwd_210),
            colorValue = Color.Black,
            fontsize = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.padding(start = 20.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))

        TextComposable(
            textValue = "Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna.",
            colorValue = Color.Gray.copy(alpha = .7f),
            fontsize = 12.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.padding(horizontal = 20.dp),
            lineHeight = 14.sp
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp)
        ) {
            TextComposable(
                textValue = stringResource(R.string._1_most_liked),
                colorValue = Color.Green,
                fontsize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )

            TextComposable(
                textValue = "|",
                colorValue = Color.Gray.copy(alpha = .5f),
                fontsize = 16.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier.padding(horizontal = 5.dp)
            )

            Icon(
                Icons.Default.ThumbUp,
                contentDescription = null,
                tint = Color.Gray.copy(alpha = .7f),
                modifier = Modifier.padding(horizontal = 5.dp)
            )
            TextComposable(
                textValue = stringResource(R.string._100_67),
                colorValue = Color.Black.copy(alpha = .7f),
                fontsize = 12.sp,
                fontWeight = FontWeight.Normal
            )

        }
        Divider(
            color = Color.Gray.copy(alpha = .1f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp, horizontal = 20.dp)
                .height(8.dp)
        )

        TextComposable(
            textValue = stringResource(R.string.customization),
            colorValue = Color.Black,
            fontsize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(
                start = 20.dp,
                end = 20.dp,
                bottom = 20.dp
            )
        )

        LazyColumn() {
            items(count = Constant.items.size) { index ->
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,


                        ) {
                        CompositionLocalProvider(LocalMinimumInteractiveComponentEnforcement provides false) {
                            Checkbox(
                                checked = booleanStateList[index],
                                onCheckedChange = {
                                    booleanStateList[index] = it
                                },
                            )
                        }


                        TextComposable(
                            textValue = Constant.items[index].title,
                            colorValue = Color.Black,
                            fontsize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            modifier = Modifier.padding(start = 14.dp)
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        TextComposable(
                            textValue = "KWD ${Constant.items[index].price}",
                            colorValue = Color.Black,
                            fontsize = 12.sp,
                            fontWeight = FontWeight.Normal
                        )
                    }


                    Divider(
                        color = Color.Gray.copy(alpha = .1f),
                        thickness = 1.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 20.dp, vertical =
                                    12.dp
                            )
                    )

                }
            }
        }

        Card(
            elevation = CardDefaults.elevatedCardElevation(
                defaultElevation = 5.dp,

                ), modifier = Modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(75.dp)
            ) {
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

                Button(
                    onClick = {

                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Green
                    ),
                    modifier = Modifier
                        .width(180.dp)
                        .height(50.dp)
                ) {
                    TextComposable(
                        textValue = stringResource(R.string.add_item),
                        colorValue = Color.White,
                        fontsize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}