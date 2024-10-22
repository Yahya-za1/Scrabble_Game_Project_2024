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

    /**
     * Shows what the Board looks like in console
     * ('.' = empty space)
     */
    public void currentBoard(){
        System.out.println("\n Current Board:");

        for(Tile[] row : grid){
            for(Tile tile : row){
                if(tile == null){ // Prints "." if tile is empty
                    System.out.print(". ");
                }
                else
                {  // Gets letter currently on tile
                   System.out.print(tile.getLetter() + " ");
                }
            }
            System.out.println(); // For spacing
        }
        System.out.println(); // For spacing
    }
}
