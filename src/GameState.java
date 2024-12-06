import java.io.Serializable;

public class GameState implements Serializable {
    private final Tile[][] boardState;
    private final Player[] players;
    private final int currentPlayer;

    /**
     * Constructor to initialize the game state.
     */
    public GameState(Tile[][] boardState, Player[] players, int currentPlayer) {
        this.boardState = deepCopyBoard(boardState);
        this.players = deepCopyPlayers(players);
        this.currentPlayer = currentPlayer;
    }

    public Tile[][] getBoardState() {
        return deepCopyBoard(boardState); // Return a copy of the board state
    }

    public Player[] getPlayers() {
        return deepCopyPlayers(players); // Return a copy of the players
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

