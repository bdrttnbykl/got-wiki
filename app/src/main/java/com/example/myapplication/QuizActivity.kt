package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityQuizBinding
import com.example.myapplication.ui.Question
import com.example.myapplication.ui.QuestionRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding
    private lateinit var questions: List<Question>

    private var index = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        loadHouseAndStartQuiz()

        binding.btnA.setOnClickListener { answer(0) }
        binding.btnB.setOnClickListener { answer(1) }
        binding.btnC.setOnClickListener { answer(2) }
        binding.btnD.setOnClickListener { answer(3) }
    }

    // 🔥 Kullanıcının hanesini alıp quiz başlatır
    private fun loadHouseAndStartQuiz() {
        val user = FirebaseAuth.getInstance().currentUser ?: run {
            finish()
            return
        }

        FirebaseFirestore.getInstance()
            .collection("users")
            .document(user.uid)
            .get()
            .addOnSuccessListener { doc ->
                val house = doc.getString("house") ?: ""

                questions = QuestionRepository.getQuestions(house)

                if (questions.isEmpty()) {
                    Toast.makeText(this, "Bu hane için quiz yok", Toast.LENGTH_LONG).show()
                    finish()
                } else {
                    showQuestion()
                }
            }
    }

    private fun showQuestion() {
        val q = questions[index]

        binding.tvProgress.text = "${index + 1} / ${questions.size}"
        binding.tvQuestion.text = q.text

        binding.btnA.text = q.options[0]
        binding.btnB.text = q.options[1]
        binding.btnC.text = q.options[2]
        binding.btnD.text = q.options[3]
    }

    private fun answer(selectedIndex: Int) {
        if (selectedIndex == questions[index].correctIndex) {
            score += 10
        }

        index++

        if (index < questions.size) {
            showQuestion()
        } else {
            finishQuiz()
        }
    }

    // 🏁 Quiz bitişi
    private fun finishQuiz() {
        updateHighScore(score)

        Toast.makeText(
            this,
            "Quiz bitti! Skorun: $score",
            Toast.LENGTH_LONG
        ).show()

        finish()
    }

    // 🏆 HIGHSCORE GÜNCELLEME (ASIL EKSİK OLAN PARÇA)
    private fun updateHighScore(score: Int) {
        val user = FirebaseAuth.getInstance().currentUser ?: return
        val db = FirebaseFirestore.getInstance()

        val userRef = db.collection("users").document(user.uid)

        userRef.get().addOnSuccessListener { doc ->
            val oldHigh = doc.getLong("highScore") ?: 0

            if (score > oldHigh) {
                userRef.update("highScore", score)
            }
        }
    }
}
