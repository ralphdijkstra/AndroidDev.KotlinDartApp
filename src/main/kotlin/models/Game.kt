package org.example.models

import java.util.Scanner
import kotlin.system.exitProcess

object Game {
    private val players = mutableListOf<Player>()
    private var maxScore: Int = 501
    private val scanner = Scanner(System.`in`)

    fun setupGame() {
        println("Welcome to Kotlin DartCounter!")

        println("Choose max score (301, 501, 701): ")
        val maxInput = scanner.nextLine().trim().toIntOrNull()
        maxScore = if (maxInput in listOf(301, 501, 701)) (maxInput ?: 501) else 501

        print("Enter your name: ")
        val player1Name = scanner.nextLine().trim()

        println("Choose opponent:")
        println("1 - Human")
        println("2 - AI/Robot")
        val choice = scanner.nextLine().trim()
        val player2: Player = if (choice == "1") {
            print("Enter opponent's name: ")
            HumanPlayer(scanner.nextLine().trim(), maxScore)
        } else {
            BotPlayer("AI-Darter", maxScore)
        }

        val player1 = HumanPlayer(player1Name, maxScore)

        println("Do you want to input scores per dart or total per turn?")
        println("1 - Per dart (T20 D10 5)")
        println("2 - Total per turn (e.g., 140)")
        val modeChoice = scanner.nextLine().trim()
        val perArrow = modeChoice == "1"

        player1.setScoreMode(perArrow)
        player2.setScoreMode(perArrow)

        configure(listOf(player1, player2), maxScore)
    }

    private fun configure(playersList: List<Player>, startingScore: Int) {
        players.clear()
        players.addAll(playersList)
        println("\nNew game started with ${players.size} players. Start score: $startingScore\n")
    }

    fun start() {
        println("Game started!")

        while (true) {
            for (player in players) {
                player.showStatusBeforeThrow()

                val turn: Turn = player.playTurnPrompt(scanner)

                if (player.remainingScore == 0) {
                    println("\n${player.name} has won!")

                    // Print the stats
                    showPlayerStats()

                    exitGame()
                }
            }
        }
    }

    fun showPlayerStats() {
        println("\nPlayer Stats:")
        players.forEach { println(it.summarize()) }
    }

    fun exitGame(): Nothing {
        println("Exiting game...")
        exitProcess(0)
    }

}
