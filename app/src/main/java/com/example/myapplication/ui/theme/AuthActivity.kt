package com.example.myapplication.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.MainActivity
import com.example.myapplication.databinding.ActivityAuthBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // LOGIN
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                toast("Email / şifre boş")
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener {
                    val user = auth.currentUser ?: return@addOnSuccessListener

                    if (!user.isEmailVerified) {
                        toast("Mail doğrula")
                        auth.signOut()
                        return@addOnSuccessListener
                    }

                    db.collection("users").document(user.uid).get()
                        .addOnSuccessListener { doc ->
                            val house = doc.getString("house") ?: ""
                            if (house.isEmpty()) {
                                startActivity(Intent(this, HouseSelectionActivity::class.java))
                            } else {
                                startActivity(Intent(this, MainActivity::class.java))
                            }
                            finish()
                        }
                }
                .addOnFailureListener { toast("Giriş hatalı") }
        }

        // REGISTER
        binding.btnRegister.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (password.length < 6) {
                toast("Şifre min 6")
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener {
                    val user = auth.currentUser ?: return@addOnSuccessListener

                    db.collection("users").document(user.uid).set(
                        mapOf(
                            "email" to email,
                            "house" to "",
                            "highScore" to 0
                        )
                    )

                    user.sendEmailVerification()
                    auth.signOut()
                    toast("Kayıt OK – mail doğrula")
                }
                .addOnFailureListener { toast("Kayıt hatalı") }
        }
    }

    private fun toast(s: String) {
        Toast.makeText(this, s, Toast.LENGTH_SHORT).show()
    }
}
