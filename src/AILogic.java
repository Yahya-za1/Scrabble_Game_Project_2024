import java.util.*;
import java.util.stream.Stream;

public class AILogic {
    private static Dictionary dictionary;

    public AILogic(){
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

        Set<String> words = dictionary.words;
        if(isEmpty) {
            //places first word in middle if board is empty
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
                Tile[] attempt = player.getTilesForWord(w);
                if (attempt != null) {
                    int score = board.enterWord(attempt,7,7,true);
                    if (score != -1){
                        System.out.println("AI entered: " + tilesToWord(attempt) + ",Row: 7,Col: 7,hor: True");
                        player.removeTiles(tilesToWord(attempt));
                        return score;
                    }
                }
            }
        } else {
            //tries to build on other words
            for (String s : letters) {
                System.out.println(s);
                String lowerS = s.toLowerCase();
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
                filterWords = filterWords.filter(str -> (str.startsWith(lowerS) || str.endsWith(lowerS)));
                List<String> results = filterWords.toList();
                for (String w : results) {
                    Tile[] attempt = player.getTilesForWord(w);
                    if (attempt != null && (attempt.length >= 2)) {
                        int row = 0;
                        for(Tile[] i : grid){
                            int col = 0;
                            for(Tile j: i){
                                if(j != null) {
                                    if ((j.getLetter() == s.charAt(0)) && (w.startsWith(lowerS))) {
                                        System.out.println("bot is trying: " + w);
                                        Tile[] endOfWord = new Tile[attempt.length-1];
                                        System.arraycopy(attempt,1, endOfWord, 0, attempt.length-1);
                                        int score = -1;
                                        if((col+1) < 15) {
                                            score = board.enterWord(endOfWord, row, (col + 1), true);
                                        }
                                        if (score != -1) {
                                            System.out.println("AI entered: " + tilesToWord(endOfWord) + ",Row: " + row + ",Col: " + (col + 1) + ",hor: True");
                                            player.removeTiles(tilesToWord(endOfWord));
                                            return score;
                                        }
                                        if((row+1) <15) {
                                            score = board.enterWord(endOfWord, (row + 1), col, false);
                                        }
                                        if (score != -1) {
                                            System.out.println("AI entered: " + tilesToWord(endOfWord) + ",Row: " + (row + 1) + ",Col: " + col + ",hor: False");
                                            player.removeTiles(tilesToWord(endOfWord));
                                            return score;
                                        }
                                    } else if (j.getLetter() == s.charAt(0) && w.endsWith(lowerS)) {
                                        System.out.println("bot is trying: " + w);
                                        Tile[] startOfWord = new Tile[attempt.length-1];
                                        System.arraycopy(attempt,0, startOfWord, 0, attempt.length-1);
                                        int score = -1;
                                        if ((col - attempt.length) > 0) {
                                            score = board.enterWord(startOfWord, row, (col - attempt.length + 1), true);
                                        }
                                        if (score != -1) {
                                            System.out.println("AI entered: " + tilesToWord(startOfWord) + ",Row: " + row + ",Col: " + (col - attempt.length + 1) + ",hor: True");
                                            player.removeTiles(tilesToWord(startOfWord));
                                            return score;
                                        }
                                        if ((row - attempt.length) > 0) {
                                            score = board.enterWord(startOfWord, (row - attempt.length + 1), col, false);
                                        }
                                        if (score != -1) {
                                            System.out.println("AI entered: " + tilesToWord(startOfWord) + ",Row: " + (row - attempt.length + 1) + ",Col: " + col + ",hor: False");
                                            player.removeTiles(tilesToWord(startOfWord));
                                            return score;
                                        }
                                    }
                                }
                                col += 1;
                            }
                            row += 1;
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
}
