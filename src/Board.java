/**
 * Class Author: Salim Habbal
 */

import java.util.Arrays;

public class Board {
    // Constant for size of the board
    private static final int SIZE = 15;

    // Board is an array of Tiles
    private Tile[][] grid;
    
    public Tile[][] getGrid() {
        return grid;
    }

    // Creates Board with empty spaces
    public Board() {
        grid = new Tile[SIZE][SIZE];
    }

    // Shows the Board in the console ('.' = empty space)
    public void currentBoard() {
        System.out.println("\nCurrent Board:");

        // Prints column headers
        System.out.print("   "); // Space for row numbers
        for (int col = 0; col < SIZE; col++) {
            System.out.print((char) ('A' + col) + " ");
        }
        System.out.println();

        // Prints each row with row numbers on the left
        for (int row = 0; row < SIZE; row++) {
            System.out.printf("%2d ", row + 1); // Row number
            for (int col = 0; col < SIZE; col++) {
                Tile tile = grid[row][col];
                if (tile == null) {
                    System.out.print(". ");
                } else {
                    System.out.print(tile.getLetter() + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // Enters word onto the Board (vertical or horizontal)
    public boolean enterWord(Tile[] word, int row, int column, boolean horizontal) {
        if (horizontal) {
            if ((column + word.length) > SIZE) {
                System.out.println("Word does not fit horizontally.");
                return false;
            }
            for (int i = 0; i < word.length; i++) {
                grid[row][column + i] = word[i];
            }
        } else {
            if ((row + word.length) > SIZE) {
                System.out.println("Word does not fit vertically.");
                return false;
            }
            for (int i = 0; i < word.length; i++) {
                grid[row + i][column] = word[i];
            }
        }
        return true;
    }
}
