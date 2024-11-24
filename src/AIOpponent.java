import java.util.*;
import java.util.stream.Stream;

public class AIOpponent {
    public static Dictionary dictionary;

    public AIOpponent(){
        dictionary = new Dictionary("WordDictionary/words.txt");  // Loads words from the dictionary file
    }

    public void AIMove(Player player){
        ArrayList<String> letters = new ArrayList<>(
                Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H", "I", "J",
                        "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V",
                        "W", "X", "Y", "Z"));
        String tiles = player.showTiles();
        System.out.println(tiles);
        Set<String> words = dictionary.words;
        Stream<String> results = words.stream();
        for (String L : letters){
            if(!tiles.contains(L)) {
                L = L.toLowerCase();
                String finalL = L;
                results = results
                        .filter(Str -> !Str.contains(finalL))
                        .sorted(Comparator.comparingInt(String::length).reversed());
            }
        }
        results.forEach(System.out::println);
    }

    public static void main(String[] args) {
        AIOpponent ai = new AIOpponent();
        Player player = new Player("test");
        player.drawHand(new TileBag());
        ai.AIMove(player);


    }
}
