import java.util.Scanner;

public class FlipCoin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of times to flip the coin: ");
        int totalFlips = scanner.nextInt();

        if (totalFlips <= 0) {
            System.out.println("Please enter a positive integer.");
            scanner.close();
            return;
        }

        int headsCount = 0;
        int tailsCount = 0;

        for (int i = 0; i < totalFlips; i++) {
            if (Math.random() < 0.5) {
                tailsCount++;
            } else {
                headsCount++;
            }
        }

        double headsPercentage = (headsCount * 100.0) / totalFlips;
        double tailsPercentage = (tailsCount * 100.0) / totalFlips;

        System.out.println("Heads percentage: " + headsPercentage + "%");
        System.out.println("Tails percentage: " + tailsPercentage + "%");

        scanner.close();
    }
}