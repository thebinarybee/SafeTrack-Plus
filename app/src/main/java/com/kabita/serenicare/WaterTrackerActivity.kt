package com.kabita.serenicare
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class WaterTrackerActivity : AppCompatActivity() {

    private lateinit var percentText: TextView
    private lateinit var remainingText: TextView
    private lateinit var statusMessage: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var btnPlus: ImageButton
    private lateinit var btnMinus: ImageButton
    private lateinit var resetButton: TextView

    private var totalGoal = 2000 // in ml
    private var currentIntake = 800 // you can start from 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_water_tracker)

        percentText = findViewById(R.id.percentText)
        remainingText = findViewById(R.id.remainingText)
        statusMessage = findViewById(R.id.statusMessage)
        progressBar = findViewById(R.id.progressBar)
        btnPlus = findViewById(R.id.btnPlus)
        btnMinus = findViewById(R.id.btnMinus)
        resetButton = findViewById(R.id.resetButton)

        updateUI()

        btnPlus.setOnClickListener {
            currentIntake += 250
            if (currentIntake > totalGoal) currentIntake = totalGoal
            updateUI()
        }

        btnMinus.setOnClickListener {
            currentIntake -= 250
            if (currentIntake < 0) currentIntake = 0
            updateUI()
        }

        resetButton.setOnClickListener {
            currentIntake = 0
            updateUI()
        }
    }

    private fun updateUI() {
        val percent = (currentIntake * 100) / totalGoal
        progressBar.progress = percent
        percentText.text = "$percent%"
        val remaining = totalGoal - currentIntake
        remainingText.text = "$remaining ml to go (${remaining / 200} cups)"

        statusMessage.text = when {
            percent == 0 -> "Let's begin!"
            percent in 1..40 -> "Good start! Keep drinking! 💧"
            percent in 41..70 -> "You're doing great!"
            percent in 71..99 -> "Almost there!"
            else -> "Hydration goal complete! 🥳"
        }
    }
}
