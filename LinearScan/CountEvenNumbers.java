/*
 * 01.1.2 Count Even Numbers
 * Scan once and count values divisible by 2.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   6
 *   1 2 3 4 -6 0
 * Expected output (input prompts not shown):
 *   Even count: 4
 */
import java.util.Scanner;

public class CountEvenNumbers {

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
        int count = 0;
        for (int x : a) {
            if (x % 2 == 0) { // also correct for negative numbers
                count++;
            }
        }
        System.out.println("Even count: " + count);
    }
}
