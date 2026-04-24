package com.fluper.curve_user_android.ui

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fluper.curve_user_android.R

@Composable
fun AnimatedShimmer() {
    val shimmerColors = listOf(
        Color.LightGray.copy(alpha = 0.6f),
        Color.LightGray.copy(alpha = 0.2f),
        Color.LightGray.copy(alpha = 0.6f), )

    val transition = rememberInfiniteTransition(label = "")
    val translateAnim = transition.animateFloat(
        initialValue = 0f, targetValue = 1000f, animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse), label = "")

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value))

    ShimmerScreen(brush = brush)
}

@Composable
fun AnimatedShimmerItems() {
    val shimmerColors = listOf(
        Color.LightGray.copy(alpha = 0.6f),
        Color.LightGray.copy(alpha = 0.2f),
        Color.LightGray.copy(alpha = 0.6f), )

    val transition = rememberInfiniteTransition(label = "")
    val translateAnim = transition.animateFloat(
        initialValue = 0f, targetValue = 1000f, animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse), label = "")

    val brush = Brush.linearGradient(colors = shimmerColors, start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value))

    ShimmerItem(brush = brush)
}

@Composable
fun AnimatedShimmerOrder() {
    val shimmerColors = listOf(Color.LightGray.copy(alpha = 0.6f),
        Color.LightGray.copy(alpha = 0.2f), Color.LightGray.copy(alpha = 0.6f),)

    val transition = rememberInfiniteTransition(label = "")
    val translateAnim = transition.animateFloat(
        initialValue = 0f, targetValue = 1000f, animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing), repeatMode = RepeatMode.Reverse), label = "")

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value))

    OrderScreenT(brush = brush)
}

@Composable
fun AnimatedShimmerDetail() {
    val shimmerColors = listOf(
        Color.LightGray.copy(alpha = 0.6f),
        Color.LightGray.copy(alpha = 0.2f),
        Color.LightGray.copy(alpha = 0.6f), )

    val transition = rememberInfiniteTransition(label = "")
    val translateAnim = transition.animateFloat(
        initialValue = 0f, targetValue = 1000f, animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse), label = "")

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value))

    DetailScreen(brush)
}

@Composable
fun AnimatedShimmerDetailPackage() {
    val shimmerColors = listOf(
        Color.LightGray.copy(alpha = 0.6f),
        Color.LightGray.copy(alpha = 0.2f),
        Color.LightGray.copy(alpha = 0.6f), )

    val transition = rememberInfiniteTransition(label = "")
    val translateAnim = transition.animateFloat(
        initialValue = 0f, targetValue = 1000f, animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse), label = "")

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value))

    PackageDetailScreen(shimmerBrush = brush)
}

@Composable
fun AnimatedShimmerDetailPackageAdmin() {
    val shimmerColors = listOf(
        Color.LightGray.copy(alpha = 0.6f),
        Color.LightGray.copy(alpha = 0.2f),
        Color.LightGray.copy(alpha = 0.6f), )

    val transition = rememberInfiniteTransition(label = "")
    val translateAnim = transition.animateFloat(
        initialValue = 0f, targetValue = 1000f, animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse), label = "")

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value))

    PackageDetailScreenAdmin(shimmerBrush = brush)
}

@Composable
fun ShimmerScreen(brush: Brush) {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .background(brush = brush)
            .clip(RoundedCornerShape(12.dp)))

        Spacer(modifier = Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .padding(16.dp)
                .width(250.dp)
                .height(20.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(brush))

        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            repeat(3) {
                Column(
                    modifier = Modifier.padding(end = 15.dp),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(85.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(brush))

                    Spacer(modifier = Modifier.height(8.dp))
                    Box(modifier = Modifier
                            .height(15.dp)
                            .width(80.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(brush))
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            repeat(2) {
                Column(
                    modifier = Modifier, horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .width(140.dp)
                            .height(60.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(brush))

                    Spacer(modifier = Modifier.height(8.dp))

                    Box(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .height(15.dp)
                            .width(80.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(brush))
                }
            }
        }
        Spacer(modifier = Modifier.height(15.dp))
        Box(
            modifier = Modifier
                .padding(16.dp)
                .width(250.dp)
                .height(20.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(brush))
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            repeat(4) {
                Column(
                    modifier = Modifier.padding(end = 15.dp),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(75.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(brush))

                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .height(15.dp)
                            .width(80.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(brush))
                }
            }
        }
    }
}

@Composable
fun BottomBarShimmer(brush: Brush) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(brush)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            repeat(4) {
                Box(modifier = Modifier
                        .size(24.dp)
                        .clip(RectangleShape)
                        .background(brush))
                Spacer(modifier = Modifier.height(8.dp))
                Box(modifier = Modifier
                        .height(15.dp)
                        .width(60.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(brush))
            }
        }
    }
}

