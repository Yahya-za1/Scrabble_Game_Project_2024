import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {
    private Player player;

    @BeforeEach
    public void setup() {
        player = new Player("Alice");
    }

    @Test
    public void testAddPointsForSimpleWord() {
        Tile[] wordTiles = { new Tile('C'), new Tile('A'), new Tile('T') };  // Expected score: 3 + 1 + 1 = 5
        player.addPointsForWord(wordTiles);

        assertEquals(5, player.getScore(), "Score should match the sum of individual tile scores for 'CAT'");
    }

    @Test
    public void testAddPointsForHighValueLetters() {
        Tile[] wordTiles = { new Tile('Q'), new Tile('U'), new Tile('I'), new Tile('Z') };  // Expected score: 10 + 1 + 1 + 10 = 22
        player.addPointsForWord(wordTiles);

        assertEquals(22, player.getScore(), "Score should match the sum of individual tile scores for 'QUIZ'");
    }

    @Test
    public void testScoreMultipleWords() {
        Tile[] word1 = { new Tile('D'), new Tile('O'), new Tile('G') };  // Expected score = 2 + 1 + 2 = 5
        Tile[] word2 = { new Tile('C'), new Tile('A'), new Tile('T') };  // Expected score = 3 + 1 + 1 = 5

        player.addPointsForWord(word1);
        player.addPointsForWord(word2);

        assertEquals(10, player.getScore(), "Score should be cumulative across multiple words");
    }
}

