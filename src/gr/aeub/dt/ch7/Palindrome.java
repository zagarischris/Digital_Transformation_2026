package gr.aeub.dt.ch7;

/**
 * This class is a placeholder for the Palindrome functionality.
 * Palindromes are strings that read the sae forwards and backwards.
 * For instance ,"madam" and "racecar" and "abcba"  are palindromes
 */

public class Palindrome {
    public static boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        String[] tests = {"madam", "racecar", "abcba", "hello", "a", ""};
        for (String t : tests) {
            System.out.println("\"" + t + "\" -> " + isPalindrome(t));
        }
    }
}
