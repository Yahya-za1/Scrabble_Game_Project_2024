
import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<Tile> tiles;

    // Constructor
    public Player(String name) {
        this.name = name;
        this.tiles = new ArrayList<>();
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

        for (char letter : copyWord.toCharArray()) {
            boolean found = false;
            for (Tile tile : tiles) {
                if (tile.getLetter() == letter) {
                    result.add(tile);
                    found = true;
                    break;
                }
            }
            if (!found) {
                return null; // Can't spell the word with current tiles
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
}
