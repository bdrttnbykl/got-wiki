package com.example.myapplication.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AddCharacterActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_character)

        val houseId = intent.getStringExtra("houseId")
        if (houseId == null) {
            Toast.makeText(this, "House bulunamadı", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        val etName = findViewById<EditText>(R.id.etName)
        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDesc = findViewById<EditText>(R.id.etDescription)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {

            val name = etName.text.toString().trim()
            val title = etTitle.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (name.isEmpty() || title.isEmpty() || desc.isEmpty()) {
                Toast.makeText(this, "Tüm alanlar zorunlu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data = hashMapOf(
                "name" to name,
                "title" to title,
                "description" to desc,
                "createdAt" to System.currentTimeMillis()
            )

            db.collection("houses")
                .document(houseId)
                .collection("characters")
                .add(data)
                .addOnSuccessListener {
                    Toast.makeText(this, "Karakter eklendi", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, e.message, Toast.LENGTH_LONG).show()
                }
        }
    }
}
