/*
 * 01.1.4 Check Whether an Array Is Nondecreasing
 * Compare each element with the one before it. Empty and single-element arrays count as sorted.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   5
 *   1 2 2 3 9
 * Expected output (input prompts not shown):
 *   Nondecreasing: true
 */
import java.util.Scanner;

public class CheckNondecreasing {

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
        boolean sorted = true;
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) {
                sorted = false;
                break;
            }
        }
        System.out.println("Nondecreasing: " + sorted);
    }
}
