package com.fluper.curve_user_android.ui.m10

import android.content.Context
import android.content.Intent
import android.graphics.Color.parseColor
import android.util.Log
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.ResponseBannerApi
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import kotlinx.coroutines.delay

@Composable
fun ViewPagerBanner(){

}

@Composable
fun PreviewImageSliderWithDotsOverlayBanner(model: M1ViewModel,
                                            context: Context,
                                      topColor: (Color) -> Unit) {
    val bannerList by model.bannerResponse.observeAsState()

    model.hitBannerAPI(SharedPreference.get(context).accessToken)

    Column {
        if ((bannerList?.data?.size?:0) > 0) {
            ImageSliderWithDotsOverlayBanner(
                bannerList?.data?.take(5) ?: arrayListOf(), model) {
                topColor(it)
            }
        } else {
            Spacer(modifier = Modifier.height(320.dp))
        }
    }
}

@Composable
fun ImageSliderWithDotsOverlayBanner(bannerData: List<ResponseBannerApi.Data>,
                               model: M1ViewModel,
                               bgColor: (Color) -> Unit
) {
    val context = LocalContext.current
    val actualSize = bannerData.size
    if (actualSize == 0) return

    val infinitePageCount = Int.MAX_VALUE
    val initialPage = (infinitePageCount / 2)-3

    val pagerState = rememberPagerState(
        initialPage = initialPage,
        pageCount = { infinitePageCount })

    val bannerDataColors = bannerData.map { it.colorCode }
    val apiColor: Color = if (model.color.value.contains("#")) {
        val hexColor = model.color.value.removePrefix("#")
        Color(parseColor("#$hexColor"))
    } else {
        colorResource(id = R.color.green)
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(5000) // Auto-scroll delay
            val nextPage = (pagerState.currentPage + 1) % infinitePageCount
            pagerState.animateScrollToPage(nextPage)
        }
    }

// Track forward and backward scroll direction
    var isScrollingForward by remember { mutableStateOf(true) }
    var previousPage by remember { mutableStateOf(initialPage % actualSize) }

    LaunchedEffect(pagerState.currentPage) {
        val currentPage = pagerState.currentPage % actualSize // Normalize page

        // Update scrolling direction based on page change
        if (currentPage != previousPage) {
            isScrollingForward = currentPage > previousPage || (previousPage == actualSize - 1 && currentPage == 0)
            previousPage = currentPage
        }

        // Update model color based on current page
        if (bannerDataColors.isNotEmpty()) {
            model.color.value = bannerDataColors[currentPage]
        }
    }


    Box(modifier = Modifier
        .fillMaxWidth()
        .height(320.dp)) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .background(color = apiColor)) { page ->
            val pageIndex = page % actualSize
            val currentData = bannerData.getOrNull(pageIndex) ?: return@HorizontalPager
            bgColor(apiColor)

            Box {
                AsyncImage(
                    model = currentData?.image,
                    contentDescription = "Image $pageIndex",
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.BottomCenter)
                        .background(color = apiColor))
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.Center) {
            Log.d("TAG", "ImageSliderWithDotsOverlay: PAg ${pagerState.currentPage % actualSize}")
            DotsIndicatorBanner(
                totalDots = actualSize, selectedIndex = pagerState.currentPage % actualSize)
        }
    }

}

@Composable
fun DotsIndicatorBanner(totalDots: Int, selectedIndex: Int) {
    Row(
        horizontalArrangement = Arrangement.Center, modifier = Modifier.padding(6.dp)) {
        for (index in 0 until totalDots) {
            IndicatorDotBanner(isSelected = index == selectedIndex)
        }
    }
}

@Composable
fun IndicatorDotBanner(isSelected: Boolean,
                 selectedColor: Color = Color(0xFF33BD8C),
                 unselectedColor: Color = Color.White) {
    val dotWidth by animateDpAsState(targetValue = if (isSelected) 20.dp else 10.dp)
    val dotHeight by animateDpAsState(targetValue = 10.dp)
    val dotColor by animateColorAsState(targetValue = if (isSelected) selectedColor else unselectedColor)

    Box(modifier = Modifier
        .padding(4.dp)
        .size(width = dotWidth, height = dotHeight)
        .clip(CircleShape)
        .background(dotColor)
        .graphicsLayer {
            shape = RoundedCornerShape(percent = 10)
            clip = true
        })
}
