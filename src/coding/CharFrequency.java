package coding;

import java.util.*;

public class CharFrequency {

    public static Map<Character, Integer> charFrequency(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        return freq;
    }

    public static void main(String[] args) {
        String input = "aabbcc";
        System.out.println("Input: \"" + input + "\"");
        System.out.println("Character Frequency: " + charFrequency(input));
    }
}
