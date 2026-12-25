/*
 * 01.4.5 Build a Two-Dimensional Prefix Sum
 * Build 2D prefix sums, then answer rectangles with inclusion-exclusion.
 * Time: O(rows*cols + q)
 * Auxiliary space: O(rows*cols)
 * Input: rows cols, elements, q, then q lines r1 c1 r2 c2
 *
 * Sample input:
 *   3 3
 *   1 2 3
 *   4 5 6
 *   7 8 9
 *   2
 *   1 1 2 2
 *   0 0 0 0
 * Expected output (input prompts not shown):
 *   Prefix matrix:
 *   [1, 3, 6]
 *   [5, 12, 21]
 *   [12, 27, 45]
 *   Rectangle sum: 28
 *   Rectangle sum: 1
 */
import java.util.Arrays;
import java.util.Scanner;

public class PrefixSum2D {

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
        int rows = m.length;
        int cols = rows == 0 ? 0 : m[0].length;
        long[][] p = new long[rows + 1][cols + 1]; // extra row and column of zeros
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                p[i + 1][j + 1] = m[i][j] + p[i][j + 1] + p[i + 1][j] - p[i][j];
            }
        }
        System.out.println("Prefix matrix:");
        for (int i = 1; i <= rows; i++) {
            System.out.println(Arrays.toString(Arrays.copyOfRange(p[i], 1, cols + 1)));
        }
        System.out.println("Enter number of queries, then r1 c1 r2 c2 for each (0-based):");
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int r1 = sc.nextInt();
            int c1 = sc.nextInt();
            int r2 = sc.nextInt();
            int c2 = sc.nextInt();
            if (r1 < 0 || c1 < 0 || r2 >= rows || c2 >= cols || r1 > r2 || c1 > c2) {
                System.out.println("Invalid query");
            } else {
                long sum = p[r2 + 1][c2 + 1] - p[r1][c2 + 1] - p[r2 + 1][c1] + p[r1][c1];
                System.out.println("Rectangle sum: " + sum);
            }
        }
    }
}
