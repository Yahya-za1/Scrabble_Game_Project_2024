import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for the combined functionality of Board and Player.
 * This class validates interactions between blank tiles, premium squares, and scoring.
 */
public class IntegrationTest {
    private Board board;
    private Player player;

    /**
     * Sets up a new Board and Player instance before each test.
     */
    @BeforeEach
    public void setup() {
        board = new Board();
        player = new Player("Test Player");
    }

    /**
     * Tests scoring a word with both a blank tile and a premium square.
     */
    @Test
    public void testBlankTileWithPremiumSquare() {
        Tile blankTile = new Tile('?');
        blankTile.assignWildValue('B');
        Tile[] word = { blankTile, new Tile('A'), new Tile('T') }; // Word: "BAT"

        // Place the word on a predefined triple word square (e.g., 5, 5)
        int score = board.enterWord(word, 5, 5, true); // Triple word bonus
        player.addScore(score);

        assertEquals(2, player.getScore(), "Score should include premium word bonus; blank tile contributes 0 points");
    }

    /**
     * Tests scoring a word using multiple premium squares.
     */
    @Test
    public void testMultiplePremiumSquaresInOneWord() {
        Tile[] word = { new Tile('C'), new Tile('A'), new Tile('T') }; // Word: "CAT"

        int score = board.enterWord(word, 6, 6, true); // Apply 2 double letter squares
        player.addScore(score);

        // Calculate expected score: 'C' and 'T' gets double points, so ((3*2) + 1 + (1*2)) = 9
        assertEquals(9, player.getScore(), "Score should include both double letter bonuses");
    }
}
