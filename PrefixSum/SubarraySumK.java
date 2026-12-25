/*
 * 01.4.4 Count Subarrays with Sum K Using a Map
 * A subarray sums to K when an earlier prefix equals current prefix - K.
 * Time: O(n) average
 * Auxiliary space: O(n)
 * Input: n, then n integers, then K
 *
 * Sample input:
 *   3
 *   1 1 1
 *   2
 * Expected output (input prompts not shown):
 *   Subarray count: 2
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SubarraySumK {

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
        System.out.println("Enter K:");
        long k = sc.nextLong();
        Map<Long, Integer> seen = new HashMap<>(); // prefix sum -> how many times
        seen.put(0L, 1); // empty prefix
        long sum = 0;
        long count = 0;
        for (int x : a) {
            sum += x;
            count += seen.getOrDefault(sum - k, 0);
            seen.merge(sum, 1, Integer::sum);
        }
        System.out.println("Subarray count: " + count);
    }
}
