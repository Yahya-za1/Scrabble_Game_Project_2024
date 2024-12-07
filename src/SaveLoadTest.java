import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class SaveLoadTest {
    private GameLogic gameLogic;
    private static final String TEST_FILE = "test_game_state.ser";
    private static final String CORRUPTED_FILE = "corrupted_game_state.ser";

    @BeforeEach
    public void setUp() {
        String[] playerNames = {"Player1", "Player2"};
        gameLogic = new GameLogic(playerNames);
    }

    @Test
    public void testSaveAndLoadSimpleGameState() {
        try {
            gameLogic.saveState();
            saveGameState(gameLogic);

            GameLogic loadedGame = loadGameState(TEST_FILE);
            assertNotNull(loadedGame, "Loaded game state should not be null.");
            assertEquals(gameLogic.getBoard().getGrid().length, loadedGame.getBoard().getGrid().length, "Board size should match.");
            assertEquals(gameLogic.getPlayers().length, loadedGame.getPlayers().length, "Number of players should match.");
        } catch (IOException e) {
            fail("Unexpected IOException: " + e.getMessage());
        }
    }

    @Test
    public void testSaveAndLoadComplexGameState() {
        try {
            Tile[] tiles = {new Tile('A'), new Tile('B')};
            gameLogic.getBoard().enterWord(tiles, 0, 0, true);
            gameLogic.saveState();
            saveGameState(gameLogic);

            GameLogic loadedGame = loadGameState(TEST_FILE);
            assertNotNull(loadedGame, "Loaded game state should not be null.");
            Tile[][] loadedBoard = loadedGame.getBoard().getGrid();
            assertNotNull(loadedBoard[0][0], "Tile at (0, 0) should not be null.");
            assertEquals('A', loadedBoard[0][0].getLetter(), "Tile at (0, 0) should be 'A'.");
        } catch (IOException e) {
            fail("Unexpected IOException: " + e.getMessage());
        }
    }

    @Test
    public void testLoadFromCorruptedFile() {
        try {
            createCorruptedFile();
            assertThrows(IOException.class, () -> loadGameState(CORRUPTED_FILE), "Loading a corrupted file should throw IOException.");
        } catch (IOException e) {
            fail("Unexpected IOException: " + e.getMessage());
        }
    }
    @Test
    public void testSerialization() {
        String filePath = "test_game_state.ser";
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(gameLogic);
        } catch (IOException e) {
            fail("Serialization failed: " + e.getMessage());
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            GameLogic loadedGame = (GameLogic) in.readObject();
            assertNotNull(loadedGame, "Deserialized game logic should not be null.");
        } catch (IOException | ClassNotFoundException e) {
            fail("Deserialization failed: " + e.getMessage());
        }
    }

    @Test
    public void testLoadFromNonexistentFile() {
        assertThrows(FileNotFoundException.class, () -> {
            loadGameState("nonexistent.ser");
        }, "Loading a nonexistent file should throw FileNotFoundException.");
    }

    private void saveGameState(GameLogic game) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(TEST_FILE))) {
            out.writeObject(game);
        } catch (IOException e) {
            fail("Failed to save game state: " + e.getMessage());
        }
    }

    private GameLogic loadGameState(String filename) throws IOException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (GameLogic) in.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Class not found while loading game state: " + e.getMessage(), e);
        }
    }

    private void createCorruptedFile() throws IOException {
        try (FileOutputStream out = new FileOutputStream(CORRUPTED_FILE)) {
            out.write(new byte[]{0, 1, 2, 3, 4});
        }
    }
}
