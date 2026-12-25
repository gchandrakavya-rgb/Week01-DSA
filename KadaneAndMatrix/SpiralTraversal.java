/*
 * 01.5.4 Spiral Traversal
 * Walk the outer boundary, then shrink the four edges inward.
 * Time: O(rows*cols)
 * Auxiliary space: O(1) beyond the output
 * Input: rows cols, then elements
 *
 * Sample input:
 *   3 3
 *   1 2 3
 *   4 5 6
 *   7 8 9
 * Expected output (input prompts not shown):
 *   Spiral: 1 2 3 6 9 8 7 4 5
 */
import java.util.Scanner;

public class SpiralTraversal {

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
        int top = 0;
        int bottom = m.length - 1;
        int left = 0;
        int right = m[0].length - 1;
        StringBuilder out = new StringBuilder("Spiral:");
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) out.append(' ').append(m[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) out.append(' ').append(m[i][right]);
            right--;
            if (top <= bottom) { // avoid repeating a single row
                for (int j = right; j >= left; j--) out.append(' ').append(m[bottom][j]);
                bottom--;
            }
            if (left <= right) { // avoid repeating a single column
                for (int i = bottom; i >= top; i--) out.append(' ').append(m[i][left]);
                left++;
            }
        }
        System.out.println(out);
    }
}
