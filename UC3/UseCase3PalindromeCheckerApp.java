/**
 * ==========================================================
 * MAIN CLASS - UseCase3PalindromeCheckerApp
 * ==========================================================
 *
 * Use Case 3: Palindrome Check Using String Reverse
 */

public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "madam";
        String reversed = "";

        // Reverse the string
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        System.out.println("Palindrome Checker Application");
        System.out.println("Original word: " + word);
        System.out.println("Reversed word: " + reversed);

        // Compare original and reversed string
        if (word.equals(reversed)) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }

    }
}