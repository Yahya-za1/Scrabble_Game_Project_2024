/**
 * Class Author: Salim Habbal
 */

public class Board {

    // Constant for size of the board
    private static final int SIZE = 15;

    // Boars is a array Tiles
    private Tile[][] grid;

    /**
     * Creates Board with empty spaces
     */
    public Board(){
        grid = new Tile[SIZE][SIZE];
    }
}
