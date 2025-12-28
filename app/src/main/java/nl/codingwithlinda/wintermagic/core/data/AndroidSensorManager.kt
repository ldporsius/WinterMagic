package nl.codingwithlinda.wintermagic.core.data

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.ui.util.fastRoundToInt
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel

class AndroidSensorManager(context: Context):  SensorEventListener{

    private var mSensorManager: SensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    val acceleroData = Channel<AcceleroData>()

    private fun getDefaultAccelerometer(): Sensor{
        return mSensorManager.getDefaultSensor(Sensor.TYPE_LINEAR_ACCELERATION) ?: throw Exception("No accelerometer found")
    }

    override fun onAccuracyChanged(sensor: Sensor?, value: Int) {
        println("Accuracy changed to $value")
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event?.let {
            if (it.sensor.type == Sensor.TYPE_LINEAR_ACCELERATION) {
                val x = it.values[0]
                val y = it.values[1]
                val z = it.values[2]

                if (hasSignificantChange(AcceleroData(x, y, z))) {
                    println("X: ${x.fastRoundToInt()}, Y: ${y.fastRoundToInt()}, Z: ${z.fastRoundToInt()}")
                    acceleroData.trySend(AcceleroData(x, y, z))
                }

            }
        }
    }

    private fun hasSignificantChange(data: AcceleroData): Boolean {
        val threshold =  5f
        return data.x > threshold
    }


    fun register() {
        mSensorManager.registerListener(
            this,
            getDefaultAccelerometer(),
            SensorManager.SENSOR_DELAY_UI
        )
    }
    fun unregister(){
        mSensorManager.unregisterListener(this)
    }
}