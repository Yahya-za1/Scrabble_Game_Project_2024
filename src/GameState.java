import java.io.Serializable;

public class GameState implements Serializable {
    private final Tile[][] boardState;
    private final Player[] players;
    private final int currentPlayer;
    private final TileBag tileBag; // Store the state of the TileBag

    /**
     * Constructor to initialize the game state.
     */
    public GameState(Tile[][] boardState, Player[] players, int currentPlayer, TileBag tileBag) {
        this.boardState = deepCopyBoard(boardState);
        this.players = deepCopyPlayers(players);
        this.currentPlayer = currentPlayer;
        this.tileBag = new TileBag(tileBag); // Use a copy constructor for TileBag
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

    public TileBag getTileBag() {
        return new TileBag(tileBag); // Return a copy of the tile bag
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

