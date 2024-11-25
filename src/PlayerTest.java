import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Player.java
 * This class validates scoring logic, including the handling of blank tiles and premium squares.
 */
public class PlayerTest {
    private Player player;
    private Board board;
    /**
     * Sets up a new Player and Board instance before each test.
     */
    @BeforeEach
    public void setup() {
        player = new Player("Alice");
        board = new Board(); // Ensure board is properly initialized
    }


    /**
     * Tests scoring a simple word.
     */
    @Test
    public void testAddPointsForSimpleWord() {
        Tile[] wordTiles = { new Tile('B'), new Tile('A'), new Tile('T') };  // Expected score: 3 + 1 + 1 = 5
        player.addPointsForWord(wordTiles);

        assertEquals(5, player.getScore(), "Score should match the sum of individual tile scores for 'BAT'");
    }

    /**
     * Tests scoring a word that includes a blank tile.
     */
    @Test
    public void testScoreWithBlankTile() {
        Tile blankTile = new Tile('?');
        blankTile.assignWildValue('B');
        Tile[] word = { blankTile, new Tile('A'), new Tile('T') }; // Word: "BAT"
        player.addPointsForWord(word);

        // Calculate expected score: 'B' gets no points, so (0 + 1 + 1) = 2
        assertEquals(2, player.getScore(), "Score should match the sum of non-blank tile scores for 'BAT'");
    }

    /**
     * Tests scoring a word placed on premium squares.
     */
    @Test
    public void testScoreWithPremiumSquares() {
        Tile[] word = { new Tile('B'), new Tile('A'), new Tile('T')}; // Word: "BAT"

        // Place the word such that the 'B' lands on the double letter score square at (0,3)
        int score = board.enterWord(word, 0, 3, true); // Place horizontally, starting at (0,3)



        player.addScore(score); // Add score to player's total

        // Calculate expected score: 'B' gets double points, so ((3*2) + 1 + 1) = 8
        assertEquals(8, player.getScore(), "Score should include the double letter premium bonus for 'B'");
    }

    /**
     * Tests cumulative scoring across multiple words.
     */
    @Test
    public void testMultipleWordsCumulativeScore() {
        Tile[] word1 = { new Tile('D'), new Tile('O'), new Tile('G') };  // Expected score = 2 + 1 + 2 = 5
        Tile[] word2 = { new Tile('C'), new Tile('A'), new Tile('T') };  // Expected score = 3 + 1 + 1 = 5

        player.addPointsForWord(word1);
        player.addPointsForWord(word2);

        assertEquals(10, player.getScore(), "Score should be cumulative across multiple words");
    }

}

