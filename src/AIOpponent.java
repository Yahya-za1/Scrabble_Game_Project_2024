import java.util.*;
import java.util.stream.Stream;

public class AIOpponent {
    public static Dictionary dictionary;

    public AIOpponent(){
        dictionary = new Dictionary("WordDictionary/words.txt");  // Loads words from the dictionary file
    }

    public int AIMove(Player player, Board board){
        ArrayList<String> letters = new ArrayList<>(
                Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H", "I", "J",
                        "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V",
                        "W", "X", "Y", "Z"));
        String tiles = player.showTiles();

        Tile[][] grid = board.getGrid();
        boolean isEmpty = true;
        for(Tile[] i : grid){
            for(Tile j : i){
                if(j != null){
                    isEmpty = false;
                    break;
                }
            }
        }

        System.out.println(tiles);
        System.out.println(isEmpty);

        Set<String> words = dictionary.words;
        if(isEmpty) {
            Stream<String> filterWords = words.stream();
            for (String L : letters) {
                if (!tiles.contains(L)) {
                    L = L.toLowerCase();
                    String finalL = L;
                    filterWords = filterWords
                            .filter(Str -> !Str.contains(finalL))
                            .sorted(Comparator.comparingInt(String::length).reversed());
                }
            }
            List<String> results = filterWords.toList();
            for(String w : results){
                System.out.println(w);
                Tile[] attempt = player.getTilesForWord(w);
                if (attempt != null) {
                    int score = board.enterWord(attempt,7,7,true);
                    if (score != -1){
                        System.out.println("worked");
                        System.out.println("Score: " + score);
                        return score;
                    }
                }
            }
        } else {
            for (String s : letters) {
                String lowerS = s.toLowerCase();
                System.out.println("letter: " + s);
                String tempTiles = tiles + " " + s;
                Stream<String> filterWords = words.stream();
                for (String L : letters) {
                    if (!tempTiles.contains(L)) {
                        L = L.toLowerCase();
                        String finalL = L;
                        filterWords = filterWords
                                .filter(Str -> !Str.contains(finalL))
                                .sorted(Comparator.comparingInt(String::length).reversed());
                    }
                }
                filterWords = filterWords.filter(str -> (str.startsWith(s.toLowerCase())));
                List<String> results = filterWords.toList();
                for (String w : results) {
                    Tile[] attempt = player.getTilesForWord(w);
                    if (attempt != null) {
                        int col = 0;
                        for(Tile[] i : grid){
                            int row = 0;
                            for(Tile j: i){
                                if(j != null) {
                                    if ((j.getLetter() == s.charAt(0)) && (w.startsWith(lowerS))) {
                                        Tile[] endOfWord = new Tile[attempt.length-1];
                                        System.arraycopy(attempt,1, endOfWord, 0, attempt.length-1);
                                        int score = board.enterWord(endOfWord, row, (col + 1), true);
                                        if (score != -1) {
                                            player.removeTiles(tilesToWord(endOfWord));
                                            return score;
                                        }
                                        score = board.enterWord(endOfWord, (row + 1), col, false);
                                        if (score != -1) {
                                            player.removeTiles(tilesToWord(endOfWord));
                                            return score;
                                        }
                                    } else if (j.getLetter() == s.charAt(0) && w.endsWith(lowerS)) {
                                        Tile[] startOfWord = new Tile[attempt.length-1];
                                        System.arraycopy(attempt,0, startOfWord, 0, attempt.length-1);
                                        int score = board.enterWord(attempt, row, (col - attempt.length), true);
                                        if (score != -1) {
                                            player.removeTiles(tilesToWord(startOfWord));
                                            return score;
                                        }
                                        score = board.enterWord(attempt, (row - attempt.length), col, false);
                                        if (score != -1) {
                                            player.removeTiles(tilesToWord(startOfWord));
                                            return score;
                                        }
                                    }
                                }
                                row += 1;
                            }
                            col += 1;
                        }
                    }
                }
            }
        }
        return -1;
    }

    public String tilesToWord(Tile[] tiles){
        StringBuilder word = new StringBuilder();
        for (Tile t : tiles){
            word.append(t.getLetter());
        }
        return word.toString();
    }

    public static void main(String[] args) {
        AIOpponent ai = new AIOpponent();
        Player player = new Player("test");
        player.drawHand(new TileBag());
        Board board = new Board();
        ai.AIMove(player, board);
        player.drawHand(new TileBag());
        ai.AIMove(player, board);


    }
}
