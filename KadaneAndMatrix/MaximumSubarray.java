/*
 * 01.5.1 Maximum Subarray
 * Kadane's algorithm: keep the best sum ending at each position.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   9
 *   -2 1 -3 4 -1 2 1 -5 4
 * Expected output (input prompts not shown):
 *   Maximum subarray sum: 6
 */
import java.util.Scanner;

public class MaximumSubarray {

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
        long current = a[0];
        long best = a[0];
        for (int i = 1; i < a.length; i++) {
            // either extend the previous subarray or start again here
            current = Math.max(a[i], current + a[i]);
            best = Math.max(best, current);
        }
        System.out.println("Maximum subarray sum: " + best);
    }
}
