package nl.codingwithlinda.wintermagic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import nl.codingwithlinda.wintermagic.core.data.AndroidSensorManager
import nl.codingwithlinda.wintermagic.core.data.SnowflakeProvider
import nl.codingwithlinda.wintermagic.core.presentation.MainScreen
import nl.codingwithlinda.wintermagic.core.presentation.MainViewModel
import nl.codingwithlinda.wintermagic.design.ui.theme.WinterMagicTheme

class MainActivity : ComponentActivity() {

    private lateinit var sensorManager: AndroidSensorManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sensorManager = AndroidSensorManager(this)

        enableEdgeToEdge()
        setContent {

            val snowflakeProvider = SnowflakeProvider(this)

            val mainViewModel = MainViewModel(
                snowflakeProvider = snowflakeProvider,
                sensorManager = sensorManager
            )

            sensorManager.register()

            WinterMagicTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        MainScreen(
                            snowflakes = mainViewModel.listSnowflake.collectAsStateWithLifecycle(emptyList()).value,
                            isSnowing = mainViewModel.isSnowing.collectAsStateWithLifecycle(false).value,
                            stopSnowing = mainViewModel::stopSnowing
                        )
                    }
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregister()

    }

    override fun onResume() {
        super.onResume()
        sensorManager.register()
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WinterMagicTheme {

    }
}