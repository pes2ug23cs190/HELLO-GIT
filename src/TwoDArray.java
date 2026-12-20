import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class TwoDArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));

        out.print("Enter choice (1: int, 2: double, 3: boolean): ");
        out.flush();
        int choice = scanner.nextInt();

        out.print("Enter number of rows (M): ");
        out.flush();
        int m = scanner.nextInt();

        out.print("Enter number of columns (N): ");
        out.flush();
        int n = scanner.nextInt();

        if (choice == 1) {
            int[][] arr = readIntArray(scanner, m, n, out);
            printIntArray(arr, m, n, out);
        } else if (choice == 2) {
            double[][] arr = readDoubleArray(scanner, m, n, out);
            printDoubleArray(arr, m, n, out);
        } else if (choice == 3) {
            boolean[][] arr = readBooleanArray(scanner, m, n, out);
            printBooleanArray(arr, m, n, out);
        } else {
            out.println("Invalid choice.");
        }

        out.flush();
        scanner.close();
    }

    static int[][] readIntArray(Scanner sc, int m, int n, PrintWriter out) {
        int[][] arr = new int[m][n];
        out.println("Enter " + (m * n) + " integer values:");
        out.flush();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        return arr;
    }

    static void printIntArray(int[][] arr, int m, int n, PrintWriter out) {
        out.println("2D Integer Array:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                out.print(arr[i][j] + " ");
            }
            out.println();
        }
    }

    static double[][] readDoubleArray(Scanner sc, int m, int n, PrintWriter out) {
        double[][] arr = new double[m][n];
        out.println("Enter " + (m * n) + " double values:");
        out.flush();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextDouble();
            }
        }
        return arr;
    }

    static void printDoubleArray(double[][] arr, int m, int n, PrintWriter out) {
        out.println("2D Double Array:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                out.print(arr[i][j] + " ");
            }
            out.println();
        }
    }

    static boolean[][] readBooleanArray(Scanner sc, int m, int n, PrintWriter out) {
        boolean[][] arr = new boolean[m][n];
        out.println("Enter " + (m * n) + " boolean values (true/false):");
        out.flush();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextBoolean();
            }
        }
        return arr;
    }

    static void printBooleanArray(boolean[][] arr, int m, int n, PrintWriter out) {
        out.println("2D Boolean Array:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                out.print(arr[i][j] + " ");
            }
            out.println();
        }
    }
}