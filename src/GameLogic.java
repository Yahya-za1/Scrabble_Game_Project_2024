/**
 * Class Author: Salim Habbal
 */
import java.util.Scanner;

public class GameLogic {
    private Board board;
    private Player[] players;
    private TileBag bag;
    private int currentPlayer;
    private int numpasses; //game ends if both players pass twice

    // Sets up the game.
    public GameLogic(String[] playerNames) {
        board = new Board();
        bag = new TileBag();
        players = new Player[playerNames.length];
        for (int i = 0; i < playerNames.length; i++) {
            players[i] = new Player(playerNames[i]);
            players[i].drawHand(bag);
        }
        currentPlayer = 0;  // Start with the first player
        numpasses = 0;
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
                numpasses += 1;
                if (numpasses == 4) {
                    endGame();
                }
                nextPlayer();
                continue;
            } else {
                numpasses = 0;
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
            int turnScore = board.enterWord(wordTiles, row, column, horizontal);
            if (wordTiles != null && turnScore != -1) {
                System.out.println("Word placed successfully!");
                player.addScore(turnScore); // changed how score is added due to allow intersecting words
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

    //ends the game for when neither player moves for 4 turns
    private void endGame(){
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
