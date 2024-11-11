public class Tile {
    private char letter;
    private int score;

    // Constructor
    public Tile(char letter) {
        this.letter = letter;
        this.score = calculateScore(letter);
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

    public void assignWildValue(char letter){
        this.letter = letter;
    }

    // Getter for letter
    public char getLetter() {
        return letter;
    }

    // Getter for score
    public int getScore() {
        return score;
    }
}
