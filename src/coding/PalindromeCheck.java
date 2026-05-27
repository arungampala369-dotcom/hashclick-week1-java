package coding;

public class PalindromeCheck {

    public static boolean isPalindrome(String s) {
        String cleaned = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }

    public static void main(String[] args) {
        System.out.println("isPalindrome(\"racecar\"): " + isPalindrome("racecar"));
        System.out.println("isPalindrome(\"hello\"):   " + isPalindrome("hello"));
        System.out.println("isPalindrome(\"A man a plan a canal Panama\"): " + isPalindrome("A man a plan a canal Panama"));
    }
}
