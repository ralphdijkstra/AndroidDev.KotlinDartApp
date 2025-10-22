package org.example.models

class HumanPlayer(name: String, startingScore: Int = 501) : Player(name, startingScore) {
    override fun playTurn(first: String?, second: String?, third: String?): Turn {
        val turn = Turn.fromStrings(first, second, third, isScorePerArrow())

        // Bust logic
        if (turn.totalScore > remainingScore || remainingScore - turn.totalScore == 1) {
            println("Bust! Score not counted.")
            turns.add(Turn(0,0,0,0))
            return Turn(0,0,0,0)
        }

        remainingScore -= turn.totalScore
        turns.add(turn)
        println("$name scored ${turn.totalScore}. Remaining: $remainingScore")
        return turn
    }
}
