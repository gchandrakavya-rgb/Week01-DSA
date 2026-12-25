/*
 * 01.1.1 Find the Minimum
 * Scan once and keep the smallest value seen.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   5
 *   7 2 9 -4 3
 * Expected output (input prompts not shown):
 *   Minimum: -4
 */
import java.util.Scanner;

public class FindMinimum {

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
        int min = a[0]; // start with a real element, not 0
        for (int x : a) {
            if (x < min) {
                min = x;
            }
        }
        System.out.println("Minimum: " + min);
    }
}