//second
@Composable
fun ShimmerItem(brush: Brush) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color.White, RoundedCornerShape(12.dp))) {

        Box(modifier = Modifier
                .fillMaxWidth()
                .height(135.dp)
                .background(brush, RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)))
        Spacer(modifier = Modifier.height(5.dp))
        Column(modifier = Modifier.padding()) {

            Spacer(
                modifier = Modifier
                    .height(20.dp)
                    .fillMaxWidth(0.7f)
                    .background(brush, RoundedCornerShape(4.dp)))
            Spacer(modifier = Modifier.height(5.dp))
            Spacer(
                modifier = Modifier
                    .height(20.dp)
                    .fillMaxWidth(0.5f)
                    .background(brush, RoundedCornerShape(4.dp)))
        }
        Divider(
            color = Color(0XFFE8E8E8),
            thickness = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp))
    }
}

@Composable
fun ShimmerGridItem(brush: Brush) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 10.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Spacer(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(brush))
        Spacer(modifier = Modifier.width(10.dp))
        Column(verticalArrangement = Arrangement.Center) {
            Spacer(
                modifier = Modifier
                    .height(20.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .fillMaxWidth(fraction = 0.7f)
                    .background(brush))
            Spacer(modifier = Modifier.padding(5.dp))
            Spacer(
                modifier = Modifier
                    .height(20.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .fillMaxWidth(fraction = 0.9f)
                    .background(brush))
        }
    }
}

