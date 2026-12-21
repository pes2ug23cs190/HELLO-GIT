import java.util.Scanner;

public class LineComparison {
    static double calculateLength(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Line Comparison Computation Program");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter coordinates for Line 1 (x1 y1 x2 y2):");
        Double length1 = calculateLength(
                scanner.nextDouble(), scanner.nextDouble(),
                scanner.nextDouble(), scanner.nextDouble()
        );

        System.out.println("Enter coordinates for Line 2 (x1 y1 x2 y2):");
        Double length2 = calculateLength(
                scanner.nextDouble(), scanner.nextDouble(),
                scanner.nextDouble(), scanner.nextDouble()
        );

        System.out.println("Length of Line 1: " + length1);
        System.out.println("Length of Line 2: " + length2);

        // UC 2: equals()
        if (length1.equals(length2)) {
            System.out.println("Both lines are EQUAL (using equals).");
        } else {
            System.out.println("Both lines are NOT EQUAL (using equals).");
        }

        // UC 3: compareTo()
        int result = length1.compareTo(length2);
        if (result == 0) {
            System.out.println("Line 1 is equal to Line 2 (using compareTo).");
        } else if (result > 0) {
            System.out.println("Line 1 is greater than Line 2 (using compareTo).");
        } else {
            System.out.println("Line 1 is less than Line 2 (using compareTo).");
        }

        scanner.close();
    }
}