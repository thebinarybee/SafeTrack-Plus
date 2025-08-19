package com.kabita.serenicare

import android.media.MediaPlayer
import android.os.Bundle
import android.os.CountDownTimer
import android.view.animation.AnimationUtils
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class MeditationActivity : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer
    private lateinit var playButton: ImageButton
    private lateinit var timerText: TextView
    private lateinit var breathingCircle: ImageView
    private lateinit var streakText: TextView
    private lateinit var progressText: TextView

    private var sessionLengthInMinutes = 5
    private var totalMeditatedMinutes = 0
    private var currentStreak = 0

    private val PREFS_NAME = "MeditationPrefs"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meditation)

        playButton = findViewById(R.id.btnPlay)
        timerText = findViewById(R.id.timerText)
        breathingCircle = findViewById(R.id.breathingCircle)
        streakText = findViewById(R.id.streakText)
        progressText = findViewById(R.id.progressText)

        // Initialize MediaPlayer
        mediaPlayer = MediaPlayer.create(this, R.raw.breathe2_audio) // Replace with your audio
        mediaPlayer.setOnCompletionListener {
            playButton.setImageResource(R.drawable.ic_play)
        }

        // Play/Pause Button
        playButton.setOnClickListener {
            if (mediaPlayer.isPlaying) {
                mediaPlayer.pause()
                playButton.setImageResource(R.drawable.ic_play)
            } else {
                mediaPlayer.start()
                playButton.setImageResource(R.drawable.ic_pause)
            }
        }

        // Start breathing animation and session timer
        startBreathingAnimation()
        startSessionTimer(sessionLengthInMinutes)

        // Load progress and streak
        loadProgress()
        updateProgressUI()

        // RecyclerView (Optional: Add meditation list if needed)
        val recyclerView = findViewById<RecyclerView>(R.id.meditationRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = MeditationAdapter(getSampleData()) // You'll define this
    }

    private fun startBreathingAnimation() {
        val animation = AnimationUtils.loadAnimation(this, R.anim.breathing_animation)
        breathingCircle.startAnimation(animation)
    }

    private fun startSessionTimer(minutes: Int) {
        val millis = minutes * 60 * 1000L
        object : CountDownTimer(millis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                val min = seconds / 60
                val sec = seconds % 60
                timerText.text = String.format("%02d:%02d", min, sec)
            }

            override fun onFinish() {
                Toast.makeText(this@MeditationActivity, "Session Completed", Toast.LENGTH_SHORT).show()
                totalMeditatedMinutes += minutes
                saveProgress()
                updateProgressUI()
            }
        }.start()
    }

    private fun loadProgress() {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        totalMeditatedMinutes = prefs.getInt("total_minutes", 0)
        currentStreak = prefs.getInt("streak", 0)
        val lastDate = prefs.getString("last_date", "")

        val today = SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Date())
        if (lastDate != today) {
            currentStreak += 1
            prefs.edit().putString("last_date", today).apply()
        }
    }

    private fun saveProgress() {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        prefs.edit()
            .putInt("total_minutes", totalMeditatedMinutes)
            .putInt("streak", currentStreak)
            .apply()
    }

    private fun updateProgressUI() {
        streakText.text = "Streak: $currentStreak days"
        progressText.text = "This week: $totalMeditatedMinutes mins"
    }

    private fun getSampleData(): List<String> {
        return listOf("Morning Calm", "5-min Peace", "Deep Relaxation")
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer.release()
    }
}
