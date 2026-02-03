package com.example.myapplication.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.google.firebase.firestore.FirebaseFirestore
import java.util.Locale

class HouseDetailActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private lateinit var houseName: String
    private lateinit var houseDocId: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_house_detail)

        val tvHouseName = findViewById<TextView>(R.id.tvHouseName)
        val tvMotto = findViewById<TextView>(R.id.tvMotto)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val btnAddCharacter = findViewById<Button>(R.id.btnAddCharacter)


        val rvCharacters = findViewById<RecyclerView>(R.id.rvCharacters)
        rvCharacters.layoutManager = LinearLayoutManager(this)
        val characterAdapter = CharacterAdapter(emptyList())
        rvCharacters.adapter = characterAdapter


        houseName = intent.getStringExtra("houseName")?.trim().orEmpty()

        if (houseName.isEmpty()) {
            Toast.makeText(this, "Hata: houseName gelmedi", Toast.LENGTH_LONG).show()
            finish()
            return
        }


        houseDocId = houseName
            .lowercase(Locale.ROOT)
            .replace(" ", "")


        tvHouseName.text = houseName
        tvMotto.text = "Yükleniyor..."
        tvDescription.text = "Yükleniyor..."


        db.collection("houses")
            .document(houseDocId)
            .get()
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    tvMotto.text = doc.getString("motto") ?: "(motto yok)"
                    tvDescription.text = doc.getString("description") ?: "(description yok)"
                } else {
                    tvMotto.text = ""
                    tvDescription.text = "Firestore'da bulunamadı: houses/$houseDocId"
                }
            }
            .addOnFailureListener { e ->
                tvMotto.text = ""
                tvDescription.text = "Firestore hata: ${e.message}"
            }


        db.collection("houses")
            .document(houseDocId)
            .collection("characters")
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    Toast.makeText(this, error.message, Toast.LENGTH_LONG).show()
                    return@addSnapshotListener
                }

                val list = snapshot?.toObjects(Character::class.java) ?: emptyList()
                characterAdapter.update(list)
            }


        btnAddCharacter.setOnClickListener {
            val i = Intent(this, AddCharacterActivity::class.java)
            i.putExtra("houseId", houseDocId)
            i.putExtra("houseName", houseName)
            startActivity(i)
        }
    }
}
