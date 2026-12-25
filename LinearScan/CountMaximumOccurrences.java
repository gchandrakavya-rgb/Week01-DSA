/*
 * 01.1.5 Count Occurrences of the Maximum
 * Keep the maximum and its frequency in a single pass.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   6
 *   3 9 2 9 9 1
 * Expected output (input prompts not shown):
 *   Maximum: 9, Count: 3
 */
import java.util.Scanner;

public class CountMaximumOccurrences {

    // Reads the size n, then n integers.
    static int[] readArray(Scanner sc) {
        System.out.println("Enter size n:");
        int n = sc.nextInt();
        if (n < 0) {
            throw new IllegalArgumentException("Size cannot be negative");
        }
        System.out.println("Enter " + n + " integers:");
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = readArray(sc);
        if (a.length == 0) {
            System.out.println("Array is empty");
            return;
        }
        int max = a[0];
        int count = 0;
        for (int x : a) {
            if (x > max) {
                max = x;
                count = 1; // new maximum, restart the count
            } else if (x == max) {
                count++;
            }
        }
        System.out.println("Maximum: " + max + ", Count: " + count);
    }
}
