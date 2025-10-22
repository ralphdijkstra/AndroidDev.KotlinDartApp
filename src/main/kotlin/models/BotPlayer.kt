package org.example.models

import kotlin.random.Random

class BotPlayer(name: String, startingScore: Int = 501) : Player(name, startingScore) {
    override fun playTurn(first: String?, second: String?, third: String?): Turn {
        val randomThrow: () -> String = {
            val prefix = listOf("", "d", "t").random()
            val number = Random.nextInt(1, 20)
            prefix + number
        }

        println("$name is throwing...")

        // Use random throws if first/second/third are null
        val turn = Turn.fromStrings(
            first = randomThrow(),
            second = randomThrow(),
            third = randomThrow(),
            isScorePerArrow = true,
        )

        // Bust logic
        if (turn.totalScore > remainingScore || remainingScore - turn.totalScore == 1) {
            println("Bust! Score not counted.")
            turns.add(Turn(0, 0, 0, 0))
            return Turn(0, 0, 0, 0)
        }

        remainingScore -= turn.totalScore
        turns.add(turn)
        println("$name scored ${turn.totalScore}. Remaining: $remainingScore")
        return turn
    }
}
