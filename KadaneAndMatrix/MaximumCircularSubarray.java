/*
 * 01.5.2 Maximum Circular Subarray
 * The answer is the normal Kadane maximum, or total minus the minimum subarray (the wrapping case).
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   3
 *   5 -3 5
 * Expected output (input prompts not shown):
 *   Maximum circular sum: 10
 */
import java.util.Scanner;

public class MaximumCircularSubarray {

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
        long total = 0;
        long curMax = 0;
        long curMin = 0;
        long maxSum = Long.MIN_VALUE;
        long minSum = Long.MAX_VALUE;
        for (int x : a) {
            total += x;
            curMax = Math.max(x, curMax + x);
            maxSum = Math.max(maxSum, curMax);
            curMin = Math.min(x, curMin + x);
            minSum = Math.min(minSum, curMin);
        }
        // If all values are negative, wrapping would mean choosing nothing
        long best = maxSum < 0 ? maxSum : Math.max(maxSum, total - minSum);
        System.out.println("Maximum circular sum: " + best);
    }
}
