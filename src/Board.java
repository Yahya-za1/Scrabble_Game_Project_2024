/**
 * Class Author: Salim Habbal
 */

import java.util.Arrays;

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

    /**
     * Enters word onto the Board (vertical or horizontal)
     */
    public  boolean enterWord(Tile[] word, int row, int collumn, boolean horizontal){

        if(horizontal){
            // First check if word even fits
            if((collumn + word.length) > SIZE){
                System.out.println("Word does not work horizontally, try another");
                return false;
            }
            int i = 0;
            while (i < word.length) {
                grid[row][collumn + i] = word[i];  // Places each Tile object
                i++;
            }
        }
        else
        {
            // First check if word even fits
            if((row + word.length) > SIZE) {
                System.out.println("Word does not work vertically, try another");
                return false;
            }
            int i = 0;
            while (i < word.length) {
                grid[row + i][collumn] = word[i];  // Places each Tile object
                i++;
            }
        }
        return true;
    }
}
