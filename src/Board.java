/**
 * Class Author: Salim Habbal
 */

import java.util.Arrays;

public class Board {
    // Constant for size of the board
    private static final int SIZE = 15;

    // Board is an array of Tiles
    private Tile[][] grid;
    private Dictionary dictionary;
    
    public Tile[][] getGrid() {
        return grid;
    }

    // Creates Board with empty spaces
    public Board() {
        grid = new Tile[SIZE][SIZE];
        dictionary = new Dictionary("WordDictionary/words.txt");  // Loads words from the dictionary file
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
    public int enterWord(Tile[] word, int row, int column, boolean horizontal) {
        Tile[][] tempBoard = new Tile[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++){
            for (int j = 0; j < SIZE; j++){
                tempBoard[i][j] = grid[i][j];
            }
        }
        int score = 0;
        String mainString = "";
        if (horizontal) {
            if ((column + word.length) > SIZE) {
                System.out.println("Word does not fit horizontally.");
                return -1;
            }

            for (int i = 0; i < SIZE; i++) {
                if (tempBoard[row][i] != null && (i < column || i >= (column + word.length))){
                    score += tempBoard[row][i].getScore();
                    mainString = mainString.concat(String.valueOf(tempBoard[row][i].getLetter()));
                } else if (tempBoard[row][i] != null) {
                    System.out.println("Word overlaps with existing word.");
                    return -1;
                } else if (tempBoard[row][i] == null && i < column){
                    score = 0;
                    mainString = "";
                } else if (tempBoard[row][i] == null && i >= (column + word.length)) {
                    if (dictionary.isWord(mainString)) {
                        System.out.println(mainString);
                        grid = tempBoard;
                        return score;
                    } else {
                        System.out.println(mainString + " is not a word");
                        return -1;
                    }
                } else {
                    tempBoard[row][i] = word[i-column];
                    mainString = mainString.concat(String.valueOf(tempBoard[row][i].getLetter()));
                    score += tempBoard[row][i].getScore();
                    int branchScore = 0;
                    String branchString = "";
                    for (int j = 0; j < SIZE; j++) {
                        if (tempBoard[j][i] != null) {
                            branchScore += tempBoard[j][i].getScore();
                            branchString = branchString.concat(String.valueOf(tempBoard[j][i].getLetter()));
                        } else if (tempBoard[j][i] == null && j < row) {
                            branchScore = 0;
                            branchString = "";
                        } else if (tempBoard[j][i] == null && j > row) {
                            if (dictionary.isWord(branchString)){
                                System.out.println(branchString);
                                score += branchScore;
                                break;
                            } else if (branchString.length() <= 1) {
                                break;
                            } else {
                                System.out.println(branchString + " is not a word");
                                return -1;
                            }

                        }
                    }
                }
            }
        } else {
            if ((row + word.length) > SIZE) {
                System.out.println("Word does not fit vertically.");
                return -1;
            }

            for (int i = 0; i < SIZE; i++) {
                if (tempBoard[i][column] != null && (i < row || i >= (row + word.length))){
                    score += tempBoard[i][column].getScore();
                    mainString = mainString.concat(String.valueOf(tempBoard[i][column].getLetter()));
                } else if (tempBoard[i][column] != null) {
                    System.out.println("Word overlaps with existing word.");
                    return -1;
                } else if (tempBoard[i][column] == null && i < row){
                    score = 0;
                    mainString = "";
                } else if (tempBoard[i][column] == null && i >= (row + word.length)){
                    if (dictionary.isWord(mainString)) {
                        System.out.println(mainString);
                        grid = tempBoard;
                        return score;
                    } else {
                        System.out.println(mainString + " is not a word");
                        return -1;
                    }
                } else {
                    tempBoard[i][column] = word[i-row];
                    mainString = mainString.concat(String.valueOf(tempBoard[i][column].getLetter()));
                    score += tempBoard[i][column].getScore();
                    int branchScore = 0;
                    String branchString = "";
                    for (int j = 0; j < SIZE; j++) {
                        if (tempBoard[i][j] != null) {
                            branchScore += tempBoard[i][j].getScore();
                            branchString = branchString.concat(String.valueOf(tempBoard[i][j].getLetter()));
                        } else if (tempBoard[i][j] == null && j < row) {
                            branchScore = 0;
                            branchString = "";
                        } else if (tempBoard[i][j] == null && j > row) {
                            if (dictionary.isWord(branchString)){
                                System.out.println(branchString);
                                score += branchScore;
                                break;
                            } else if (branchString.length() <= 1) {
                                break;
                            } else {
                                System.out.println(branchString + " is not a word");
                                return -1;
                            }

                        }
                    }
                }
            }
        }
        return score;
    }
}
