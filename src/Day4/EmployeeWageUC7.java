package day4;

public class EmployeeWageUC7 {
    // Class variables
    public static final int IS_PART_TIME = 1;
    public static final int IS_FULL_TIME = 2;
    public static final int WAGE_PER_HOUR = 20;
    public static final int FULL_DAY_HOURS = 8;
    public static final int PART_TIME_HOURS = 8;
    public static final int MAX_WORKING_DAYS = 20;
    public static final int MAX_WORKING_HOURS = 100;

    // Class method to compute employee wage
    public static int computeEmployeeWage() {
        System.out.println("Welcome to Employee Wage Computation Program (UC7)");

        int totalEmpHrs = 0;
        int totalWorkingDays = 0;

        while (totalEmpHrs <= MAX_WORKING_HOURS && totalWorkingDays < MAX_WORKING_DAYS) {
            totalWorkingDays++;
            int empCheck = (int) (Math.random() * 3);
            int empHrs;

            switch (empCheck) {
                case IS_PART_TIME:
                    empHrs = PART_TIME_HOURS;
                    break;
                case IS_FULL_TIME:
                    empHrs = FULL_DAY_HOURS;
                    break;
                default:
                    empHrs = 0;
                    break;
            }

            if (totalEmpHrs + empHrs > MAX_WORKING_HOURS) {
                empHrs = MAX_WORKING_HOURS - totalEmpHrs;
            }

            totalEmpHrs += empHrs;
            System.out.println("Day " + totalWorkingDays + " | Emp Hrs: " + empHrs);
        }

        int totalEmpWage = totalEmpHrs * WAGE_PER_HOUR;
        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalEmpHrs);
        System.out.println("Total Employee Wage: " + totalEmpWage);
        return totalEmpWage;
    }

    public static void main(String[] args) {
        computeEmployeeWage();
    }
}