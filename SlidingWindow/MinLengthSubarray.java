/*
 * 01.3.5 Minimum Length Subarray At Least Target (Positive Values)
 * Grow the window, then shrink it while the sum is large enough. Prints 0 if impossible (or if the array is empty).
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers (positive), then target
 *
 * Sample input:
 *   6
 *   2 3 1 2 4 3
 *   7
 * Expected output (input prompts not shown):
 *   Minimum length: 2
 */
import java.util.Scanner;

public class MinLengthSubarray {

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
        System.out.println("Enter target:");
        long target = sc.nextLong();
        for (int x : a) {
            if (x <= 0) {
                System.out.println("All values must be positive");
                return;
            }
        }
        long sum = 0;
        int left = 0;
        int best = Integer.MAX_VALUE;
        for (int right = 0; right < a.length; right++) {
            sum += a[right];
            // shrink while the window still reaches the target
            while (left <= right && sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= a[left];
                left++;
            }
        }
        System.out.println("Minimum length: " + (best == Integer.MAX_VALUE ? 0 : best));
    }
}
