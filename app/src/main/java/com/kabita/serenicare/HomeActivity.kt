package com.kabita.serenicare

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kabita.serenicare.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.addLogButton.setOnClickListener {
            startActivity(Intent(this, SugarLogActivity::class.java)) // Already done
        }

        binding.viewLogsButton.setOnClickListener {
            startActivity(Intent(this, ViewLogsActivity::class.java))
        }

        binding.waterTrackerButton.setOnClickListener {
            startActivity(Intent(this, WaterTrackerActivity::class.java))
        }
        
        binding.meditationButton.setOnClickListener {
            startActivity(Intent(this, MeditationActivity::class.java))
        }

        binding.exportDataButton.setOnClickListener {
            startActivity(Intent(this, ExportDataActivity::class.java))
        }

        binding.logoutButton.setOnClickListener {
            finish() // Basic logout, can add FirebaseAuth.signOut() if needed
        }
        binding.stepCounterButton.setOnClickListener {
            startActivity(Intent(this, StepCounterActivity::class.java))
        }

    }

}
