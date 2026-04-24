package com.fluper.curve_user_android.ui.home.response

import androidx.compose.ui.graphics.painter.Painter

data class Restaurant(
    val name: String,
    val rating: Double,
    val distance: Double,
    val cuisine: List<String>,
    val price: String,
    val imageUrl: Painter
)
