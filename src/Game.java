/**
 * Entry point for the Scrabble game.
 * This class initializes the game by setting up players
 * and starting the game loop through GameLogic.
 */

import javax.swing.*;
import java.util.Objects;
import java.util.Scanner;

public class Game {

    public static void main(String[] args) {
        // Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Welcome message and player setup
        System.out.println("Welcome to Scrabble!");
        System.out.print("Enter the number of players: ");
        int numPlayers = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        // Initialize array to store player names
        String[] playerNames = new String[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter name for player " + (i + 1) + ": ");
            playerNames[i] = scanner.nextLine();
        }

        // Initialize game logic with player names and start the game
        GameLogic gameLogic = new GameLogic(playerNames);
        gameLogic.startGame();  // Begin the main game loop

        // Close the scanner
        scanner.close();
    }
}

