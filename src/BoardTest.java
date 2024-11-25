import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Board.java
 * This class validates word placement logic, including edge cases with blank tiles and premium squares.
 */
public class BoardTest {
    private Board board;

    /**
     * Sets up a new Board instance before each test.
     */
    @BeforeEach
    public void setup() {
        board = new Board();
    }

    /**
     * Tests successful horizontal word placement.
     */
    @Test
    public void testPlaceHorizontalWordSuccessfully() {
        Tile[] word = { new Tile('H'), new Tile('E'), new Tile('L'), new Tile('L'), new Tile('O') };
        boolean placed = (board.enterWord(word, 7, 7, true) != -1);  // Place "HELLO" horizontally

        assertTrue(placed, "Word should be placed successfully on the board");
    }

    /**
     * Tests successful vertical word placement.
     */
    @Test
    public void testPlaceVerticalWordSuccessfully() {
        Tile[] word = { new Tile('H'), new Tile('I') };
        boolean placed = (board.enterWord(word, 5, 5, false) != -1);  // Place "HI" vertically

        assertTrue(placed, "Word should be placed successfully on the board");
    }

    /**
     * Tests word placement that goes out of board bounds.
     */
    @Test
    public void testWordPlacementOutOfBounds() {
        Tile[] word = { new Tile('H'), new Tile('I'), new Tile('T') };
        boolean placed = (board.enterWord(word, 14, 14, true) != -1);  // Attempt to place out of bounds

        assertFalse(placed, "Word should not be placed if it goes out of board bounds");
    }

    /**
     * Tests word placement using a blank tile as a wildcard.
     */
    @Test
    public void testPlaceWordWithBlankTile() {
        Tile blankTile = new Tile('?');
        blankTile.assignWildValue('B'); // Assign the blank tile to 'B'
        Tile[] word = { blankTile, new Tile('A'), new Tile('T') }; // Word: "BAT" with a blank tile
        boolean placed = (board.enterWord(word, 7, 7, true) != -1); // Place horizontally

        assertTrue(placed, "Word with blank tile should be placed successfully");
    }

    /**
     * Tests word placement on a premium square.
     */
    @Test
    public void testPremiumSquarePlacement() {
        Tile[] word = { new Tile('C'), new Tile('A'), new Tile('T') };
        int score = board.enterWord(word, 5, 5, true); // Triple word bonus

        assertEquals(11, score, "Score should include the triple word bonus for 'CAT'");
    }
}

