/*
 * 01.4.3 Running Totals
 * Each position stores the sum of all elements up to it.
 * Time: O(n)
 * Auxiliary space: O(n) for the output array
 * Input: n, then n integers
 *
 * Sample input:
 *   4
 *   1 2 3 4
 * Expected output (input prompts not shown):
 *   Running totals: [1, 3, 6, 10]
 */
import java.util.Arrays;
import java.util.Scanner;

public class RunningTotals {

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
        long[] result = new long[a.length];
        long sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            result[i] = sum;
        }
        System.out.println("Running totals: " + Arrays.toString(result));
    }
}
