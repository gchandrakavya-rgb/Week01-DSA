/*
 * 01.1.3 Find the Second Distinct Largest
 * Track the largest and second largest, skipping duplicates of the largest.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   5
 *   10 5 10 8 1
 * Expected output (input prompts not shown):
 *   Second largest: 8
 */
import java.util.Scanner;

public class SecondDistinctLargest {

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
        // long with MIN_VALUE means "not found yet", so Integer.MIN_VALUE stays a valid input
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        for (int x : a) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x < first && x > second) {
                second = x;
            }
        }
        if (second == Long.MIN_VALUE) {
            System.out.println("No second distinct largest");
        } else {
            System.out.println("Second largest: " + second);
        }
    }
}
