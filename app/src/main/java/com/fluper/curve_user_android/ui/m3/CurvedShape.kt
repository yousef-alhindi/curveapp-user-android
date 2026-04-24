package com.fluper.curve_user_android.ui.m3

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

class CurvedShape(
    private val curveHeight: Float = 0.25f, // Adjust the curve height as a fraction of the height
    private val cornerRadius: Float = 0f // Optional corner radius for the bottom corners
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path().apply {
            moveTo(0f, 0f)
            lineTo(0f, size.height * (1 - curveHeight))
            cubicTo(
                size.width * 0.5f, size.height * (1 + curveHeight),
                size.width * 0.5f, size.height * (1 - curveHeight),
                size.width, size.height * (1 - curveHeight)
            )
            lineTo(size.width, 0f)
            close()

            if (cornerRadius > 0f) {
                addRoundRect(
                    roundRect = RoundRect(
                        left = 0f,
                        top = size.height * (1 - curveHeight),
                        right = size.width,
                        bottom = size.height,
                        cornerRadius = CornerRadius(cornerRadius)
                    )
                )
            }
        }
        return Outline.Generic(path)
    }
}
