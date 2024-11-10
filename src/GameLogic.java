/**
 * Class Author: Salim Habbal
 */
import java.util.Scanner;

public class GameLogic {
    private Board board;
    private Player[] players;
    private TileBag bag;
    private Dictionary dictionary;
    private int currentPlayer;

    // Sets up the game.
    public GameLogic(String[] playerNames) {
        board = new Board();
        bag = new TileBag();
        dictionary = new Dictionary("WordDictionary/words.txt");  // Loads words from the dictionary file
        players = new Player[playerNames.length];
        for (int i = 0; i < playerNames.length; i++) {
            players[i] = new Player(playerNames[i]);
            players[i].drawHand(bag);
        }
        currentPlayer = 0;  // Start with the first player
    }

    // Starts the game
    public void startGame() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            board.currentBoard();
            Player player = players[currentPlayer];
            System.out.println(player.getName() + "'s turn.");

            System.out.println("Your letters: " + player.showTiles());  // Shows letters the player has

            System.out.println("Enter word, row, column, and orientation (H/V) or 'pass':");

            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("pass")) {
                nextPlayer();
                continue;
            }

            String[] parts = input.split(" ");
            if (parts.length != 4) {
                System.out.println("Invalid input format. Please try again.");
                continue;
            }

            String wordInput = parts[0].toUpperCase();  // Allow any word directly
            int row, column;
            boolean horizontal;

            try {
                row = Integer.parseInt(parts[1]);
                column = Integer.parseInt(parts[2]);
                horizontal = parts[3].equalsIgnoreCase("H");
            } catch (NumberFormatException e) {
                System.out.println("Invalid row/column. Please try again.");
                continue;
            }

            // Create tiles from the input word
            Tile[] wordTiles = player.getTilesForWord(wordInput);
            int turnScore = board.enterWord(wordTiles, row, column, horizontal, dictionary);
            if (wordTiles != null && turnScore != -1) {
                System.out.println("Word placed successfully!");
                //player.addPointsForWord(wordTiles);  // Updates the player's score
                player.addScore(turnScore);
                System.out.println(player.getName() + "'s score: " + player.getScore());  // Displays updated score
                player.removeTiles(wordInput);  // Removes used tiles from player's letters
                nextPlayer();
            } else {
                System.out.println("Invalid move. Try another.");
            }
        }
    }

    // Moves to the next player
    private void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % players.length;
    }

    // Helper method to create tiles from a word (each letter will be converted to a Tile)
    private Tile[] createTilesFromWord(String word) {
        Tile[] tiles = new Tile[word.length()];
        for (int i = 0; i < word.length(); i++) {
            char letter = word.charAt(i);
            int score = getLetterScore(letter); // Simple method to determine letter score, could be more detailed
            tiles[i] = new Tile(letter);
        }
        return tiles;
    }

    // Simplified scoring system (could be improved)
    private int getLetterScore(char letter) {
        switch (Character.toUpperCase(letter)) {
            case 'A': case 'E': case 'I': case 'O': case 'N': case 'R': case 'T': case 'L': case 'S': case 'U':
                return 1;
            case 'D': case 'G':
                return 2;
            case 'B': case 'C': case 'M': case 'P':
                return 3;
            case 'F': case 'H': case 'V': case 'W': case 'Y':
                return 4;
            case 'K':
                return 5;
            case 'J': case 'X':
                return 8;
            case 'Q': case 'Z':
                return 10;
            default:
                return 1;
        }
    }
}
