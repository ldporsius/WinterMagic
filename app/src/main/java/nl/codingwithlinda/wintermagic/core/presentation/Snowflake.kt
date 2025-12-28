package nl.codingwithlinda.wintermagic.core.presentation

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector

data class Snowflake(
    val image: ImageBitmap,
    val size: Float = 5f,
    val color: Color = Color.White,
    val position: Offset = Offset(0f, 0f),
    val velocity: Float = 1f
)
