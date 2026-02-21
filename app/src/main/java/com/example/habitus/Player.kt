
package com.example.habitus

data class Player(
    var xp: Int = 0,
    var level: Int = 1
) {
    fun addXp(value: Int) {
        xp += value
        while (xp >= 100) {
            xp -= 100
            level++
        }
    }
}
