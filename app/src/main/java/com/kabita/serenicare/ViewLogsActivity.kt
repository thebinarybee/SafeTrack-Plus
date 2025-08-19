package com.kabita.serenicare

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.kabita.serenicare.databinding.ActivityViewLogsBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ViewLogsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewLogsBinding
    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewLogsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        val logsList = ArrayList<String>()
        val adapter = LogsAdapter(logsList)

        binding.logsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.logsRecyclerView.adapter = adapter

        db.collection("Users").document(auth.currentUser!!.uid)
            .collection("Logs").get().addOnSuccessListener { result ->
                for (doc in result) {
                    val log = "Sugar: ${doc["sugar"]}, Mood: ${doc["mood"]}, Time: ${doc["time"]}"
                    logsList.add(log)
                }
                adapter.notifyDataSetChanged()
            }
    }
}
