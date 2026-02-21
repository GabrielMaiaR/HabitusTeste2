object RankEngine {

    fun calcularRank(level: Int): String {
        return when {
            level >= 50 -> "SS"
            level >= 40 -> "S"
            level >= 30 -> "A"
            level >= 20 -> "B"
            level >= 10 -> "C"
            level >= 5 -> "D"
            else -> "E"
        }
    }
}