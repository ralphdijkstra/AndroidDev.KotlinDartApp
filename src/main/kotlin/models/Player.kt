package org.example.models

import kotlin.math.roundToInt
import kotlin.properties.Delegates

interface Throwable {
    fun playTurn(first: String?, second: String?, third: String?): Turn
}

abstract class Player(val name: String, startingScore: Int = 501) : Throwable {
    protected val turns = mutableListOf<Turn>()
    private var scorePerArrow: Boolean = true

    var remainingScore: Int by Delegates.observable(startingScore) { _, old, new ->
        println("Observer: $name score changed: $old → $new")
    }

    val nrTurns : Int
        get() = turns.size

    val average: Double
        get() = if (turns.isNotEmpty()) turns.map { it.totalScore }.average() else 0.0

    val highest: Int
        get() = turns.maxOfOrNull { it.totalScore } ?: 0

    val totalDoubles: Int
        get() = turns.sumOf { it.doubles }

    val totalTriples: Int
        get() = turns.sumOf { it.triples }

    fun setScoreMode(perArrow: Boolean) {
        scorePerArrow = perArrow
    }

    fun isScorePerArrow(): Boolean = scorePerArrow

    fun showStatusBeforeThrow() {
        println("\n${name}'s turn. Remaining score: $remainingScore")
        if (remainingScore < 180) {
            val checkout = CheckoutHelper.getCheckout(remainingScore)
            if (checkout.isNotEmpty()) {
                println("--> Possible checkout: ${checkout.joinToString(", ")}")
            } else {
                println("--> No checkout")
            }
        }
    }

    fun playTurnPrompt(scanner: java.util.Scanner): Turn {
        if (this is BotPlayer) {
            // BotPlayer generates random throws
            return playTurn(null, null, null)
        } else {
            // Explicitly return the result of the loop
            while (true) {
                if (scorePerArrow) {
                    print("$name, enter three throws (T20 D10 5): ")
                } else {
                    print("$name, enter total score for this turn (e.g., 140): ")
                }

                val input = scanner.nextLine().trim().split(" ")

                val isValid = if (scorePerArrow) {
                    input.size == 3 && input.all { it.matches(Regex("([tTdD]?\\d{1,2}|bull|bullseye)")) }
                } else {
                    input.size == 1 && input[0].toIntOrNull() != null
                }

                if (!isValid) {
                    println("Invalid input, try again.")
                    continue
                }

                // Guaranteed Turn returned
                if (scorePerArrow) {
                    return playTurn(input[0], input[1], input[2])
                } else {
                    return playTurn(input[0], null, null)
                }
            }
        }
    }

}

fun Player.summarize(): String {
    return """
        Stats for $name:
        Average score: ${average.roundToInt()}
        Highest turn: $highest
        Number of turns: $nrTurns
        Current score: $remainingScore
        ${if (isScorePerArrow()) "Total doubles hit: $totalDoubles" else ""}
        ${if (isScorePerArrow()) "Total triples hit: $totalTriples" else ""}
    """.trimIndent()
}