@Composable
fun OrderScreenT(brush: Brush) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)) {
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier
                .height(20.dp)
                .width(150.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(brush))
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()) {
                items(4) {
                    ShimmerRestaurantCard(brush = brush)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(brush))
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(modifier = Modifier
                .height(20.dp)
                .width(150.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(brush))
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()) {
                items(4) {
                    ShimmerRestaurantCard(brush = brush)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(modifier = Modifier
                .height(20.dp)
                .width(150.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(brush))
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()) {
                items(4) {
                    ShimmerRestaurantCard(brush = brush)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}


//third
@Composable
fun OrderScren(brush: Brush) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)) {
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "", style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Shimmer for Restaurant Cards
        items(2) {
            ShimmerRestaurantCard(brush = brush)
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Shimmer for Banner Section
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(brush))
            Spacer(modifier = Modifier.height(16.dp))
        }

        // "Sponsored Restaurant" Section
        item {
            Text(text = "", style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Shimmer for Sponsored Restaurant Cards
        items(2) {
            ShimmerRestaurantCard(brush = brush)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ShimmerRestaurantCard(brush: Brush) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(Color.White)
            .clip(RoundedCornerShape(8.dp))
            .background(brush)
            .padding(16.dp)) {
        // Image shimmer placeholder
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(brush))

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Box(modifier = Modifier
                    .height(20.dp)
                    .width(150.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(brush))
            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier
                    .height(15.dp)
                    .width(100.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(brush))
            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier
                    .height(15.dp)
                    .width(80.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(brush))
        }
    }
}

@Composable
@Preview(showBackground = true)
fun ShimmerGridItemPreview() {
    ShimmerGridItem(
        brush = Brush.linearGradient(
            listOf(
                Color.LightGray.copy(alpha = 0.6f),
                Color.LightGray.copy(alpha = 0.2f),
                Color.LightGray.copy(alpha = 0.6f),
            )))
}

@Composable
@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_YES)
fun ShimmerGridItemDarkPreview() {
    ShimmerGridItem(brush = Brush.linearGradient(
            listOf(Color.LightGray.copy(alpha = 0.6f),
                Color.LightGray.copy(alpha = 0.2f),
                Color.LightGray.copy(alpha = 0.6f),
            )))
}


@Composable
fun PackageDetailScreenAdmin(shimmerBrush: Brush) {
    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        items(4){
            Box(modifier = Modifier
                .height(70.dp)
                .width(300.dp)
                .clip(RoundedCornerShape(4.dp)).background(shimmerBrush))

            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(20.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(shimmerBrush))
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
@Composable
fun PackageDetailScreen(shimmerBrush: Brush) {
    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        item {
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(shimmerBrush))
            Spacer(modifier = Modifier.height(10.dp))

            Column {
                Box(modifier = Modifier
                    .height(20.dp)
                    .width(150.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(shimmerBrush))
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Box(modifier = Modifier
                        .height(50.dp)
                        .width(300.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(shimmerBrush))
                }

                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .height(50.dp)
                            .width(300.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(shimmerBrush))
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(4) {
                        Box(
                            modifier = Modifier
                                .height(20.dp)
                                .width(70.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(shimmerBrush))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(shimmerBrush))
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(modifier = Modifier
                .height(20.dp)
                .width(150.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(shimmerBrush))
            Spacer(modifier = Modifier.height(24.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()) {
                items(3) {
                    Column(
                        modifier = Modifier.width(150.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White)
                            .padding(8.dp)) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(10.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(10.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))

                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(10.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()) {
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(shimmerBrush))
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(shimmerBrush))
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(shimmerBrush))
                        }
                    }
                }

            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 8.dp, end = 16.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(RoundedCornerShape(25.dp))
                        .background(shimmerBrush)
                        .clickable {},
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        text = "2 items | KWD 200",
                        color = Color.White,
                        modifier = Modifier.padding(start = 16.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .height(30.dp)
                                .width(30.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))

                        Text(
                            text = "View Cart",
                            color = Color.White,
                            modifier = Modifier.padding(start = 8.dp, end = 16.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun DetailScreen(shimmerBrush: Brush) {
    LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)) {
        item {
            Box(modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(shimmerBrush))
            Spacer(modifier = Modifier.height(10.dp))

            Column {
                Box(modifier = Modifier
                        .height(20.dp)
                        .width(150.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(shimmerBrush))
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Box(modifier = Modifier
                            .height(20.dp)
                            .width(80.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(shimmerBrush))
                    Box(modifier = Modifier
                            .height(20.dp)
                            .width(80.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(shimmerBrush))
                }

                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .height(30.dp)
                            .width(80.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(shimmerBrush))
                    Box(
                        modifier = Modifier
                            .height(30.dp)
                            .width(80.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(shimmerBrush))
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(4) {
                        Box(
                            modifier = Modifier
                                .height(20.dp)
                                .width(70.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(shimmerBrush))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(shimmerBrush))
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(modifier = Modifier
                .height(20.dp)
                .width(150.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(shimmerBrush))
            Spacer(modifier = Modifier.height(24.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()) {
                items(3) {
                    Column(
                        modifier = Modifier.width(150.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White)
                            .padding(8.dp)) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(10.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(10.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))

                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(10.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()) {
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(shimmerBrush))
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(shimmerBrush))
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(shimmerBrush))
                        }
                    }
                }

            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 8.dp, end = 16.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(RoundedCornerShape(25.dp))
                        .background(shimmerBrush)
                        .clickable {},
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        text = "2 items | KWD 200",
                        color = Color.White,
                        modifier = Modifier.padding(start = 16.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .height(30.dp)
                                .width(30.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(shimmerBrush))

                        Text(
                            text = "View Cart",
                            color = Color.White,
                            modifier = Modifier.padding(start = 8.dp, end = 16.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun AnimatedShimmerOrderss() {
    val shimmerColors = listOf(
        Color.LightGray.copy(alpha = 0.6f),
        Color.LightGray.copy(alpha = 0.2f),
        Color.LightGray.copy(alpha = 0.6f),
    )

    val transition = rememberInfiniteTransition(label = "")
    val translateAnim = transition.animateFloat(
        initialValue = 0f, targetValue = 1000f, animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse), label = "")

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value))

    ShimmerItemOrders(brush = brush)
}

@Composable
fun ShimmerItemOrders(brush: Brush) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color.White, RoundedCornerShape(12.dp))) {
        // Image Shimmer Effect
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(135.dp)
                .background(brush, RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)))
        Spacer(modifier = Modifier.height(5.dp))
        Column(modifier = Modifier.padding()) {

            Spacer(modifier = Modifier
                    .height(20.dp)
                    .fillMaxWidth(0.7f)
                    .background(brush, RoundedCornerShape(4.dp)))
            Spacer(modifier = Modifier.height(5.dp))
            Spacer(modifier = Modifier
                    .height(20.dp)
                    .fillMaxWidth(0.5f)
                    .background(brush, RoundedCornerShape(4.dp)))
        }
        Divider(color = Color(0XFFE8E8E8),
            thickness = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp))

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween) {
            repeat(4) {
                Box(modifier = Modifier
                    .background(brush = brush, shape = RoundedCornerShape(8.dp))
                    .size(24.dp)) }
            Spacer(modifier = Modifier.height(12.dp))

        }
    }
}



