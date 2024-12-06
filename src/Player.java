
import javax.swing.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Player implements Serializable {
    private String name;
    private List<Tile> tiles;
    private int score;  // Tracks the player's score
    private boolean isAI;

    // Constructor
    public Player(String name) {
        this.name = name;
        this.tiles = new ArrayList<>();
        System.out.println(Objects.equals(name, "bot"));
        if (Objects.equals(name, "bot")) {
            this.isAI = true;
        } else {
            this.isAI = false;
        }
    }

    // Constructor for undo/redo
    public Player(Player original) {
        this.name = original.name;
        this.score = original.score;
        this.isAI = original.isAI;
        this.tiles = new ArrayList<>();
        for (Tile tile : original.tiles) {
            this.tiles.add(new Tile(tile)); // Deep copy of tiles
        }
    }

    //checks whether player is human or not
    public boolean isAI() {
        return isAI;
    }

    // Shows tiles in player's possession
    public String showTiles() {
        StringBuilder display = new StringBuilder();
        for (Tile tile : tiles) {
            display.append(tile.getLetter()).append(" ");
        }
        return display.toString().trim();
    }

    // Converts a word to an array of Tiles if possible
    public Tile[] getTilesForWord(String word) {
        List<Tile> result = new ArrayList<>();
        String copyWord = word.toUpperCase();
        List<Character> remaining = new ArrayList<>(word.chars()
                .mapToObj(c -> (char) c)
                .toList());
        List<Tile> tempHand = new ArrayList<>(tiles);

        for (char letter : copyWord.toCharArray()) {
            boolean found = false;
            for (Tile tile : tempHand) {
                if (tile.getLetter() == letter) {
                    result.add(tile);
                    tempHand.remove(tile);
                    int charIndex = 0;
                    for (char c : remaining){
                        if (c == tile.getLetter()){
                            remaining.remove(charIndex);
                            break;
                        }
                        charIndex += 1;
                    }

                    found = true;
                    break;
                }
            }
            if (!found) {
                for (Tile tile : tempHand) { // Check for blank tile as a fallback
                    if (tile.isBlank()) {
                        // Prompt user for which letter the blank tile represents
                        /*
                        String inputLetter = JOptionPane.showInputDialog(null, "Assign a letter for the blank tile (?):");
                        while (inputLetter == null || inputLetter.length() != 1 || !Character.isLetter(inputLetter.charAt(0))) {
                            inputLetter = JOptionPane.showInputDialog(null, "Invalid input. Please enter a single letter:");
                        }

                         */
                        char assignedLetter = remaining.getFirst();
                        tile.assignWildValue(assignedLetter);
                        result.add(tile);
                        tempHand.remove(tile);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    return null; // Can't spell the word with current tiles
                }
            }
        }

        return result.toArray(new Tile[0]);
    }


    // Removes tiles used in a word
    public void removeTiles(String word) {
        String copyWord = word.toUpperCase();

        for (char letter : copyWord.toCharArray()) {
            for (Tile tile : tiles) {
                if (tile.getLetter() == letter) {
                    tiles.remove(tile);
                    break;
                }
            }
        }
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Adds a tile to player's collection
    public void addTile(Tile tile) {
        tiles.add(tile);
    }

    public void drawHand(TileBag bag){
        while (tiles.size() < 7){
            tiles.add(bag.DrawTile());
        }
    }

    // Updates the player's score by adding points for a word
    public void addPointsForWord(Tile[] wordTiles) {
        int wordScore = 0;
        for (Tile tile : wordTiles) {
            wordScore += tile.getScore();  // Each tile has a score
        }
        this.score += wordScore;  // Update the player's total score
    }

    public void addScore(int turnScore){
        this.score += turnScore;
    }

    // Returns the player's current score
    public int getScore() {
        return score;
    }
    public void resetHand() {
        tiles.clear(); // Clear all current tiles
    }

    public void redrawHand(TileBag bag) {
        while (tiles.size() < 7) {
            tiles.add(bag.DrawTile()); // Ensure the hand is refilled up to 7 tiles
        }
    }
}
