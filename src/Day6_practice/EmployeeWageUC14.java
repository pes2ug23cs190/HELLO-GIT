package day6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

interface IComputeEmpWage {
    void addCompanyEmpWage(String company, int empRatePerHour, int numOfWorkingDays, int maxHoursPerMonth);
    void computeEmpWage();
    int getTotalWage(String company);
}

class CompanyEmpWage {
    public final String company;
    public final int empRatePerHour;
    public final int numOfWorkingDays;
    public final int maxHoursPerMonth;
    public int totalEmpWage;
    public final List<Integer> dailyWages = new ArrayList<>();

    public CompanyEmpWage(String company, int empRatePerHour, int numOfWorkingDays, int maxHoursPerMonth) {
        this.company = company;
        this.empRatePerHour = empRatePerHour;
        this.numOfWorkingDays = numOfWorkingDays;
        this.maxHoursPerMonth = maxHoursPerMonth;
    }

    public void setTotalEmpWage(int totalEmpWage) {
        this.totalEmpWage = totalEmpWage;
    }

    public void addDailyWage(int dailyWage) {
        dailyWages.add(dailyWage);
    }

    @Override
    public String toString() {
        return "Total Emp Wage for Company " + company + " is: " + totalEmpWage + " | Daily Wages: " + dailyWages;
    }
}

class EmpWageBuilder implements IComputeEmpWage {
    public static final int IS_PART_TIME = 1;
    public static final int IS_FULL_TIME = 2;

    private final List<CompanyEmpWage> companyEmpWageList = new ArrayList<>();
    private final Map<String, CompanyEmpWage> companyToEmpWageMap = new HashMap<>();

    @Override
    public void addCompanyEmpWage(String company, int empRatePerHour, int numOfWorkingDays, int maxHoursPerMonth) {
        CompanyEmpWage companyEmpWage = new CompanyEmpWage(company, empRatePerHour, numOfWorkingDays, maxHoursPerMonth);
        companyEmpWageList.add(companyEmpWage);
        companyToEmpWageMap.put(company, companyEmpWage);
    }

    @Override
    public void computeEmpWage() {
        for (CompanyEmpWage companyEmpWage : companyEmpWageList) {
            companyEmpWage.setTotalEmpWage(computeEmpWage(companyEmpWage));
            System.out.println(companyEmpWage);
        }
    }

    @Override
    public int getTotalWage(String company) {
        CompanyEmpWage companyEmpWage = companyToEmpWageMap.get(company);
        if (companyEmpWage == null) {
            return -1;
        }
        return companyEmpWage.totalEmpWage;
    }

    private int computeEmpWage(CompanyEmpWage companyEmpWage) {
        int empHrs;
        int totalEmpHrs = 0;
        int totalWorkingDays = 0;

        while (totalEmpHrs < companyEmpWage.maxHoursPerMonth && totalWorkingDays < companyEmpWage.numOfWorkingDays) {
            totalWorkingDays++;
            int empCheck = (int) (Math.random() * 3);

            switch (empCheck) {
                case IS_PART_TIME:
                    empHrs = 4;
                    break;
                case IS_FULL_TIME:
                    empHrs = 8;
                    break;
                default:
                    empHrs = 0;
                    break;
            }

            if (totalEmpHrs + empHrs > companyEmpWage.maxHoursPerMonth) {
                empHrs = companyEmpWage.maxHoursPerMonth - totalEmpHrs;
            }

            totalEmpHrs += empHrs;
            int dailyWage = empHrs * companyEmpWage.empRatePerHour;
            companyEmpWage.addDailyWage(dailyWage);
        }

        return totalEmpHrs * companyEmpWage.empRatePerHour;
    }
}

public class EmployeeWageUC14 {
    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program (UC14)");
        IComputeEmpWage empWageBuilder = new EmpWageBuilder();
        empWageBuilder.addCompanyEmpWage("DMart", 20, 2, 10);
        empWageBuilder.addCompanyEmpWage("Reliance", 10, 4, 20);
        empWageBuilder.computeEmpWage();
        System.out.println("Queried Total Wage for DMart: " + empWageBuilder.getTotalWage("DMart"));
        System.out.println("Queried Total Wage for Reliance: " + empWageBuilder.getTotalWage("Reliance"));
    }
}