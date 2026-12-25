/*
 * 01.2.3 Remove Sorted Duplicates
 * Overwrite the front of the sorted array with each new value.
 * Time: O(n)
 * Auxiliary space: O(1) for the removal (the printing copy uses O(n))
 * Input: n, then n integers (sorted)
 *
 * Sample input:
 *   7
 *   1 1 2 3 3 3 4
 * Expected output (input prompts not shown):
 *   Unique count: 4
 *   Unique values: [1, 2, 3, 4]
 */
import java.util.Arrays;
import java.util.Scanner;

public class RemoveSortedDuplicates {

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
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) {
                System.out.println("Input must be sorted");
                return;
            }
        }
        int length = a.length == 0 ? 0 : 1; // length of the unique part
        for (int i = 1; i < a.length; i++) {
            if (a[i] != a[length - 1]) {
                a[length] = a[i];
                length++;
            }
        }
        System.out.println("Unique count: " + length);
        System.out.println("Unique values: " + Arrays.toString(Arrays.copyOf(a, length)));
    }
}
