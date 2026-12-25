/*
 * 01.2.4 Test a Palindrome
 * Compare characters from both ends, ignoring case, spaces and punctuation.
 * Time: O(n)
 * Auxiliary space: O(1) beyond the input string
 * Input: one line of text
 *
 * Sample input:
 *   A man, a plan, a canal: Panama
 * Expected output (input prompts not shown):
 *   Palindrome: true
 */
import java.util.Scanner;

public class PalindromeCheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line of text:");
        String s = sc.hasNextLine() ? sc.nextLine() : "";
        int left = 0;
        int right = s.length() - 1;
        boolean palindrome = true;
        while (left < right) {
            // skip spaces and punctuation
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            } else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            } else if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                palindrome = false;
                break;
            } else {
                left++;
                right--;
            }
        }
        System.out.println("Palindrome: " + palindrome);
    }
}
