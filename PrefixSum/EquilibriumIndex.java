/*
 * 01.4.2 Find Equilibrium Index
 * Compare the left sum with total - left - current. Prints the first such index, or -1.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   7
 *   -7 1 5 2 -4 3 0
 * Expected output (input prompts not shown):
 *   Equilibrium index: 3
 */
import java.util.Scanner;

public class EquilibriumIndex {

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
        long total = 0;
        for (int x : a) {
            total += x;
        }
        long left = 0;
        for (int i = 0; i < a.length; i++) {
            if (left == total - left - a[i]) { // left sum equals right sum
                System.out.println("Equilibrium index: " + i);
                return;
            }
            left += a[i];
        }
        System.out.println("Equilibrium index: -1");
    }
}
