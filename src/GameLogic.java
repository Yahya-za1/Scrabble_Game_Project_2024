/**
 * Class Author: Salim Habbal
 */
public class GameLogic {
    private Board board;  // Game board
    private Player[] players;  // Array of players
    private int currentPlayerIndex;  // Index to track the current player
    private ScrabbleFrame frame;  // Reference to the GUI frame

    public GameLogic(Player[] players, Board board, ScrabbleFrame frame) {
        this.players = players;
        this.board = board;
        this.frame = frame;
        this.currentPlayerIndex = 0;  // Start with the first player
    }

    // Main game loop
    public void startGame() {
        while (true) {
            Player currentPlayer = players[currentPlayerIndex];
            System.out.println(currentPlayer.getName() + "'s turn.");

            // Simulate player's action (Play word or pass turn)
            String word = frame.getWordInput();
            if (word == null || word.trim().equalsIgnoreCase("pass")) {
                passTurn();
                continue;
            }

            // Validate and process the word
            Tile[] wordTiles = currentPlayer.getTilesForWord(word.trim());
            if (wordTiles == null) {
                frame.showMessage("Invalid word or insufficient tiles!");
                continue;
            }

            // Get position and orientation from the player
            int row = frame.getRowInput();
            int col = frame.getColInput();
            boolean horizontal = frame.isHorizontal();

            // Place the word on the board
            int score = board.enterWord(wordTiles, row, col, horizontal);
            if (score == -1) {
                frame.showMessage("Invalid word placement!");
                continue;
            }

            // Update player score and remove used tiles
            currentPlayer.addScore(score);
            currentPlayer.removeTiles(word);

            // Update the GUI and move to the next player
            updateGUI();
            nextPlayer();
        }
    }

    // Method to pass the turn to the next player
    private void passTurn() {
        frame.showMessage(players[currentPlayerIndex].getName() + " passed their turn.");
        nextPlayer();
    }

    // Method to update the GUI
    private void updateGUI() {
        frame.updateBoardAndScores(board.getGrid(), getScores());
    }

    // Method to switch to the next player
    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
    }

    // Helper method to get the scores of all players
    private int[] getScores() {
        int[] scores = new int[players.length];
        for (int i = 0; i < players.length; i++) {
            scores[i] = players[i].getScore();
        }
        return scores;
    }
}
