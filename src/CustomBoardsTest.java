import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class CustomBoardsTest {


    @Test
    void testCustomBoard() {
        Board board = new Board();
        String validXmlPath = "custom_board_valid.xml"; // Ensure this file exists with proper configuration

        try {
            board.loadCustomBoard(validXmlPath);
        } catch (Exception e) {
            fail("Exception during valid XML parsing: " + e.getMessage());
        }

        // Print board for manual inspection
        System.out.println("Custom board layout:");
        board.currentBoard();
    }

    @Test
    void testParseValidCustomXMLBoard() {
        Board board = new Board();
        String validXmlPath = "custom_board_valid.xml"; // Ensure this file exists with proper configuration

        // Parse the custom board
        try {
            board.loadCustomBoard(validXmlPath);
        } catch (Exception e) {
            fail("Exception during valid XML parsing: " + e.getMessage());
        }

        // Validate some key premium squares (adjust according to your custom board)
        assertEquals(PremiumSquares.TRIPLE_WORD, board.getPremiumSquare(0, 0), "Top-left corner should be TRIPLE_WORD.");
        assertEquals(PremiumSquares.DOUBLE_LETTER, board.getPremiumSquare(0, 3), "Row 0, Col 3 should be DOUBLE_LETTER.");
    }

    @Test
    void testValidCustomXMLBoard() {
        Board board = new Board();
        String validXmlPath = "custom_board_valid.xml"; // Ensure this file exists with proper configuration

        // Parse the custom board
        try {
            board.loadCustomBoard(validXmlPath);
        } catch (Exception e) {
            fail("Exception during valid XML parsing: " + e.getMessage());
        }

        // Validate some key premium squares (adjust according to your custom board)
        assertEquals(PremiumSquares.TRIPLE_WORD, board.getPremiumSquare(0, 0), "Top-left corner should be TRIPLE_WORD.");
        assertEquals(PremiumSquares.DOUBLE_LETTER, board.getPremiumSquare(0, 3), "Row 0, Col 3 should be DOUBLE_LETTER.");
    }

    @Test
    void testParseMissingFile() {
        Board board = new Board();
        String missingFilePath = "nonexistent_board.xml";

        Exception exception = assertThrows(Exception.class, () -> {
            board.loadCustomBoard(missingFilePath);
        });

        assertTrue(exception.getMessage().contains("Error loading custom board"), "Expected an exception for missing file.");
    }

    @Test
    void testDisplayCustomBoard() {
        Board board = new Board();
        String validXmlPath = "custom_board_valid.xml"; // Ensure this file exists with proper configuration

        try {
            board.loadCustomBoard(validXmlPath);
        } catch (Exception e) {
            fail("Exception during valid XML parsing: " + e.getMessage());
        }

        // Print board for manual inspection
        System.out.println("Custom board layout:");
        board.currentBoard();
    }


}
