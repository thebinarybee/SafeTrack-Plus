package com.kabita.serenicare
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kabita.serenicare.R // Adjust your package here

class StepCounterActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var stepSensor: Sensor? = null
    private var totalSteps = 0f
    private var previousTotalSteps = 0f

    private lateinit var tvSteps: TextView
    private lateinit var tvCalories: TextView
    private lateinit var tvDistance: TextView
    private lateinit var tvTime: TextView
    private lateinit var tvFloors: TextView
    private lateinit var progressBarSteps: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_step_counter)

        // Initialize UI elements
        tvSteps = findViewById(R.id.tvSteps)
        tvCalories = findViewById(R.id.tvCalories)
        tvDistance = findViewById(R.id.tvDistance)
        tvTime = findViewById(R.id.tvTime)
        tvFloors = findViewById(R.id.tvFloors)
        progressBarSteps = findViewById(R.id.progressBarSteps)

        // Set max steps
        progressBarSteps.max = 10000

        // Init SensorManager
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

        if (stepSensor == null) {
            Toast.makeText(this, "Step Counter Sensor not available!", Toast.LENGTH_SHORT).show()
        }

        // Restore steps from preferences
        val prefs = getSharedPreferences("stepPrefs", Context.MODE_PRIVATE)
        previousTotalSteps = prefs.getFloat("previousTotalSteps", 0f)
    }

    override fun onResume() {
        super.onResume()
        stepSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_UI)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_STEP_COUNTER) {
            totalSteps = event.values[0]

            val currentSteps = (totalSteps - previousTotalSteps).toInt()

            updateUI(currentSteps)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    private fun updateUI(steps: Int) {
        tvSteps.text = steps.toString()
        progressBarSteps.progress = steps.coerceAtMost(progressBarSteps.max)

        // Calculations
        val calories = steps * 0.04 // approx 0.04 cal per step
        val distance = steps * 0.0008 // approx 0.8 meters per step -> in miles
        val time = steps / 80.0 // 80 steps per minute
        val floors = steps / 20

        tvCalories.text = String.format("%.0f CAL", calories)
        tvDistance.text = String.format("%.2f MI", distance)
        tvTime.text = String.format("%.0f MIN", time)
        tvFloors.text = "$floors FL"
    }

    // Optional: Reset step count
    private fun resetSteps() {
        previousTotalSteps = totalSteps
        val prefs = getSharedPreferences("stepPrefs", Context.MODE_PRIVATE)
        prefs.edit().putFloat("previousTotalSteps", previousTotalSteps).apply()
        tvSteps.text = "0"
        updateUI(0)
    }
}
