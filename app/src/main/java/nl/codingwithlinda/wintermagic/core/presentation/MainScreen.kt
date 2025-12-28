package nl.codingwithlinda.wintermagic.core.presentation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.boundsInParent
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import nl.codingwithlinda.wintermagic.R
import nl.codingwithlinda.wintermagic.design.ui.theme.Purple40
import nl.codingwithlinda.wintermagic.design.ui.theme.WinterMagicTheme
import nl.codingwithlinda.wintermagic.design.ui.theme.background
import kotlin.random.Random

@Composable
fun MainScreen(
    snowflakes: List<Snowflake>,
    isSnowing: Boolean,
    stopSnowing: () -> Unit
) {

    var topGlobe by remember { mutableStateOf(0f) }
    var bottomGlobe by remember { mutableStateOf(0f) }
    var widthGlobe by remember { mutableStateOf(0f) }

    fun randomDelay() = Random.nextInt(0, 3000)

    val animatedFlakes = remember(snowflakes) {
        snowflakes.map { Animatable(0.9f) }
    }
    LaunchedEffect(animatedFlakes) {
        animatedFlakes.forEach{ flake ->
            launch {
                flake.animateTo(0f, tween(randomDelay()/10 + 1000, randomDelay()/10))
                flake.animateTo(
                    1f,
                    tween(3000, randomDelay())
                )
            }
        }
    }
    Box(modifier = Modifier
        .fillMaxSize()
        .background(background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Text(text = "Winter Magic", style = MaterialTheme.typography.headlineLarge, color = Purple40)

            Box(
                modifier = Modifier.size(300.dp, 300.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Image(
                    painter = painterResource(R.drawable.globe), contentDescription = null,
                    modifier = Modifier
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize(.80f)
                        .clip(
                            shape = GlobeCustomShape(size = Size(widthGlobe, widthGlobe -10))
                        )
                        .onGloballyPositioned {
                            topGlobe = it.boundsInParent().top
                            bottomGlobe = it.boundsInParent().bottom
                            widthGlobe = it.boundsInParent().width
                        },
                    contentAlignment = Alignment.TopCenter
                ) {
                    Image(
                        painter = painterResource(R.drawable.circel), contentDescription = null,
                        alpha = 0f
                    )
                    snowflakes.onEachIndexed { index, snowflake ->

                        Image(bitmap = snowflake.image, contentDescription = null,
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .graphicsLayer {
                                    translationX = snowflake.position.x * widthGlobe
                                    translationY =
                                        bottomGlobe * animatedFlakes[index].value + snowflake.position.y
                                })
                    }
                }
            }
        }
    }
}
