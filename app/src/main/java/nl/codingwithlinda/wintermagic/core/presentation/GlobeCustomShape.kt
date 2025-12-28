package nl.codingwithlinda.wintermagic.core.presentation

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

class GlobeCustomShape(
    private val size: Size = Size(300f, 300f)
): Shape {
    val path = Path().apply {
        this.addArc(
            oval = Rect(0f, 23f, size.width, size.height),
            startAngleDegrees = -240f,
            sweepAngleDegrees = 300f
        )

    }

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
       return Outline.Generic(path = path)
    }
}