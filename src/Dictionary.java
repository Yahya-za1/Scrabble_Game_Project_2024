/**
 * Class Author: Yahya Al Khateeb
 */

import java.util.*;
import java.io.*;

public class Dictionary implements Serializable {
    // Attributes
    Set<String> words; // A set containing all valid words.

    // Constructor
    public Dictionary(String filePath) {
        words = new HashSet<>();
        createWords(filePath);
    }

    // Reads words from a file and adds them to the words set.
    public void createWords(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line.toLowerCase().trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Check if a word is valid
    public boolean isWord(String word) {
        return words.contains(word.toLowerCase());
    }
}
