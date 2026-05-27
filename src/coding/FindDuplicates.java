package coding;

import java.util.*;

public class FindDuplicates {

    public static List<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        List<Integer> duplicates = new ArrayList<>();
        for (int num : arr) {
            if (!seen.add(num)) duplicates.add(num);
        }
        return duplicates;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 3};
        System.out.println("Array: {1, 2, 3, 2, 4, 3}");
        System.out.println("Duplicates: " + findDuplicates(arr));
    }
}
