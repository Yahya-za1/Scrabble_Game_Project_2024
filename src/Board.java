
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;
import java.io.File;
import java.util.Arrays;

public class Board {
    // Constant for size of the board
    private static final int SIZE = 15;

    // Board is an array of Tiles
    private Tile[][] grid;
    private Dictionary dictionary;
    private int[][] premiumSquares; // Grid to store premium square info (using constants)



    public Tile[][] getGrid() {
        return grid;
    }

    // Creates Board with empty spaces
    public Board() {
        grid = new Tile[SIZE][SIZE];
        dictionary = new Dictionary("WordDictionary/words.txt");  // Loads words from the dictionary file
        premiumSquares = new int[SIZE][SIZE]; // Initialize premium square grid
        initializePremiumSquares();

    }
    private void initializePremiumSquares() {
        // Initialize all squares to NONE by default
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                premiumSquares[row][col] = PremiumSquares.NONE;
            }
        }
        //triple word
        premiumSquares[0][0] = PremiumSquares.TRIPLE_WORD;
        premiumSquares[0][7] = PremiumSquares.TRIPLE_WORD;
        premiumSquares[0][14] = PremiumSquares.TRIPLE_WORD;
        premiumSquares[7][0] = PremiumSquares.TRIPLE_WORD;
        premiumSquares[7][14] = PremiumSquares.TRIPLE_WORD;
        premiumSquares[14][0] = PremiumSquares.TRIPLE_WORD;
        premiumSquares[14][7] = PremiumSquares.TRIPLE_WORD;
        premiumSquares[14][14] = PremiumSquares.TRIPLE_WORD;
        //double word
        premiumSquares[1][1] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[2][2] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[3][3] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[4][4] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[13][13] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[12][12] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[11][11] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[10][10] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[13][1] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[12][2] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[11][3] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[10][4] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[1][13] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[2][12] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[3][11] = PremiumSquares.DOUBLE_WORD;
        premiumSquares[4][10] = PremiumSquares.DOUBLE_WORD;
        //triple letter
        premiumSquares[5][1] = PremiumSquares.TRIPLE_LETTER;
        premiumSquares[9][1] = PremiumSquares.TRIPLE_LETTER;
        premiumSquares[5][5] = PremiumSquares.TRIPLE_LETTER;
        premiumSquares[5][9] = PremiumSquares.TRIPLE_LETTER;
        premiumSquares[5][13] = PremiumSquares.TRIPLE_LETTER;
        premiumSquares[9][9] = PremiumSquares.TRIPLE_LETTER;
        premiumSquares[9][5] = PremiumSquares.TRIPLE_LETTER;
        premiumSquares[9][13] = PremiumSquares.TRIPLE_LETTER;
        //double letter
        premiumSquares[0][3] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[7][3] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[14][3] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[0][11] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[7][11] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[14][11] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[6][6] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[8][6] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[6][8] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[8][8] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[3][0] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[3][14] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[11][0] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[11][14] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[6][2] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[8][2] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[6][12] = PremiumSquares.DOUBLE_LETTER;
        premiumSquares[8][12] = PremiumSquares.DOUBLE_LETTER;
    }

    public int getPremiumSquare(int row, int col) {
        return premiumSquares[row][col];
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
        // Log the word being attempted
        String placedWord = getWordString(word);
        System.out.println("Attempting to place the word: " + placedWord +
                " at row: " + row + ", column: " + column +
                ", orientation: " + (horizontal ? "Horizontal" : "Vertical"));

        Tile[][] tempBoard = new Tile[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                tempBoard[i][j] = grid[i][j];
            }
        }

        int totalScore = 0;       // Total score for the word
        int wordMultiplier = 1;   // Multiplier for the entire word
        boolean newTilePlaced = false; // Tracks if at least one new tile was placed

        for (int i = 0; i < word.length; i++) {
            int currentRow = horizontal ? row : row + i;
            int currentCol = horizontal ? column + i : column;
            System.out.println("Placing tile: " + word[i].getLetter() +
                    " at row: " + currentRow + ", column: " + currentCol);

            // Check if the current position already contains a tile
            if (grid[currentRow][currentCol] != null) {
                // Ensure the tile matches the existing one on the board
                if (grid[currentRow][currentCol].getLetter() != word[i].getLetter()) {
                    System.out.println("Word overlaps with a conflicting existing word.");
                    return -1; // Invalid placement
                }
                System.out.println("Tile matches existing letter. Adding its score.");


                // Add score for the existing tile (no premium applied)
                totalScore += grid[currentRow][currentCol].getScore();
            } else {
                // Place the new tile and calculate its score
                System.out.println("Placing new tile.");

                tempBoard[currentRow][currentCol] = word[i];
                newTilePlaced = true; // Track that a new tile was placed

                int premium = premiumSquares[currentRow][currentCol];
                if (premium == PremiumSquares.DOUBLE_LETTER) {
                    System.out.println("Double Letter bonus applied.");
                    totalScore += word[i].getScore() * 2; // Double letter bonus
                } else if (premium == PremiumSquares.TRIPLE_LETTER) {
                    System.out.println("Triple Letter bonus applied.");
                    totalScore += word[i].getScore() * 3; // Triple letter bonus
                } else {
                    totalScore += word[i].getScore(); // Regular score
                }

                // Apply word multipliers for new tiles
                if (premium == PremiumSquares.DOUBLE_WORD) {
                    System.out.println("Double Word bonus applied.");
                    wordMultiplier *= 2; // Double word multiplier
                } else if (premium == PremiumSquares.TRIPLE_WORD) {
                    System.out.println("Triple Word bonus applied.");
                    wordMultiplier *= 3; // Triple word multiplier
                }
            }
        }

        // Ensure at least one new tile was placed
        if (!newTilePlaced) {
            System.out.println("Cannot place word: No new tiles were placed.");
            return -1; // Invalid move
        }

        // Apply word multiplier to the total score
        totalScore *= wordMultiplier;

        // Validate the word using the dictionary
        if (!dictionary.isWord(getWordString(word))) {
            System.out.println("Cannot place word: The word '" + placedWord + "' is not a valid dictionary word.");
            return -1; // Invalid word
        }

        // Commit the word to the board if everything is valid
        grid = tempBoard;
        System.out.println("Word '" + placedWord + "' placed successfully! Total score: " + totalScore);

        return totalScore; // Return the total calculated score
    }




    private String getWordString(Tile[] word) {
        StringBuilder wordString = new StringBuilder();
        for (Tile tile : word) {
            wordString.append(tile.getLetter());
        }
        return wordString.toString();
    }
    public void loadCustomBoard(String filePath) {
        try {
            // Parse the XML file
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(new File(filePath));

            // Validate and parse board size
            NodeList sizeNodes = document.getElementsByTagName("size");
            int size = Integer.parseInt(sizeNodes.item(0).getTextContent());
            if (size != SIZE) {
                throw new IllegalArgumentException("Invalid board size: Expected " + SIZE);
            }

            // Reset premiumSquares to default (NONE)
            for (int row = 0; row < SIZE; row++) {
                for (int col = 0; col < SIZE; col++) {
                    premiumSquares[row][col] = PremiumSquares.NONE;
                }
            }

            // Parse premium square configurations
            NodeList squareNodes = document.getElementsByTagName("square");
            for (int i = 0; i < squareNodes.getLength(); i++) {
                Element square = (Element) squareNodes.item(i);

                int row = Integer.parseInt(square.getAttribute("row"));
                int col = Integer.parseInt(square.getAttribute("col"));
                String type = square.getAttribute("type");

                // Validate square type
                int premiumType = switch (type) {
                    case "TRIPLE_WORD" -> PremiumSquares.TRIPLE_WORD;
                    case "DOUBLE_WORD" -> PremiumSquares.DOUBLE_WORD;
                    case "TRIPLE_LETTER" -> PremiumSquares.TRIPLE_LETTER;
                    case "DOUBLE_LETTER" -> PremiumSquares.DOUBLE_LETTER;
                    default -> throw new IllegalArgumentException("Invalid square type: " + type);
                };

                // Validate coordinates
                if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
                    throw new IllegalArgumentException("Invalid square coordinates: row=" + row + ", col=" + col);
                }

                // Assign premium type
                premiumSquares[row][col] = premiumType;
            }

            System.out.println("Custom board loaded successfully.");
        } catch (Exception e) {
            System.err.println("Error loading custom board: " + e.getMessage());
        }
    }

}

