package com.fluper.curve_user_android.ui.temp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toSize
import com.fluper.curve_user_android.R

class TempScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ImageViewVisibilityExample()
        }
    }


    @Composable
    fun ImageViewVisibilityExample() {
        var isVisible by remember { mutableStateOf(false) }

        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn {
                items(100) {
                    Text(stringResource(R.string.item, it))
                }
                item {
                    Box(
                        modifier = Modifier
                            .height(200.dp)
                            .fillMaxWidth()
                            .background(if (isVisible) Color.Green else Color.Red)
                            .onGloballyPositioned { coordinates ->
                                val parentBounds = coordinates.parentCoordinates?.size?.toSize()
                                    ?: return@onGloballyPositioned
                                val childBounds = coordinates.positionInParent()
                                isVisible =
                                    childBounds.y >= 0 && childBounds.y + coordinates.size.height <= parentBounds.height
                            }
                    ) {
                        Text(stringResource(R.string.this_is_the_imageview), modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }
    }


}