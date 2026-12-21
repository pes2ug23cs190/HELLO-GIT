package day3;

public class EmployeeWageOOP {
    private static final int IS_FULL_TIME = 1;
    private static final int IS_PART_TIME = 2;

    private final int wagePerHour;
    private final int fullDayHours;
    private final int partTimeHours;
    private final int maxWorkingDays;
    private final int maxWorkingHours;

    public EmployeeWageOOP(int wagePerHour, int fullDayHours, int partTimeHours,
                           int maxWorkingDays, int maxWorkingHours) {
        this.wagePerHour = wagePerHour;
        this.fullDayHours = fullDayHours;
        this.partTimeHours = partTimeHours;
        this.maxWorkingDays = maxWorkingDays;
        this.maxWorkingHours = maxWorkingHours;
    }

    public void computeWage() {
        System.out.println("Welcome to Employee Wage Computation Program (OOP)");

        int totalHours = 0;
        int totalDays = 0;
        int totalWage = 0;

        while (totalHours < maxWorkingHours && totalDays < maxWorkingDays) {
            totalDays++;
            int empCheck = (int) (Math.random() * 3);
            int empHours;

            switch (empCheck) {
                case IS_FULL_TIME:
                    empHours = fullDayHours;
                    break;
                case IS_PART_TIME:
                    empHours = partTimeHours;
                    break;
                default:
                    empHours = 0;
                    break;
            }

            if (totalHours + empHours > maxWorkingHours) {
                empHours = maxWorkingHours - totalHours;
            }

            totalHours += empHours;
            int dailyWage = empHours * wagePerHour;
            totalWage += dailyWage;

            System.out.println("Day " + totalDays + " | Hours: " + empHours + " | Daily Wage: " + dailyWage);
        }

        System.out.println("Total Working Days: " + totalDays);
        System.out.println("Total Working Hours: " + totalHours);
        System.out.println("Total Monthly Wage: " + totalWage);
    }

    public static void main(String[] args) {
        EmployeeWageOOP calculator = new EmployeeWageOOP(20, 8, 8, 20, 100);
        calculator.computeWage();
    }
}