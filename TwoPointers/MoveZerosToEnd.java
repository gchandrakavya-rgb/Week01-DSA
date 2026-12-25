/*
 * 01.2.2 Move Zeros to the End
 * A read pointer finds non-zeros and a write pointer places them, keeping their order.
 * Time: O(n)
 * Auxiliary space: O(1)
 * Input: n, then n integers
 *
 * Sample input:
 *   6
 *   0 1 0 3 -2 0
 * Expected output (input prompts not shown):
 *   Result: [1, 3, -2, 0, 0, 0]
 */
import java.util.Arrays;
import java.util.Scanner;

public class MoveZerosToEnd {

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
        int write = 0; // next position for a non-zero value
        for (int read = 0; read < a.length; read++) {
            if (a[read] != 0) {
                int temp = a[write];
                a[write] = a[read];
                a[read] = temp;
                write++;
            }
        }
        System.out.println("Result: " + Arrays.toString(a));
    }
}
