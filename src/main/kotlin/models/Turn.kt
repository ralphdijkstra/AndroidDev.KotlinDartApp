package org.example.models

data class Turn(
    var firstArrow: Int = 0,
    var secondArrow: Int = 0,
    var thirdArrow: Int = 0,
    var totalScore: Int = 0,
    var doubles: Int = 0,
    var triples: Int = 0
) {
    fun throwDarts(firstThrow: String?, secondThrow: String?, thirdThrow: String?, isScorePerArrow: Boolean) {
        val isSingle: (String) -> Boolean = { !it.lowercase().startsWith("d") && !it.lowercase().startsWith("t") }
        val isDouble: (String) -> Boolean = { it.lowercase().startsWith("d") }
        val isTriple: (String) -> Boolean = { it.lowercase().startsWith("t") }

        fun validateValue(value: String?): Int {
            val v = value?.lowercase() ?: return 0
            return when (v) {
                "bull" -> 25
                "bullseye" -> 50
                else -> {
                    val numberVal = v.dropWhile { !it.isDigit() }.toIntOrNull() ?: return 0
                    if (numberVal in 1..80) numberVal else 0
                }
            }
        }

        fun getValue(value: String?): Int {
            if (value == null) return 0
            return when {
                isSingle(value) -> validateValue(value)
                isDouble(value) -> {
                    doubles++
                    2 * validateValue(value)
                }
                isTriple(value) -> {
                    triples++
                    3 * validateValue(value)
                }
                else -> 0
            }
        }

        if (isScorePerArrow) {
            firstArrow = getValue(firstThrow)
            secondArrow = getValue(secondThrow)
            thirdArrow = getValue(thirdThrow)
            totalScore = firstArrow + secondArrow + thirdArrow
        } else if (firstThrow != null) {
            totalScore = firstThrow.toIntOrNull() ?: 0
        }
    }

    companion object {
        fun fromStrings(first: String?, second: String?, third: String?, isScorePerArrow: Boolean): Turn =
            Turn().apply { throwDarts(first, second, third, isScorePerArrow) }
    }
}
