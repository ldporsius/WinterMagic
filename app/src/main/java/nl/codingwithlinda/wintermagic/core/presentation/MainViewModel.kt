package nl.codingwithlinda.wintermagic.core.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import nl.codingwithlinda.wintermagic.core.data.AndroidSensorManager
import nl.codingwithlinda.wintermagic.core.data.SnowflakeProvider

class MainViewModel(
    private val sensorManager: AndroidSensorManager,
    private val snowflakeProvider: SnowflakeProvider
): ViewModel() {

    val listSnowflake = MutableStateFlow<List<Snowflake>>(snowflakeProvider.getSnowflakes())

    val isSnowing = MutableStateFlow(false)

    private val accelerometerValues = viewModelScope.launch {
        sensorManager.acceleroData.receiveAsFlow().collect() { data ->
            listSnowflake.update {
                snowflakeProvider.getSnowflakes()
            }
            isSnowing.update {
                true
            }
        }
    }

    init {
        accelerometerValues.start()
    }

    fun stopSnowing(){
        listSnowflake.update {
            emptyList()
        }
        isSnowing.update {
            false
        }
    }
}