/**
 * Class Author: Salim Habbal
 */
import java.io.*;
import java.util.Objects;
import java.util.Scanner;
import java.util.Stack;

public class GameLogic implements Serializable {
    private static final long serialVersionUID = 1L;

    private Board board;
    private Player[] players;
    private TileBag bag;
    private int currentPlayer;
    private int numpasses; // Game ends if both players pass twice
    private transient AILogic aiLogic; // Mark as transient since it's not serializable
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
        currentPlayer = 0; // Start with the first player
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

            System.out.println("Your letters: " + player.showTiles()); // Shows letters the player has
            System.out.println("Enter word, row, column, and orientation (H/V) or 'pass':");

            if (!player.isAI()) {
                System.out.println("Human turn");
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
                    numpasses++;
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

                String wordInput = parts[0].toUpperCase();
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

                Tile[] wordTiles = player.getTilesForWord(wordInput);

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

                if (wordTiles == null) {
                    System.out.println("You don't have the tiles to form this word. Try again.");
                    continue;
                }

                saveState(); // Save the current state before making a move

                int turnScore = board.enterWord(wordTiles, row, column, horizontal);
                if (turnScore != -1) {
                    System.out.println("Word placed successfully!");
                    player.addScore(turnScore);
                    System.out.println(player.getName() + "'s score: " + player.getScore());
                    player.removeTiles(wordInput);
                    nextPlayer();
                } else {
                    System.out.println("Invalid move. Try another.");
                }
            } else {
                int score = aiLogic.AIMove(player, board);
                if (score == -1) {
                    numpasses++;
                    if (numpasses == 4) {
                        endGame();
                    }
                    nextPlayer();
                } else {
                    System.out.println("Move succeeded: " + score);
                    player.addScore(score);
                    nextPlayer();
                }
            }
        }
    }

    private void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % players.length;
    }

    private void endGame() {
        System.out.println("Game Over! Final Scores:");
        Player winner = players[0];
        for (Player player : players) {
            System.out.println(player.getName() + ": " + player.getScore());
            if (player.getScore() > winner.getScore()) {
                winner = player;
            }
        }
        System.out.println("Winner: " + winner.getName() + " with " + winner.getScore() + " points!");
        System.exit(0);
    }

    public void saveState() {
        undoStack.push(new GameState(board.getGrid(), players, currentPlayer, bag));
        redoStack.clear();
    }

    public boolean undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(new GameState(board.getGrid(), players, currentPlayer, bag));
            GameState previousState = undoStack.pop();
            restoreState(previousState);
            return true;
        }
        return false;
    }

    public boolean redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(new GameState(board.getGrid(), players, currentPlayer, bag));
            GameState nextState = redoStack.pop();
            restoreState(nextState);
            return true;
        }
        return false;
    }

    private void restoreState(GameState state) {
        board.setBoard(state.getBoardState());
        players = state.getPlayers();
        currentPlayer = state.getCurrentPlayer();
        bag = state.getTileBag();
    }

    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        aiLogic = new AILogic(); // Reinitialize transient field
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

