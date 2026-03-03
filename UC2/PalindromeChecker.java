/**
 * ==========================================================
 * MAIN CLASS - UseCase2PalindromeCheckerApp
 * ==========================================================
 *
 * Use Case 2: Print a Hardcoded Palindrome Result
 *
 * Description:
 * This program checks whether a hardcoded string
 * is a palindrome and prints the result.
 *
 * @author Developer
 * @version 1.0
 */

public class PalindromeChecker{

    public static void main(String[] args) {

        // Hardcoded string
        String word = "madam";

        System.out.println("Palindrome Checker Application");
        System.out.println("Checking word: " + word);

        // Palindrome check
        if (word.equals("madam")) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }

    }
}