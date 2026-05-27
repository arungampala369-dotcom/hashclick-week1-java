package coding;

public class FindMax {

    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 7, 2, 9};
        System.out.println("Array: {3, 1, 7, 2, 9}");
        System.out.println("Maximum element: " + findMax(arr));
    }
}
