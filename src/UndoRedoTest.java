import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UndoRedoTest {
    private GameLogic gameLogic;

    @BeforeEach
    public void setUp() {
        String[] playerNames = {"Player1", "Player2"};
        gameLogic = new GameLogic(playerNames);
    }

    @Test
    public void testUndoRestoresUndoneState() {
        gameLogic.saveState();
        Tile[] tiles = {new Tile('A'), new Tile('B')};
        gameLogic.getBoard().enterWord(tiles, 0, 0, true);
        gameLogic.saveState();
        gameLogic.undo();
        boolean redoResult = gameLogic.redo();
        assertTrue(redoResult);
        Tile[][] redoneBoard = gameLogic.getBoard().getGrid();
        assertNotNull(redoneBoard[0][0]);
        assertEquals('A', redoneBoard[0][0].getLetter());
    }
    @Test
    public void testUndoWithNoMoves() {
        boolean undoResult = gameLogic.undo();
        assertFalse(undoResult);
    }

    @Test
    public void testRedoWithNoMoves() {
        boolean redoResult = gameLogic.redo();
        assertFalse(redoResult);
    }


    @Test
    public void testRedoRestoresUndoneState() {
        gameLogic.saveState();
        Tile[] tiles = {new Tile('A'), new Tile('B')};
        gameLogic.getBoard().enterWord(tiles, 0, 0, true);
        gameLogic.saveState();
        gameLogic.undo();
        boolean redoResult = gameLogic.redo();
        assertTrue(redoResult);
        Tile[][] redoneBoard = gameLogic.getBoard().getGrid();
        assertNotNull(redoneBoard[0][0]);
        assertEquals('A', redoneBoard[0][0].getLetter());
    }

    @Test
    public void testRedoMoves() {
        boolean redoResult = gameLogic.redo();
        assertFalse(redoResult);
    }
}
