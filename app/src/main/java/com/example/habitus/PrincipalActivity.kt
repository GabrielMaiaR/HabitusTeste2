package com.example.habitus

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.habitus.databinding.ActivityPrincipalBinding

class PrincipalActivity : AppCompatActivity() {

    private var xpAtual = 0
    private var level = 1
    private var streak = 1
    private var repeticoesHoje = 0

    private lateinit var binding: ActivityPrincipalBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPrincipalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        atualizarUI(0)

        // BOTÕES DE CATEGORIA (precisam existir no XML)

        binding.btnSaude.setOnClickListener {
            ganharXp(Categoria.SAUDE)
        }

        binding.btnEstudo.setOnClickListener {
            ganharXp(Categoria.ESTUDO)
        }

        binding.btnRegistrar.setOnClickListener {
            Toast.makeText(this, "Selecione uma categoria acima", Toast.LENGTH_SHORT).show()
        }
    }

    // 🔥 SISTEMA DE XP COM IA
    private fun ganharXp(categoria: Categoria) {

        val xp = XpAI.calcularXp(categoria, streak, repeticoesHoje)

        xpAtual += xp
        repeticoesHoje++

        if (xpAtual >= 100) {
            level++
            xpAtual = 0
            Toast.makeText(this, "LEVEL UP!", Toast.LENGTH_SHORT).show()
        }

        atualizarUI(xp)
    }

    // 🔥 ATUALIZA INTERFACE
    private fun atualizarUI(xpGanho: Int) {

        binding.progressXp.progress = xpAtual
        binding.txtLevel.text = "Level $level"

        val rank = RankEngine.calcularRank(level)
        binding.txtNome.text = "Hunter Rank: $rank"

        if (xpGanho > 0) {
            Toast.makeText(this, "+$xpGanho XP", Toast.LENGTH_SHORT).show()
        }
    }
}