package com.example.myapplication.ui

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityProfile2Binding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfile2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) {
            startActivity(Intent(this, AuthActivity::class.java))
            finish()
            return
        }

        binding = ActivityProfile2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // EMAIL
        binding.tvEmail.text = user.email ?: "Bilinmiyor"


        FirebaseFirestore.getInstance()
            .collection("users")
            .document(user.uid)
            .get()
            .addOnSuccessListener { doc ->

                val house = doc.getString("house") ?: ""
                val highScore = doc.getLong("highScore") ?: 0

                binding.tvHighScore.text = "High Score: $highScore"
                applyHouseTheme(house)
            }


        binding.btnLogout.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val i = Intent(this, AuthActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(i)
        }
    }

    private fun applyHouseTheme(house: String) {

        when (house.lowercase()) {
            "stark" -> setTheme("#2E3440", Color.WHITE)
            "lannister" -> setTheme("#8B0000", Color.parseColor("#FFD700"))
            "targaryen" -> setTheme("#000000", Color.LTGRAY)
            "baratheon" -> setTheme("#FFD700", Color.BLACK)
            "martell" -> setTheme("#C0392B", Color.WHITE)
            "arryn" -> setTheme("#1E90FF", Color.WHITE)
            "greyjoy" -> setTheme("#2F4F4F", Color.parseColor("#FFD700"))
            "tyrell" -> setTheme("#1E7F43", Color.WHITE)
            "tully" -> setTheme("#1E3A8A", Color.WHITE)
            "velaryon" -> setTheme("#0F4C75", Color.WHITE)
            else -> setTheme("#333333", Color.WHITE)
        }
    }

    private fun setTheme(bg: String, textColor: Int) {
        binding.root.setBackgroundColor(Color.parseColor(bg))
        binding.tvTitle.setTextColor(textColor)
        binding.tvEmail.setTextColor(textColor)
        binding.tvHighScore.setTextColor(textColor)
    }
}
