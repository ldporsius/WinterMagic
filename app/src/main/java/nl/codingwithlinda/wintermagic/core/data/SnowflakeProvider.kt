package nl.codingwithlinda.wintermagic.core.data

import android.content.Context
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.drawable.toBitmap
import nl.codingwithlinda.wintermagic.R
import nl.codingwithlinda.wintermagic.core.presentation.Snowflake
import kotlin.random.Random

class SnowflakeProvider(
    private val context: Context
) {

    val flake0 = context.resources.getDrawable(R.drawable.snowflake_round, null)
    val flake1 = context.resources.getDrawable(R.drawable.snowflake, null)

    val snowflake = Snowflake(
        image = flake1.toBitmap().asImageBitmap(),
    )
    val snowflake0 = Snowflake(
        image = flake0.toBitmap(width = 10, height = 10).asImageBitmap(),
    )

    fun getSnowflakes(): List<Snowflake>{
        return (1 .. 50).map {
            snowflake.copy(
                position = Offset(x= Random.nextFloat(), y = Random.nextInt(0 ,100).toFloat())
            )
        }.plus(
            (0..50).map {
                snowflake0.copy(position = Offset(x= Random.nextFloat(), y = Random.nextInt(0 ,100).toFloat()))
            }
        )
    }
}