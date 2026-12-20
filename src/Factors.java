import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to find its prime factors: ");
        int n = scanner.nextInt();

        if (n <= 1) {
            System.out.println("Please enter an integer greater than 1.");
            scanner.close();
            return;
        }

        System.out.print("Prime factors of " + n + ": ");

        for (int i = 2; i * i <= n; i++) {
            while (n % i == 0) {
                System.out.print(i + " ");
                n /= i;
            }
        }

        if (n > 1) {
            System.out.print(n);
        }

        System.out.println();
        scanner.close();
    }
}