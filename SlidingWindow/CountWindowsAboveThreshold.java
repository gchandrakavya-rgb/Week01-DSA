/*
 * 01.3.2 Count Windows with Sum Above a Threshold
 * Maintain the window sum and count windows strictly greater than the threshold.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers, then k and threshold
 *
 * Sample input:
 *   5
 *   2 1 5 1 3
 *   2 5
 * Expected output (input prompts not shown):
 *   Windows above threshold: 2
 */
import java.util.Scanner;

public class CountWindowsAboveThreshold {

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
        System.out.println("Enter window size k and threshold:");
        int k = sc.nextInt();
        long threshold = sc.nextLong();
        if (k <= 0 || k > a.length) {
            System.out.println("Invalid window size");
            return;
        }
        long sum = 0;
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            if (i >= k) {
                sum -= a[i - k];
            }
            if (i >= k - 1 && sum > threshold) { // strictly above
                count++;
            }
        }
        System.out.println("Windows above threshold: " + count);
    }
}
