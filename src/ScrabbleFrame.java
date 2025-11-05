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
    private JTextField wordField;
    private JButton directButton, passButton;
    private Player[] players;
    private int currentPlayerIndex;
    private Boolean rotation;
    private TileBag bag;
    private int passCount;

    public ScrabbleFrame() {
        super("Scrabble Game");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 800);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        // Initialize Board
        board = new Board(); // Assuming you have your existing Board class

        bag = new TileBag();

        passCount = 0;

        // Initialize Players (example with 2 players)
        players = new Player[] {
                new Player("Player 1"),
                new Player("Player 2")
        };
        currentPlayerIndex = 0;
        rotation = true;

        // Create Main Panel for the Board
        JPanel boardPanel = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE));
        boardButtons = new JButton[BOARD_SIZE][BOARD_SIZE];
        ScrabbleControl control = new ScrabbleControl(this);

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                JButton button = new JButton(".");
                button.setFont(new Font("Arial", Font.BOLD, 12));
                button.setBackground(Color.white);
                button.setOpaque(true);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                button.setActionCommand(row + " " + col);
                button.addActionListener(control);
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

        // Create and add "End Turn" button
        wordField = new JTextField(7);
        rackPanel.add(wordField);
        directButton = new JButton(">");
        directButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rotate();
            }
        });
        rackPanel.add(directButton);

        passButton = new JButton("pass");
        passButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pass();
            }
        });
        rackPanel.add(passButton);

        this.add(boardPanel, BorderLayout.CENTER);
        this.add(rackPanel, BorderLayout.SOUTH);
        createSampleTiles();
        this.setVisible(true);
    }

    // Sample method to add a word to the board and update the GUI
    private void createSampleTiles() {
        // Give the current player a set of tiles for testing
        Player currentPlayer = players[currentPlayerIndex];
        currentPlayer.drawHand(bag);

        // Update rack display
        updateRackDisplay();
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

    // Updates the rack display for the current player
    private void updateRackDisplay() {
        Player currentPlayer = players[currentPlayerIndex];
        rackLabel.setText(currentPlayer.getName() + "'s rack: " + currentPlayer.showTiles());
        scoreLabel.setText("Score: " + currentPlayer.getScore());
    }

    private void pass() {
        passCount += 1;
        if (passCount == 4) {
            if (players[0].getScore() > players[1].getScore()) {
                JOptionPane.showMessageDialog(this, players[0].getName() + " wins");
            } else {
                JOptionPane.showMessageDialog(this, players[1].getName() + " wins");
            }
        } else {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
            players[currentPlayerIndex].drawHand(bag);

            // Update GUI for the next player
            updateRackDisplay();
            JOptionPane.showMessageDialog(this, players[currentPlayerIndex].getName() + "'s turn!");
        }
    }

    // Handles ending the turn
    private void handleEndTurn(int x, int y) {
        Player currentPlayer = players[currentPlayerIndex];

        Tile[] word = currentPlayer.getTilesForWord(wordField.getText()); // Replace with the actual word placed
        int row = x, col = y;
        boolean horizontal = rotation; // Example; replace with actual orientation from the player's input

        if (word == null) {
            JOptionPane.showMessageDialog(this, "Invalid word or not enough tiles!");
            return;
        }

        // Place word and validate
        int score = board.enterWord(word, row, col, horizontal);
        if (score != -1) {
            // Add points to the player (assumes word is valid; modify if additional validation is needed)
            currentPlayer.addScore(score);
            updateBoardGUI();
            currentPlayer.removeTiles(wordField.getText()); // Replace with actual word
        } else {
            JOptionPane.showMessageDialog(this, "Invalid word placement!");
            return;
        }

        // Switch to the next player
        currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
        players[currentPlayerIndex].drawHand(bag);
        passCount = 0;

        // Update GUI for the next player
        updateRackDisplay();
        JOptionPane.showMessageDialog(this, players[currentPlayerIndex].getName() + "'s turn!");
    }

    public void play(int x, int y){
        handleEndTurn(x,y);
    }

    private void rotate(){
        if(rotation){
            directButton.setText("V");
            rotation = false;
        } else {
            directButton.setText(">");
            rotation = true;
        }
    }

    // Main method for launching the GUI
    public static void main(String[] args) {
        new ScrabbleFrame();
    }
}