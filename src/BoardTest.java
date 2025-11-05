import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    private Board board;

    @BeforeEach
    public void setup() {
        board = new Board();
    }

    @Test
    public void testPlaceHorizontalWordSuccessfully() {
        Tile[] word = { new Tile('H'), new Tile('E'), new Tile('L'), new Tile('L'), new Tile('O') };
        boolean placed = (board.enterWord(word, 7, 7, true) != -1);  // Place "HELLO" horizontally

        assertTrue(placed, "Word should be placed successfully on the board");
    }

    @Test
    public void testPlaceVerticalWordSuccessfully() {
        Tile[] word = { new Tile('H'), new Tile('I') };
        boolean placed = (board.enterWord(word, 5, 5, false) != -1);  // Place "HI" vertically

        assertTrue(placed, "Word should be placed successfully on the board");
    }

    @Test
    public void testWordPlacementOutOfBounds() {
        Tile[] word = { new Tile('H'), new Tile('I'), new Tile('T') };
        boolean placed = (board.enterWord(word, 14, 14, true) != -1);  // Attempt to place out of bounds

        assertFalse(placed, "Word should not be placed if it goes out of board bounds");
    }
}

