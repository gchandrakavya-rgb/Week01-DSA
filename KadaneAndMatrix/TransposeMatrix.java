/*
 * 01.5.3 Transpose a Matrix
 * Element (i, j) moves to (j, i). Works for rectangular matrices.
 * Time: O(rows*cols)
 * Auxiliary space: O(rows*cols) for the result
 * Input: rows cols, then elements
 *
 * Sample input:
 *   2 3
 *   1 2 3
 *   4 5 6
 * Expected output (input prompts not shown):
 *   [1, 4]
 *   [2, 5]
 *   [3, 6]
 */
import java.util.Arrays;
import java.util.Scanner;

public class TransposeMatrix {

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
        if (m.length == 0 || m[0].length == 0) {
            System.out.println("Matrix is empty");
            return;
        }
        int[][] t = new int[m[0].length][m.length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                t[j][i] = m[i][j];
            }
        }
        for (int[] row : t) {
            System.out.println(Arrays.toString(row));
        }
    }
}
