/*
 * 01.2.5 Find a Pair with a Specified Sum in a Sorted Array
 * Move the left pointer up if the sum is too small, or the right pointer down if too large.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers (sorted), then target
 *
 * Sample input:
 *   5
 *   1 3 4 6 11
 *   10
 * Expected output (input prompts not shown):
 *   Pair: 4 6
 */
import java.util.Scanner;

public class PairWithSum {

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
        System.out.println("Enter target sum:");
        long target = sc.nextLong();
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) {
                System.out.println("Input must be sorted");
                return;
            }
        }
        int left = 0;
        int right = a.length - 1;
        while (left < right) {
            long sum = (long) a[left] + a[right]; // cast avoids int overflow
            if (sum == target) {
                System.out.println("Pair: " + a[left] + " " + a[right]);
                return;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println("No pair found");
    }
}
