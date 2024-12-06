/**
 * Class Author: Salim Habbal
 */
import java.util.Objects;
import java.util.Scanner;
import java.util.Stack;

public class GameLogic {
    private Board board;
    private Player[] players;
    private TileBag bag;
    private int currentPlayer;
    private int numpasses; //game ends if both players pass twice
    private AILogic aiLogic;
    private Stack<GameState> undoStack; // Stack to store game states for undo
    private Stack<GameState> redoStack; // Stack to store game states for redo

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
        aiLogic = new AILogic();
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    // Starts the game
    public void startGame() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            board.currentBoard();
            Player player = players[currentPlayer];
            player.drawHand(bag);
            System.out.println(player.getName() + "'s turn.");

            System.out.println("Your letters: " + player.showTiles());  // Shows letters the player has

            System.out.println("Enter word, row, column, and orientation (H/V) or 'pass':");
            System.out.println(player.isAI());
            if (!player.isAI()) {
                System.out.println("human turn");
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("undo")) {
                    if (!undo()) {
                        System.out.println("No moves to undo!");
                    } else {
                        System.out.println("Undo successful.");
                    }
                    continue;
                }

                if (input.equalsIgnoreCase("redo")) {
                    if (!redo()) {
                        System.out.println("No moves to redo!");
                    } else {
                        System.out.println("Redo successful.");
                    }
                    continue;
                }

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

                // If wordTiles contains a blank tile, prompt user for which letter it represents
                // Assign letters to blank tiles
                if (wordTiles != null) {
                    for (Tile tile : wordTiles) {
                        if (tile.isBlank()) {
                            System.out.println("Assign a letter for the blank tile:");
                            String inputLetter = scanner.nextLine();
                            while (inputLetter.length() != 1 || !Character.isLetter(inputLetter.charAt(0))) {
                                System.out.println("Invalid input. Please enter a single letter:");
                                inputLetter = scanner.nextLine();
                            }
                            char letter = inputLetter.toUpperCase().charAt(0);
                            tile.assignWildValue(letter);
                        }
                    }
                }
                // Create tiles from the input word
                if (wordTiles == null) {
                    System.out.println("You don't have the tiles to form this word. Try again.");
                    continue;
                }


                saveState(); // Save the current state before making a move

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
            } else {
                int score = aiLogic.AIMove(player, board);
                if (score == -1){
                    numpasses += 1;
                    if (numpasses == 4) {
                        endGame();
                    }
                    nextPlayer();
                    continue;
                } else {
                    System.out.println("move succeeded: " + score);
                    player.addScore(score);
                    nextPlayer();
                    continue;
                }
            }
        }
    }


    // Moves to the next player
    private void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % players.length;
    }

    //ends the game for when neither player moves for 4 turns
    private void endGame(){
        System.out.println("Game Over! Final Scores:");
        Player winner = players[0];
        for (Player player : players) {
            System.out.println(player.getName() + ": " + player.getScore());
            if (player.getScore() > winner.getScore()) {
                winner = player;
            }
        }
        System.out.println("Winner: " + winner.getName() + " with " + winner.getScore() + " points!");
        System.exit(0); // Exit the program
    }

    // Saves the current state to the undo stack
    public void saveState() {
        if (!undoStack.isEmpty()) {
            GameState lastState = undoStack.peek();
            if (lastState.equals(new GameState(board.getGrid(), players, currentPlayer, bag))) {
                return; // Skip saving duplicate states
            }
        }
        undoStack.push(new GameState(board.getGrid(), players, currentPlayer, bag));
        redoStack.clear(); // Clear redo stack on new action
    }

    // Undoes the last move
    public boolean undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(new GameState(board.getGrid(), players, currentPlayer, bag));
            GameState previousState = undoStack.pop();
            System.out.println("Undoing last move...");
            restoreState(previousState);
            return true;
        }
        System.out.println("No moves to undo.");
        return false;
    }

    // Redoes the last undone move
    public boolean redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(new GameState(board.getGrid(), players, currentPlayer, bag));
            GameState nextState = redoStack.pop();
            System.out.println("Redoing last move...");
            restoreState(nextState);
            return true;
        }
        System.out.println("No moves to redo.");
        return false;
    }

    // Restores a given game state
    private void restoreState(GameState state) {
        board.setBoard(state.getBoardState());
        players = state.getPlayers();
        currentPlayer = state.getCurrentPlayer();
        bag = state.getTileBag(); // Restore the tile bag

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
    // Scoring logic considering premium squares
    private int calculateScore(Tile[] wordTiles, int row, int col, boolean horizontal) {
        int totalScore = 0;
        int wordMultiplier = 1;

        for (int i = 0; i < wordTiles.length; i++) {
            Tile tile = wordTiles[i];
            int premium = board.getPremiumSquare(row, col);

            // Apply premium square bonuses only for newly placed tiles
            if (board.getGrid()[row][col] == null) { // If the tile was not already placed
                if (premium == PremiumSquares.DOUBLE_LETTER) {
                    totalScore += tile.getScore() * 2; // Double letter score
                } else if (premium == PremiumSquares.TRIPLE_LETTER) {
                    totalScore += tile.getScore() * 3; // Triple letter score
                } else {
                    totalScore += tile.getScore();
                }

                if (premium == PremiumSquares.DOUBLE_WORD) {
                    wordMultiplier *= 2; // Double word score
                } else if (premium == PremiumSquares.TRIPLE_WORD) {
                    wordMultiplier *= 3; // Triple word score
                }
            } else {
                totalScore += tile.getScore(); // Tile already placed, no premium applied
            }

            // Move to the next tile position
            if (horizontal) {
                col++;
            } else {
                row++;
            }
        }

        return totalScore * wordMultiplier;
    }

    public Board getBoard() {
        return board;
    }

    public Player[] getPlayers() {
        return players;
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

}
