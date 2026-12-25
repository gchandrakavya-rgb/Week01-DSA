import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Menu-driven toolkit that applies the Week 01 techniques. */
public class ArrayAnalyticsToolkit {
    private static final Scanner SC = new Scanner(System.in);
    private static final int MAX_SIZE = 100_000;
    private static int[] data = new int[0];

    public static void main(String[] args) {
        try {
            run();
        } catch (NoSuchElementException e) { // input stream closed
            System.out.println("\nInput ended. Goodbye!");
        }
    }

    private static void run() {
        System.out.println("=== Array Analytics Toolkit ===");
        data = readArray();
        while (true) {
            printMenu();
            switch (readInt("Choice: ")) {
                case 1 -> data = readArray();
                case 2 -> minMax();
                case 3 -> evenOdd();
                case 4 -> reverse();
                case 5 -> moveZeros();
                case 6 -> secondLargest();
                case 7 -> System.out.println("Prefix sums: " + Arrays.toString(prefixSums()));
                case 8 -> rangeSum();
                case 9 -> maxSubarray();
                case 10 -> windowSums();
                case 11 -> matrixMenu();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private static void printMenu() {
        System.out.println("""

                Current array: %s
                 1. Enter a new array          7. Prefix sums
                 2. Minimum and maximum        8. Range sum query
                 3. Count even and odd         9. Maximum subarray sum
                 4. Reverse                   10. Sliding-window sums
                 5. Move zeros to end         11. Matrix operations
                 6. Second largest distinct    0. Exit""".formatted(Arrays.toString(data)));
    }

    // Keeps asking until a valid int is typed.
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (SC.hasNextInt()) {
                return SC.nextInt();
            }
            System.out.println("Please enter a whole number (int range).");
            SC.next(); // discard the bad token
        }
    }

    private static int[] readArray() {
        int n = readInt("Array size: ");
        while (n < 0 || n > MAX_SIZE) {
            n = readInt("Size must be 0 to " + MAX_SIZE + ": ");
        }
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = readInt("Element " + i + ": ");
        }
        return a;
    }

    private static boolean isEmpty() {
        if (data.length == 0) {
            System.out.println("Array is empty");
            return true;
        }
        return false;
    }

    private static void minMax() {
        if (isEmpty()) return;
        int min = data[0];
        int max = data[0];
        for (int x : data) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        System.out.println("Min: " + min + ", Max: " + max);
    }

    private static void evenOdd() {
        int even = 0;
        for (int x : data) {
            if (x % 2 == 0) even++;
        }
        System.out.println("Even: " + even + ", Odd: " + (data.length - even));
    }

    // Works on a copy so the original array is preserved.
    private static void reverse() {
        int[] a = data.clone();
        for (int l = 0, r = a.length - 1; l < r; l++, r--) {
            int temp = a[l];
            a[l] = a[r];
            a[r] = temp;
        }
        System.out.println("Reversed: " + Arrays.toString(a));
    }

    private static void moveZeros() {
        int[] a = new int[data.length]; // new arrays start filled with zeros
        int write = 0;
        for (int x : data) {
            if (x != 0) a[write++] = x;
        }
        System.out.println("Zeros moved: " + Arrays.toString(a));
    }

    private static void secondLargest() {
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        for (int x : data) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x < first && x > second) {
                second = x;
            }
        }
        System.out.println(second == Long.MIN_VALUE
                ? "No second distinct largest" : "Second largest: " + second);
    }

    private static long[] prefixSums() {
        long[] p = new long[data.length];
        long sum = 0;
        for (int i = 0; i < data.length; i++) {
            sum += data[i];
            p[i] = sum;
        }
        return p;
    }

    private static void rangeSum() {
        if (isEmpty()) return;
        int l = readInt("Left index (0-based): ");
        int r = readInt("Right index (inclusive): ");
        if (l < 0 || r >= data.length || l > r) {
            System.out.println("Invalid range");
            return;
        }
        long[] p = prefixSums();
        System.out.println("Range sum: " + (p[r] - (l == 0 ? 0 : p[l - 1])));
    }

    private static void maxSubarray() {
        if (isEmpty()) return;
        long current = data[0];
        long best = data[0];
        for (int i = 1; i < data.length; i++) {
            current = Math.max(data[i], current + data[i]);
            best = Math.max(best, current);
        }
        System.out.println("Maximum subarray sum: " + best);
    }

    private static void windowSums() {
        if (isEmpty()) return;
        int k = readInt("Window size k: ");
        if (k <= 0 || k > data.length) {
            System.out.println("Invalid window size");
            return;
        }
        long[] sums = new long[data.length - k + 1];
        long sum = 0;
        for (int i = 0; i < data.length; i++) {
            sum += data[i];
            if (i >= k) sum -= data[i - k];
            if (i >= k - 1) sums[i - k + 1] = sum;
        }
        System.out.println("Window sums: " + Arrays.toString(sums));
    }

    private static void matrixMenu() {
        int rows = readInt("Rows: ");
        int cols = readInt("Columns: ");
        if (rows <= 0 || cols <= 0 || rows > 100 || cols > 100) {
            System.out.println("Rows and columns must be 1 to 100");
            return;
        }
        int[][] m = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = readInt("Element [" + i + "][" + j + "]: ");
            }
        }
        System.out.println("1. Transpose  2. Spiral traversal  3. Rotate 90 degrees clockwise");
        switch (readInt("Choice: ")) {
            case 1 -> printMatrix(transpose(m));
            case 2 -> spiral(m);
            case 3 -> {
                if (rows != cols) {
                    System.out.println("Matrix must be square");
                } else {
                    // rotation = transpose, then reverse each row
                    int[][] t = transpose(m);
                    for (int[] row : t) {
                        for (int l = 0, r = row.length - 1; l < r; l++, r--) {
                            int temp = row[l];
                            row[l] = row[r];
                            row[r] = temp;
                        }
                    }
                    printMatrix(t);
                }
            }
            default -> System.out.println("Invalid choice");
        }
    }

    private static int[][] transpose(int[][] m) {
        int[][] t = new int[m[0].length][m.length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                t[j][i] = m[i][j];
            }
        }
        return t;
    }

    private static void spiral(int[][] m) {
        int top = 0, bottom = m.length - 1, left = 0, right = m[0].length - 1;
        StringBuilder out = new StringBuilder("Spiral:");
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) out.append(' ').append(m[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) out.append(' ').append(m[i][right]);
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) out.append(' ').append(m[bottom][j]);
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) out.append(' ').append(m[i][left]);
                left++;
            }
        }
        System.out.println(out);
    }

    private static void printMatrix(int[][] m) {
        for (int[] row : m) {
            System.out.println(Arrays.toString(row));
        }
    }
}
