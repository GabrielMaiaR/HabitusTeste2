package com.example.habitus


import kotlin.math.ln
import kotlin.random.Random

object XpAI {

    fun calcularXp(
        categoria: Categoria,
        streak: Int,
        repeticoesHoje: Int
    ): Int {

        val base = categoria.peso * 10
        val bonusStreak = (ln((streak + 1).toDouble()) * 8).toInt()
        val penalidadeRepeticao = repeticoesHoje * 3
        val variacao = Random.nextInt(0, 6)

        val xpFinal = base + bonusStreak + variacao - penalidadeRepeticao

        return xpFinal.coerceAtLeast(5)
    }
}