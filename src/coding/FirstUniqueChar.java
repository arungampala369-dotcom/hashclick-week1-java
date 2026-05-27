package coding;

import java.util.*;

public class FirstUniqueChar {

    public static char firstUniqueChar(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) return entry.getKey();
        }
        return '_';
    }

    public static void main(String[] args) {
        System.out.println("Input: \"aabbcd\"");
        System.out.println("First unique character: " + firstUniqueChar("aabbcd"));

        System.out.println("\nInput: \"aabb\"");
        System.out.println("First unique character: " + firstUniqueChar("aabb") + " (none found)");
    }
}
