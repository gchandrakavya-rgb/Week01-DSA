/*
 * 01.3.1 Minimum Fixed-Window Sum
 * Slide a window of size k, updating its sum in constant time.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers, then k
 *
 * Sample input:
 *   5
 *   4 2 1 7 8
 *   3
 * Expected output (input prompts not shown):
 *   Minimum window sum: 7
 */
import java.util.Scanner;

public class MinimumWindowSum {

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
        System.out.println("Enter window size k:");
        int k = sc.nextInt();
        if (k <= 0 || k > a.length) {
            System.out.println("Invalid window size");
            return;
        }
        long sum = 0;
        for (int i = 0; i < k; i++) {
            sum += a[i];
        }
        long best = sum;
        for (int i = k; i < a.length; i++) {
            sum += (long) a[i] - a[i - k]; // add new element, drop old one
            best = Math.min(best, sum);
        }
        System.out.println("Minimum window sum: " + best);
    }
}
