public class Tile {
    private char letter;
    private int score;

    // Constructor
    public Tile(char letter, int score) {
        this.letter = letter;
        this.score = score;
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
