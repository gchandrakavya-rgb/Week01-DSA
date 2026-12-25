/*
 * 01.2.1 Reverse an Array In Place
 * Swap the two ends and move both pointers inward.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   5
 *   1 2 3 4 5
 * Expected output (input prompts not shown):
 *   Reversed: [5, 4, 3, 2, 1]
 */
import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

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
        int left = 0;
        int right = a.length - 1;
        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
        System.out.println("Reversed: " + Arrays.toString(a));
    }
}
