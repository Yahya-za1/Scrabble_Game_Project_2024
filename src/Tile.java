import java.io.Serializable;

public class Tile implements Serializable {
    private char letter;
    private int score;
    private boolean isBlank;


    // Constructor
    public Tile(char letter) {
        this.letter = letter;
        this.isBlank = (letter == '?');
        this.score = isBlank ? 0 : calculateScore(letter);
    }
    // constructor
    public Tile(Tile other) {
        this.letter = other.letter;
        this.score = other.score;
    }

    // Calculate score based on the letter value
    private int calculateScore(char letter) {
        switch (Character.toUpperCase(letter)) {
            case 'A': case 'E': case 'I': case 'L': case 'N': case 'O': case 'R': case 'S': case 'T': case 'U':
                return 1;
            case 'D': case 'G':
                return 2;
            case 'B': case 'C': case 'M': case 'P':
                return 3;
            case 'F': case 'H': case 'V': case 'W': case 'Y':
                return 4;
            case 'K':
                return 5;
            case 'J': case 'X':
                return 8;
            case 'Q': case 'Z':
                return 10;
            default:
                return 0;  // Blank tile or unrecognized character
        }
    }

    // Assign value to blank tile
    public void assignWildValue(char letter) {
        if (isBlank) {
            this.letter = letter;
            System.out.println("Blank tile assigned to: " + letter); // Debug log
        }
    }


    // Getter for letter
    public char getLetter() {
        return letter;
    }

    // Getter for score
    public int getScore() {
        return score;
    }

    // Method to check if the tile is blank
    public boolean isBlank() {
        return isBlank;
    }
}
