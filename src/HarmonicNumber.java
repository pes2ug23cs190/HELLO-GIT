import java.util.Scanner;

public class HarmonicNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Harmonic value N (non-zero positive integer): ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("N must be a positive non-zero integer.");
            scanner.close();
            return;
        }

        double harmonic = 0.0;
        for (int i = 1; i <= n; i++) {
            harmonic += 1.0 / i;
        }

        System.out.println("The " + n + "th Harmonic Value is: " + harmonic);
        scanner.close();
    }
}