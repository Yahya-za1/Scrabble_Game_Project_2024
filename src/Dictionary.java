/**
 * Class Author: Yahya Al Khateeb
 */

import java.util.*;
import java.io.*;

/**
 * Word class manages a set of valid words for the game.
 * It reads a list of words from file ("Words.txt")
 * and provides functionality to check if a given word is valid.
 */
public class Dictionary {


    // Attributes
    Set<String> words; // A set containing all valid words.


    /**
     * Initializes the words as a HashSet and populates it with words
     * by calling the createWord() method.
     */
    public Dictionary(String s) {
        words = new HashSet<>();
        createWords("WordDictionary/words.txt");
    }


    // Methods


    /**
     * Reads words from a "Words.txt" and adds them to the wordBank set.
     */
    public void createWords(String s) {
        try (BufferedReader reader = new BufferedReader(new FileReader("WordDictionary/words.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line.toLowerCase().trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Checks if a given word exists in wordBank.
     *
     * @param word The word to check.
     * @return true if the word exists in the wordBank, false otherwise.
     */
    public boolean isWord(String word) {
        return words.contains(word);
    }
}