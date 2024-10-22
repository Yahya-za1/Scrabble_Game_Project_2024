/**
 * Class Author: Salim Habbal
 */

import java.util.Scanner;
import java.util.Arrays;

public class GameLogic {
    private Board board;
    private Player[] players;
    private Dictionary dictionary;
    private int currentPlayer;

    /**
     * Sets up the game.
     */
    public GameLogic(String[] playerNames) {

        board = new Board();
        dictionary = new Dictionary("words.txt");  // Loads words
        players = new Player[playerNames.length];

        int i = 0;
        while (i < playerNames.length) {
            players[i] = new Player(playerNames[i]); // Creates players
            i++;
        }
        currentPlayer = 0;  // Starts with first player
    }

    /**
     * Starts the game
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);  // Reads user input

        while (true) {
            board.currentBoard();  // Displays current board

            Player player = players[currentPlayer];  // Gets current player

            // Displays tiles in current players hand
            System.out.println(player.getName() + "'s turn with Tiles: " + player.showTiles());
            System.out.println("Enter word, row, collumn, and orientation (H/V) or 'pass':");

            String input = scanner.nextLine();  // Reads player input

            // To pass turn
            if (input.equalsIgnoreCase("pass")) {
                nextPlayer();
                continue;
            }

            // Parse the input into word, row, collumn, and orientation
            String[] parts = input.split(" ");
            String wordInput = parts[0];               // The word created by the player
            int row = Integer.parseInt(parts[1]);      // Row
            int collumn = Integer.parseInt(parts[2]);  // Collumn
            boolean horizontal = parts[3].equalsIgnoreCase("H");  // Orientation in which placed

            // Converts the word into Tiles
            Tile[] word = player.getTilesForWord(wordInput);

            // Validates and places the word if possible
            if(word != null && dictionary.isValidWord(wordInput) && board.enterWord(word, row, collumn, horizontal)) {
                player.removeTiles(wordInput);  // Removes used tiles from player inventory
                nextPlayer();  // Moves onto next player
            } else {
                System.out.println("Invalid move try another");
            }
        }
    }

    /**
     * Moves onto next player
     */
    private void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % players.length;
    }
}
