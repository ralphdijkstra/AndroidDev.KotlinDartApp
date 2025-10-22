package org.example.models

object CheckoutHelper {
    private val singles = (1..20).map { it.toString() } + listOf("Bull")
    private val doubles = (1..20).map { "D$it" } + listOf("Bull")
    private val triples = (1..20).map { "T$it" }

    private fun dartValue(dart: String) = when (dart.lowercase()) {
        "bull" -> 25
        "bullseye" -> 50
        else -> {
            val number = dart.dropWhile { !it.isDigit() }.toIntOrNull() ?: 0
            when {
                dart.lowercase().startsWith("d") -> 2 * number
                dart.lowercase().startsWith("t") -> 3 * number
                else -> number
            }
        }
    }

    fun getCheckout(score: Int): List<String> {
        if (score > 170 || score < 2) return emptyList()

        doubles.forEach { finish ->
            val finishValue = dartValue(finish)
            if (finishValue > score) return@forEach
            val remaining = score - finishValue

            if (remaining == 0) return listOf(finish)

            (singles + doubles + triples).forEach { first ->
                val remAfterFirst = remaining - dartValue(first)
                if (remAfterFirst < 0) return@forEach
                (singles + doubles + triples).forEach { second ->
                    if (dartValue(second) == remAfterFirst) return listOf(first, second, finish)
                }
            }
        }

        return listOf("NO CHECKOUT")
    }
}
