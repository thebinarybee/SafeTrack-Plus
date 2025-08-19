package com.kabita.serenicare
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kabita.serenicare.databinding.ActivitySugarLogBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.util.*

class SugarLogActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySugarLogBinding
    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySugarLogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        binding.saveLogButton.setOnClickListener {
            val sugar = binding.sugarInput.text.toString()
            val mood = binding.moodInput.text.toString()

            if (sugar.isEmpty() || mood.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                val log = hashMapOf(
                    "sugar" to sugar,
                    "mood" to mood,
                    "time" to Calendar.getInstance().time
                )

                db.collection("Users").document(auth.currentUser!!.uid)
                    .collection("Logs").add(log)

                Toast.makeText(this, "Log Saved", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
