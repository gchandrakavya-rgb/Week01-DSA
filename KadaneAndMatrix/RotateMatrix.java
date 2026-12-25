/*
 * 01.5.5 Rotate a Square Matrix by 90 Degrees (Clockwise)
 * Transpose, then reverse each row.
 * Time: O(n^2)
 * Auxiliary space: O(1)
 * Input: rows cols (equal), then elements
 *
 * Sample input:
 *   3 3
 *   1 2 3
 *   4 5 6
 *   7 8 9
 * Expected output (input prompts not shown):
 *   [7, 4, 1]
 *   [8, 5, 2]
 *   [9, 6, 3]
 */
import java.util.Arrays;
import java.util.Scanner;

public class RotateMatrix {

    // Reads rows, columns, then the elements row by row.
    static int[][] readMatrix(Scanner sc) {
        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();
        if (r < 0 || c < 0) {
            throw new IllegalArgumentException("Dimensions cannot be negative");
        }
        System.out.println("Enter the elements row by row:");
        int[][] m = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                m[i][j] = sc.nextInt();
            }
        }
        return m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = readMatrix(sc);
        int n = m.length;
        if (n == 0) {
            System.out.println("Matrix is empty");
            return;
        }
        if (m[0].length != n) {
            System.out.println("Matrix must be square");
            return;
        }
        // Step 1: transpose in place
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = m[i][j];
                m[i][j] = m[j][i];
                m[j][i] = temp;
            }
        }
        // Step 2: reverse every row
        for (int[] row : m) {
            for (int l = 0, r = n - 1; l < r; l++, r--) {
                int temp = row[l];
                row[l] = row[r];
                row[r] = temp;
            }
            System.out.println(Arrays.toString(row));
        }
    }
}
