/*
 * 01.3.3 Compute Moving Averages
 * Keep a running window sum and divide it by k.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers, then k
 *
 * Sample input:
 *   4
 *   1 3 2 6
 *   2
 * Expected output (input prompts not shown):
 *   Average: 2.00
 *   Average: 2.50
 *   Average: 4.00
 */
import java.util.Locale;
import java.util.Scanner;

public class MovingAverages {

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
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            if (i >= k) {
                sum -= a[i - k];
            }
            if (i >= k - 1) {
                System.out.printf(Locale.US, "Average: %.2f%n", (double) sum / k);
            }
        }
    }
}
