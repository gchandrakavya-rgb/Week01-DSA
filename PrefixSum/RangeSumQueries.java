/*
 * 01.4.1 Range Sum Queries
 * Precompute prefix sums so each inclusive range is one subtraction.
 * Time: O(n + q)
 * Auxiliary space: O(n)
 * Input: n, then n integers, q, then q pairs l r
 *
 * Sample input:
 *   5
 *   2 4 -1 3 5
 *   2
 *   0 2
 *   1 4
 * Expected output (input prompts not shown):
 *   Sum: 5
 *   Sum: 11
 */
import java.util.Scanner;

public class RangeSumQueries {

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
        long[] prefix = new long[a.length + 1]; // prefix[i] = sum of first i elements
        for (int i = 0; i < a.length; i++) {
            prefix[i + 1] = prefix[i] + a[i];
        }
        System.out.println("Enter number of queries, then l r for each (0-based):");
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            if (l < 0 || r >= a.length || l > r) {
                System.out.println("Invalid range");
            } else {
                System.out.println("Sum: " + (prefix[r + 1] - prefix[l]));
            }
        }
    }
}
