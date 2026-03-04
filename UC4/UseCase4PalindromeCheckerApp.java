/**
 * ==========================================================
 * MAIN CLASS - UseCase4PalindromeCheckerApp
 * ==========================================================
 *
 * Use Case 4: Character Array Based Palindrome Check
 */

public class UseCase4PalindromeCheckerApp {

    public static void main(String[] args) {

        // Declare and initialize the input string.
        String input = "radar";

        // Convert the string into a character array.
        char[] chars = input.toCharArray();

        // Initialize pointer at the beginning.
        int start = 0;

        // Initialize pointer at the end.
        int end = chars.length - 1;

        // Assume palindrome initially.
        boolean isPalindrome = true;

        // Continue comparison until pointers cross.
        while (start < end) {

            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }

            start++;
            end--;
        }

        // Print result
        System.out.println("Palindrome Checker Application");
        System.out.println("Input word: " + input);

        if (isPalindrome) {
            System.out.println(input + " is a Palindrome.");
        } else {
            System.out.println(input + " is NOT a Palindrome.");
        }
    }
}