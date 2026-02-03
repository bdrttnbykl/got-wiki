package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.HouseSeed
import com.example.myapplication.ui.AuthActivity
import com.example.myapplication.ui.HouseAdapter
import com.example.myapplication.ui.HouseDetailActivity
import com.example.myapplication.ui.ProfileActivity
import com.example.myapplication.QuizActivity
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔐 Login kontrolü
        val auth = FirebaseAuth.getInstance()
        if (auth.currentUser == null) {
            startActivity(Intent(this, AuthActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_main)

        // 🎮 QUIZ
        findViewById<Button>(R.id.btnQuiz).setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            startActivity(intent)
        }


        // 📜 RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 👤 PROFİLİM
        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // 🗄️ Room DB
        val dao = AppDatabase.getDatabase(this).houseDao()

        lifecycleScope.launch(Dispatchers.IO) {
            if (dao.count() == 0) {
                dao.insertAll(HouseSeed.getHouses())
            }

            val houses = dao.getAll()

            withContext(Dispatchers.Main) {
                recyclerView.adapter = HouseAdapter(houses) { house ->

                    val intent = Intent(
                        this@MainActivity,
                        HouseDetailActivity::class.java
                    )

                    // 🔥 DOĞRU houseId (Firestore document ID)
                    val houseId = house.name
                        .trim()
                        .lowercase(Locale.ROOT)

                    intent.putExtra("houseId", houseId)
                    intent.putExtra("houseName", house.name)

                    startActivity(intent)
                }
            }
        }
    }
}
