package com.example.habitus

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.habitus.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var player: Player
    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        player = Player()
        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        binding.btnAdicionar.setOnClickListener {
            val nome = binding.editNome.text.toString()
            val xp = binding.editXp.text.toString().toIntOrNull() ?: 0

            val habit = Habit(nome, xp)
            concluirHabit(habit)
        }

        atualizarUI()
    }

    private fun concluirHabit(habit: Habit) {
        player.addXp(habit.xp)
        salvarPlayer()
        atualizarUI()
        Toast.makeText(this, "+${habit.xp} XP!", Toast.LENGTH_SHORT).show()
    }

    private fun atualizarUI() {
        binding.txtLevel.text = "Level: ${player.level}"
        binding.txtXp.text = "XP: ${player.xp}/100"
        binding.progressBar.progress = player.xp
    }

    private fun salvarPlayer() {
        val userId = auth.currentUser?.uid ?: return

        val data = hashMapOf(
            "xp" to player.xp,
            "level" to player.level
        )

        db.collection("users")
            .document(userId)
            .set(data)
    }
}