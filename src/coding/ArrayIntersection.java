package coding;

import java.util.*;

public class ArrayIntersection {

    public static int[] intersection(int[] a, int[] b) {
        Set<Integer> setA = new HashSet<>();
        for (int x : a) setA.add(x);
        Set<Integer> result = new HashSet<>();
        for (int x : b) {
            if (setA.contains(x)) result.add(x);
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {2, 3, 4};
        System.out.println("Array 1:      " + Arrays.toString(a));
        System.out.println("Array 2:      " + Arrays.toString(b));
        System.out.println("Intersection: " + Arrays.toString(intersection(a, b)));
    }
}
