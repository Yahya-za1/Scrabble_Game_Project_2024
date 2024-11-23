import javax.swing.*;
import java.awt.*;

public class ScrabbleFrame extends JFrame {
    private static final int BOARD_SIZE = 15; // Size of the Scrabble board
    private JButton[][] boardButtons; // Buttons for the game board
    private JLabel[] playerScoreLabels; // Labels to display player scores
    private Board board; // Game board object
    private Player[] players; // Array of players
    private int currentPlayerIndex; // Index of the current player
    private JTextField wordInput; // Input for the word
    private JTextField rowInput; // Input for the row
    private JTextField colInput; // Input for the column
    private JComboBox<String> orientationInput; // Dropdown for orientation (Horizontal/Vertical)
    private JButton playButton, passButton; // Buttons for playing a turn and passing

    // Constructor
    public ScrabbleFrame(Board board, Player[] players) {
        super("Scrabble Game"); // Set the title of the frame
        this.board = board;
        this.players = players;
        this.currentPlayerIndex = 0;

        // Frame setup
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 800);
        setLayout(new BorderLayout());

        // Board panel
        JPanel boardPanel = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE));
        boardButtons = new JButton[BOARD_SIZE][BOARD_SIZE];
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                JButton button = new JButton(".");
                button.setFont(new Font("Arial", Font.PLAIN, 12));
                button.setActionCommand(row + " " + col); // Set action command as "row col"
                button.addActionListener(new ScrabbleControl(this)); // Add action listener
                boardButtons[row][col] = button;
                boardPanel.add(button);
            }
        }

        // Player info panel
        JPanel infoPanel = new JPanel(new GridLayout(players.length, 1));
        playerScoreLabels = new JLabel[players.length];
        for (int i = 0; i < players.length; i++) {
            playerScoreLabels[i] = new JLabel(players[i].getName() + ": 0");
            infoPanel.add(playerScoreLabels[i]);
        }

        // Input panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        wordInput = new JTextField(10);
        rowInput = new JTextField(3);
        colInput = new JTextField(3);
        orientationInput = new JComboBox<>(new String[]{"Horizontal", "Vertical"});
        playButton = new JButton("Play");
        passButton = new JButton("Pass");

        // Button actions
        playButton.addActionListener(e -> playTurn());
        passButton.addActionListener(e -> passTurn());

        inputPanel.add(new JLabel("Word: "));
        inputPanel.add(wordInput);
        inputPanel.add(new JLabel("Row: "));
        inputPanel.add(rowInput);
        inputPanel.add(new JLabel("Col: "));
        inputPanel.add(colInput);
        inputPanel.add(new JLabel("Orientation: "));
        inputPanel.add(orientationInput);
        inputPanel.add(playButton);
        inputPanel.add(passButton);

        // Add panels to frame
        add(boardPanel, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Method to display messages to the player
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    // Play method to handle a tile placement at a specific row and column
    public void play(int row, int col) {
        // Ensure the row and col are within bounds
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            showMessage("Invalid board position. Please try again.");
            return;
        }

        // Example logic: Update the board at the given position
        boardButtons[row][col].setText("X"); // Replace "X" with the actual tile letter or marker
        boardButtons[row][col].setEnabled(false); // Disable the button after it is played
        showMessage("Tile placed at (" + row + ", " + col + ").");

        // Notify game logic if needed (to be integrated with the game logic)
    }

    // Update the GUI after each turn
    public void updateBoardAndScores(Tile[][] grid, int[] scores) {
        // Update the board
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Tile tile = grid[row][col];
                boardButtons[row][col].setText(tile == null ? "." : String.valueOf(tile.getLetter()));
            }
        }

        // Update player scores
        for (int i = 0; i < players.length; i++) {
            playerScoreLabels[i].setText(players[i].getName() + ": " + scores[i]);
        }
    }

    // Retrieve the word input from the player
    public String getWordInput() {
        return wordInput.getText().trim();
    }

    // Retrieve the row input from the player
    public int getRowInput() {
        try {
            return Integer.parseInt(rowInput.getText().trim());
        } catch (NumberFormatException e) {
            showMessage("Invalid row input. Please enter an integer.");
            return -1; // Return -1 for invalid input
        }
    }

    // Retrieve the column input from the player
    public int getColInput() {
        try {
            return Integer.parseInt(colInput.getText().trim());
        } catch (NumberFormatException e) {
            showMessage("Invalid column input. Please enter an integer.");
            return -1; // Return -1 for invalid input
        }
    }

    // Retrieve the orientation input from the player
    public boolean isHorizontal() {
        return orientationInput.getSelectedItem().equals("Horizontal");
    }

    // Play turn logic
    private void playTurn() {
        String word = getWordInput();
        int row = getRowInput();
        int col = getColInput();
        boolean horizontal = isHorizontal();

        if (word.isEmpty() || row < 0 || col < 0) {
            showMessage("Invalid input. Ensure all fields are filled correctly.");
            return;
        }

        // Trigger game logic to validate and place the word
        showMessage("Word played: " + word + " at (" + row + ", " + col + ") " + (horizontal ? "Horizontally" : "Vertically"));
    }

    // Pass turn logic
    private void passTurn() {
        showMessage(players[currentPlayerIndex].getName() + " passed their turn.");
        // Logic to handle passing the turn
    }
}
