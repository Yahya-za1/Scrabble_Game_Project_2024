/**
 * Entry point for the Scrabble game.
 * This class initializes the game by setting up players
 * and starting the game loop through GameLogic.
 */

import javax.swing.*;

public class Game {
    public static void main(String[] args) {
        // Setup players
        int numPlayers = Integer.parseInt(JOptionPane.showInputDialog("Enter number of players (2-4):"));
        Player[] players = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            String name = JOptionPane.showInputDialog("Enter name for Player " + (i + 1) + ":");
            players[i] = new Player(name);
        }

        // Initialize game components
        Board board = new Board();
        ScrabbleFrame frame = new ScrabbleFrame(board, players);

        // Game loop
        JOptionPane.showMessageDialog(null, "Game started!");
        GameLogic gameLogic = new GameLogic(players, board, frame);
        gameLogic.startGame();  // Start the game logic loop
    }
}

