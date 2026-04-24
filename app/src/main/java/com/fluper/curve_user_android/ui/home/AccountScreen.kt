/*
package com.fluper.curve_user_android.ui.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.model.Feature

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ImageSliderWithDotsOverlay(imageIds: List<Int>) {
    val pagerState = rememberPagerState(pageCount = {3})

    Box(modifier = Modifier.fillMaxWidth()) {
        HorizontalPager(
           // count = imageIds.size,
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) { page ->
            Image(
                painter = painterResource(id = imageIds[page]),
                contentDescription = "Image $page",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            DotsIndicator(
                totalDots = imageIds.size,
                selectedIndex = pagerState.currentPage
            )
        }
        // Placing the DotsIndicator on the image
      */
/*  Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            DotsIndicator(
                totalDots = imageIds.size,
                selectedIndex = pagerState.currentPage
            )
        }*//*

    }
}

@Composable
fun DotsIndicator(totalDots: Int, selectedIndex: Int) {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(CircleShape)
            .background(Color.Black.copy(alpha = 0.5f))
            .padding(8.dp)
    ) {
        for (index in 0 until totalDots) {
            IndicatorDot(isSelected = index == selectedIndex)
        }
    }
}

@Composable
fun IndicatorDot(isSelected: Boolean) {
    Box(
        modifier = Modifier
            .padding(4.dp)
            .size(if (isSelected) 12.dp else 8.dp)
            .clip(CircleShape)
            .background(if (isSelected) Color.White else Color.Gray.copy(alpha = 0.5f))
    )
}

@Composable
fun PreviewImageSliderWithDotsOverlay() {
    Column {
        ImageSliderWithDotsOverlay(
            imageIds = listOf(
                R.drawable.food_banner, // Replace with actual image resource IDs
                R.drawable.food_banner,
                R.drawable.food_banner
            )
        )
    }
}

@Composable
fun CustomHeader() {
    Box(
        modifier = Modifier
            .background(Color(0xFF4CAF50)) // Replace with the color of your header background
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,//location_ic
                    contentDescription = "Dropdown",
                    tint = Color.White
                )
                Text(
                    text = "XYZ Street, Dubai",
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 18.sp
                )
               Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Dropdown",
                    tint = Color.White
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box {
                    Text(
                        text = "200 Points",
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(end = 8.dp) // Add some spacing if necessary
                    )
                }
                // You can add an icon here if you have a points icon
            }
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Header(title: String) {
    TopAppBar(
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        },
*/
/*
        backgroundColor = Color.White,
        contentColor = Color.Black,
        elevation = 0.dp
*//*

    )
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MaterialTheme {
        val scrollState = rememberScrollState()

        Column {
            //CustomHeader()
            Column(modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp)
            ) {

                    PreviewImageSliderWithDotsOverlay()
                    val features = listOf(
                        Feature("Supplements", R.drawable.supplement),
                        Feature("Order Food", R.drawable.food),
                        Feature("Book Gym Package", R.drawable.gym),
                        Feature("Food Package", R.drawable.grocery)
                    )
                    FeatureGrid(features = features)
                    OrderGroceryCard()
                    ReferAndEarnCard()
                }

        }
        }
    }


// Make sure to replace 'R.drawable.image1', 'R.drawable.image2', 'R.drawable.image3' with your actual drawable resource IDs.
@Composable
fun FeatureGrid(features: List<Feature>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
    ) {
        items(features) { feature ->
            FeatureItem(feature = feature)
        }
    }
}



@Composable
fun FeatureItem(feature: Feature) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(5.dp)
            .aspectRatio(1f)
            */
/* .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(8.dp)
            )*//*

            .padding(2.dp)
    ) {
        Image(
            painter = painterResource(id = feature.imageResource),
            contentDescription = feature.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(150.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
        )
        Spacer(Modifier.height(15.dp))
        Text(
            text = feature.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}


@Composable
fun OrderGroceryCard(){
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
        ) {
            Image(
                painter = painterResource(id = R.drawable.order_food),
                contentDescription = "title",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Order Grocery",
                fontWeight = FontWeight.Normal,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(5.dp)
            )
            */
/*Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(8.dp)
            )*//*

        }
    }
}

@Composable
fun ReferAndEarnCard(){
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
        ) {
            Image(
                painter = painterResource(id = R.drawable.order_food),
                contentDescription = "title",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "",
                fontWeight = FontWeight.Normal,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(5.dp)
            )
            */
/*Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(8.dp)
            )*//*

        }
    }
}
*/
