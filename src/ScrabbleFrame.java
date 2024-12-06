import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;



public class ScrabbleFrame extends JFrame {
    private static final int BOARD_SIZE = 15; // Size of the Scrabble board
    private JButton[][] boardButtons;
    private JLabel scoreLabel;
    private JLabel rackLabel;
    private Board board;
    private JTextField wordField;
    private JButton directButton, passButton, undoButton, redoButton;
    private Player[] players;
    private int currentPlayerIndex;
    private Boolean rotation;
    private TileBag bag;
    private int passCount;
    private AILogic ai;
    private GameLogic gameLogic; // Reference to GameLogic for undo/redo

    private JMenuBar mb;
    private JMenu saveMenu;
    private JMenuItem saveButton, loadButton;


    public ScrabbleFrame() {
        super("Scrabble Game");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 800);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        // Initialize Board
        board = new Board();

        bag = new TileBag();

        ai = new AILogic();

        passCount = 0;

        // Initialize Players (example with 2 players)
        players = new Player[] {
                new Player("Player 1"),
                new Player("bot")
        };
        currentPlayerIndex = 0;
        rotation = true;
        gameLogic = new GameLogic(new String[] {"Player 1", "bot"}); // GameLogic setup

        mb = new JMenuBar();
        setJMenuBar(mb);
        saveMenu = new JMenu("save/load");
        mb.add(saveMenu);

