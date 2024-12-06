import java.io.Serializable;

public class GameState implements Serializable {
    private final Tile[][] boardState;
    private final Player[] players;
    private final int currentPlayer;

    /**
     * Constructor to initialize the game state.
     *
     * @param boardState   The state of the board as a 2D array of Tiles.
     * @param players      An array of players and their current state.
     * @param currentPlayer The index of the current player.
     */
    public GameState(Tile[][] boardState, Player[] players, int currentPlayer) {
        this.boardState = deepCopyBoard(boardState);
        this.players = deepCopyPlayers(players);
        this.currentPlayer = currentPlayer;
    }

    public Tile[][] getBoardState() {
        return boardState;
    }

    public Player[] getPlayers() {
        return players;
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    // Helper method to deep copy the board state
    private Tile[][] deepCopyBoard(Tile[][] original) {
        Tile[][] copy = new Tile[original.length][original[0].length];
        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[i].length; j++) {
                if (original[i][j] != null) {
                    copy[i][j] = new Tile(original[i][j]); // Use a copy constructor
                } else {
                    copy[i][j] = null;
                }
            }
        }
        return copy;
    }

    // Helper method to deep copy the players
    private Player[] deepCopyPlayers(Player[] original) {
        Player[] copy = new Player[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = new Player(original[i]); // Assuming Player has a copy constructor
        }
        return copy;
    }
}

