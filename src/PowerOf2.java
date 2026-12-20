public class PowerOf2 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide N as a command-line argument.");
            return;
        }

        int maxPower = Integer.parseInt(args[0]);

        if (maxPower < 0 || maxPower >= 31) {
            System.out.println("N must be between 0 and 30.");
            return;
        }

        int currentValue = 1;
        for (int i = 0; i <= maxPower; i++) {
            System.out.println("2^" + i + " = " + currentValue);
            currentValue *= 2;
        }
    }
}