        //add save button
        saveButton = new JMenuItem("save");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                save();
            }
        });
        saveMenu.add(saveButton);

        //add load button
        loadButton = new JMenuItem("load");
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                load();
            }
        });
        saveMenu.add(loadButton);

        // Create Main Panel for the Board
        JPanel boardPanel = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE));
        boardButtons = new JButton[BOARD_SIZE][BOARD_SIZE];
        ScrabbleControl control = new ScrabbleControl(this);

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                JButton button = new JButton(".");
                button.setFont(new Font("Arial", Font.BOLD, 12));
                // Set the button color based on the premium value
                int premiumValue = board.getPremiumSquare(row, col);
                setButtonColor(button, premiumValue);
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

        // Add "Load Board" button
        JButton loadBoardButton = new JButton("Load Board");
        loadBoardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadCustomBoard();
            }
        });
        rackPanel.add(loadBoardButton);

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

        // Add Undo Button
        undoButton = new JButton("Undo");
        undoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                undoMove();
            }
        });
        rackPanel.add(undoButton);

        // Add Redo Button
        redoButton = new JButton("Redo");
        redoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                redoMove();
            }
        });
        rackPanel.add(redoButton);



        this.add(boardPanel, BorderLayout.CENTER);
        this.add(rackPanel, BorderLayout.SOUTH);
        createSampleTiles();
        this.setVisible(true);
    }

    // Undo the last move
    private void undoMove() {
        if (gameLogic.undo()) {
            board.setBoard(gameLogic.getBoard().getGrid()); // Update the board with the restored state
            players = gameLogic.getPlayers(); // Update players, including their tiles
            currentPlayerIndex = gameLogic.getCurrentPlayer();
            updateBoardGUI();
            updateRackDisplay();
            JOptionPane.showMessageDialog(this, "Undo successful!");
        } else {
            JOptionPane.showMessageDialog(this, "No moves to undo!");
        }
    }

    // Redo the last undone move
    private void redoMove() {
        if (gameLogic.redo()) {
            board.setBoard(gameLogic.getBoard().getGrid()); // Update the board with the restored state
            players = gameLogic.getPlayers(); // Update players, including their tiles
            currentPlayerIndex = gameLogic.getCurrentPlayer();
            updateBoardGUI();
            updateRackDisplay();
            JOptionPane.showMessageDialog(this, "Redo successful!");
        } else {
            JOptionPane.showMessageDialog(this, "No moves to redo!");
        }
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
                JButton button = boardButtons[row][col];

                if (tile != null) {
                    button.setText(String.valueOf(tile.getLetter()));
                    button.setBackground(Color.LIGHT_GRAY); // Indicating the tile has been placed
                } else {
                    // Reset button text to empty and set the appropriate background color based on premium square
                    button.setText(".");
                    int premiumValue = board.getPremiumSquare(row, col);
                    setButtonColor(button, premiumValue);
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
        // Save the state before passing
        gameLogic.saveState();

        passCount += 1;
        if (passCount == 4) {
            if (players[0].getScore() > players[1].getScore()) {
                JOptionPane.showMessageDialog(this, players[0].getName() + " wins");
            } else {
                JOptionPane.showMessageDialog(this, players[1].getName() + " wins");
            }
        } else {
            nextTurn();

            // Update GUI for the next player
            updateRackDisplay();
            JOptionPane.showMessageDialog(this, players[currentPlayerIndex].getName() + "'s turn!");
        }
    }

    // Handles ending the turn
    private void handleEndTurn(int x, int y) {
        Player currentPlayer = players[currentPlayerIndex];

        // Save the state before modifying it
        gameLogic.saveState();

        Tile[] word = currentPlayer.getTilesForWord(wordField.getText());
        int row = x, col = y;
        boolean horizontal = rotation;

        if (word == null) {
            JOptionPane.showMessageDialog(this, "Invalid word or not enough tiles!");
            return;
        }

        // Place word and validate
        int score = board.enterWord(word, row, col, horizontal);
        if (score != -1) {
            currentPlayer.addScore(score);
            updateBoardGUI(); // Reflect changes on the board
            currentPlayer.removeTiles(wordField.getText());
        } else {
            JOptionPane.showMessageDialog(this, "Invalid word placement!");
            return;
        }

        // Switch to the next player
        nextTurn();
        passCount = 0;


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
    // Sets the color of the board button based on the premium square type
    private void setButtonColor(JButton button, int premiumValue) {
        if (premiumValue == PremiumSquares.DOUBLE_LETTER) {
            button.setBackground(Color.CYAN); // Double letter score square
        } else if (premiumValue == PremiumSquares.TRIPLE_LETTER) {
            button.setBackground(Color.BLUE); // Triple letter score square
        } else if (premiumValue == PremiumSquares.DOUBLE_WORD) {
            button.setBackground(Color.PINK); // Double word score square
        } else if (premiumValue == PremiumSquares.TRIPLE_WORD) {
            button.setBackground(Color.RED); // Triple word score square
        } else {
            button.setBackground(Color.WHITE); // Normal square
        }
    }

    private void nextTurn(){
        currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
        players[currentPlayerIndex].drawHand(bag);
        updateBoardGUI();
        updateRackDisplay();
        if (players[currentPlayerIndex].isAI()){
            int score = ai.AIMove(players[currentPlayerIndex], board);
            if (score == -1) {
                pass();
            } else {
                passCount = 0;
                players[currentPlayerIndex].addScore(score);
                nextTurn();
            }
        }
    }
    private void loadCustomBoard() {
        // Open a file chooser for selecting the custom board file
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("XML Files", "xml");
        fileChooser.setFileFilter(filter);

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try {
                // Load custom board layout
                board.loadCustomBoard(selectedFile.getAbsolutePath());
                // Update the board GUI with the new layout
                updateBoardGUI();
                JOptionPane.showMessageDialog(this, "Custom board loaded successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error loading custom board: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    public void save(){
        try {
            saveData data = new saveData(bag, players, currentPlayerIndex, board);
            String filePath = JOptionPane.showInputDialog("Enter the file address to save to:");
            data.save(filePath);
        } catch (Exception e){
            JOptionPane.showMessageDialog(this, "save failed: " + e.toString(),
                    "error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void load () {
        saveData data = null;
        try {
            String filePath = JOptionPane.showInputDialog("Enter the file address to load from:");
            data = saveData.load(filePath);
            this.bag = data.getBag();
            this.players = data.getPlayers();
            this.currentPlayerIndex = data.getCurrentPlayerIndex();
            this.board = data.getBoard();
            updateBoardGUI();
            updateRackDisplay();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "load failed: " + e.toString(),
                    "error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Main method for launching the GUI
    public static void main(String[] args) {
        new ScrabbleFrame();
    }
}
