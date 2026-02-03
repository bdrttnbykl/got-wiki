package com.example.myapplication.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.MainActivity
import com.example.myapplication.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class HouseSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_house_selection)


        findViewById<View>(R.id.cardStark).setOnClickListener { select("stark") }
        findViewById<View>(R.id.cardLannister).setOnClickListener { select("lannister") }
        findViewById<View>(R.id.cardTargaryen).setOnClickListener { select("targaryen") }
        findViewById<View>(R.id.cardMartell).setOnClickListener { select("martell") }


        findViewById<View>(R.id.cardBaratheon).setOnClickListener { select("baratheon") }
        findViewById<View>(R.id.cardArryn).setOnClickListener { select("arryn") }
        findViewById<View>(R.id.cardGreyjoy).setOnClickListener { select("greyjoy") }
        findViewById<View>(R.id.cardTyrell).setOnClickListener { select("tyrell") }
        findViewById<View>(R.id.cardTully).setOnClickListener { select("tully") }
        findViewById<View>(R.id.cardVelaryon).setOnClickListener { select("velaryon") }
    }


    private fun select(houseId: String) {
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) {
            Toast.makeText(this, "User yok", Toast.LENGTH_SHORT).show()
            return
        }

        FirebaseFirestore.getInstance()
            .collection("users")
            .document(user.uid)
            .set(
                mapOf("house" to houseId),
                com.google.firebase.firestore.SetOptions.merge()
            )
            .addOnSuccessListener {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(
                    this,
                    "House yazılamadı: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}
