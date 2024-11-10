import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ScrabbleFrame extends JFrame {
    private static final int BOARD_SIZE = 15; // Size of the Scrabble board
    private JButton[][] boardButtons;
    private JLabel scoreLabel;
    private JLabel rackLabel;
    private Board board;

    public ScrabbleFrame() {
        super("Scrabble Game");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 800);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        // Initialize Board
        board = new Board(); // Assuming you have your existing Board class

        // Create Main Panel for the Board
        JPanel boardPanel = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE));
        boardButtons = new JButton[BOARD_SIZE][BOARD_SIZE];

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                JButton button = new JButton(".");
                button.setFont(new Font("Arial", Font.BOLD, 12));
                button.setBackground(Color.white);
                button.setOpaque(true);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                boardButtons[row][col] = button;
                boardPanel.add(button);
            }
        }

        // Rack Panel
        JPanel rackPanel = new JPanel(new FlowLayout());
        rackLabel = new JLabel("Player 1's rack: ");
        scoreLabel = new JLabel("Score: 0");
        rackPanel.add(scoreLabel);
        rackPanel.add(rackLabel);

        // Add Panels to Frame
        this.add(boardPanel, BorderLayout.CENTER);
        this.add(rackPanel, BorderLayout.SOUTH);

        // Create Sample Tiles for Testing
        createSampleTiles();

        // Show the Frame
        this.setVisible(true);
    }

    // Sample method to add a word to the board and update the GUI
    private void createSampleTiles() {
        // Sample word and position
        Tile[] exampleWord = {
                new Tile('H'), new Tile('E'), new Tile('L'), new Tile('L'), new Tile('O')
        };
        int row = 7, col = 7;
        boolean horizontal = true;

        // Place the word on the board
        if (board.enterWord(exampleWord, row, col, horizontal) != -1) {
            updateBoardGUI();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to place word on the board!");
        }
    }

    // Updates the GUI display based on the board state
    private void updateBoardGUI() {
        Tile[][] grid = board.getGrid(); // Make sure you have a getter for grid in Board
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Tile tile = grid[row][col];
                if (tile != null) {
                    boardButtons[row][col].setText(String.valueOf(tile.getLetter()));
                    boardButtons[row][col].setBackground(Color.LIGHT_GRAY);
                } else {
                    boardButtons[row][col].setText(".");
                    boardButtons[row][col].setBackground(Color.white);
                }
            }
        }
    }

    // Main method for launching the GUI
    public static void main(String[] args) {
        new ScrabbleFrame();
    }
}
