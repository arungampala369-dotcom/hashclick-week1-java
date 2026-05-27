package coding;

public class ReverseString {

    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        String input = "hello";
        System.out.println("Input:   " + input);
        System.out.println("Reversed: " + reverse(input));
    }
}
