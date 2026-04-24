package com.fluper.curve_user_android.ui.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.ResponseBannerApi
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.viewmodel.M1ViewModel

import kotlinx.coroutines.delay

class Example : ComponentActivity() {
    private val model: M1ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            model.hitBannerAPI(SharedPreference.get(this).accessToken)
            val bannerList by model.bannerResponse.observeAsState()
            bannerList?.let {
                showToast("onSuccess ${it.data?.size}")
               // ViewPagerScreen(it.data!!)
            }

            model.mError.observe(this) { error ->
                showToast(error)
            }
        }

    }
}

//@OptIn(ExperimentalPagerApi::class)
//@Composable
//fun ViewPagerScreen(imageIds: List<ResponseBannerApi.Data>) {
//    val pagerState = rememberPagerState(pageCount = imageIds.size)
//    Column {
//        LaunchedEffect(Unit)
//        {
//            while (true) {
//                delay(3000)
//                pagerState.animateScrollToPage((pagerState.currentPage + 1) % pagerState.pageCount)
//            }
//        }
//
//        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxWidth().height(300.dp))
//        { page ->
//
//            AsyncImage(
//                model = imageIds[page].image,
//                placeholder = painterResource(id = R.drawable.food),
//                contentDescription = "Image $page",
//                contentScale = ContentScale.Crop,
//                modifier = Modifier.fillMaxWidth()
//            )
//        }
//
//    }
//}

