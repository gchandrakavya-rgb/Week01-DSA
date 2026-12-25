/*
 * 01.3.4 Longest Substring Without Repeats
 * Remember each character's last index and move the window start past repeats.
 * Time: O(n) average
 * Auxiliary space: O(min(n, c)), c = number of distinct characters
 * Input: one line of text (spaces count as characters)
 *
 * Sample input:
 *   abcabcbb
 * Expected output (input prompts not shown):
 *   Length: 3
 *   Substring: abc
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestUniqueSubstring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line of text:");
        String s = sc.hasNextLine() ? sc.nextLine() : "";
        Map<Character, Integer> lastSeen = new HashMap<>();
        int start = 0;
        int best = 0;
        int bestStart = 0;
        for (int end = 0; end < s.length(); end++) {
            char c = s.charAt(end);
            // jump past the previous copy, but never move start backwards
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= start) {
                start = lastSeen.get(c) + 1;
            }
            lastSeen.put(c, end);
            if (end - start + 1 > best) {
                best = end - start + 1;
                bestStart = start;
            }
        }
        System.out.println("Length: " + best);
        System.out.println("Substring: " + s.substring(bestStart, bestStart + best));
    }
}
