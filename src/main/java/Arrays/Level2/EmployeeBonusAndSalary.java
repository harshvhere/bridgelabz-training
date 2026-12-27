package Arrays.Level2;
import java.util.Scanner;
public class EmployeeBonusAndSalary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int EMPLOYEE_COUNT = 10;
        double[] salaries = new double[EMPLOYEE_COUNT];
        double[] serviceYears = new double[EMPLOYEE_COUNT];
        double[] bonuses = new double[EMPLOYEE_COUNT];
        double[] newSalaries = new double[EMPLOYEE_COUNT];
        double totalBonus = 0.0, totalOldSalary = 0.0, totalNewSalary = 0.0;
        // Read and validate employee details.
        for (int i = 0; i < salaries.length; i++) {
            System.out.print("Enter salary for employee " + (i + 1) + ": ");
            double salary = input.nextDouble();
            System.out.print("Enter years of service: ");
            double years = input.nextDouble();
            if (salary < 0 || years < 0) {
                System.out.println("Invalid input. Enter non-negative values again.");
                i--;
            } else {
                salaries[i] = salary;
                serviceYears[i] = years;
            }
        }
        // Calculate bonuses and totals.
        for (int i = 0; i < salaries.length; i++) {
            double rate = serviceYears[i] > 5 ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * rate;
            newSalaries[i] = salaries[i] + bonuses[i];
            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }
        // Display employee details and totals.
        for (int i = 0; i < salaries.length; i++)
            System.out.println("Employee " + (i + 1) + ": Old salary = " + salaries[i]
                    + ", Bonus = " + bonuses[i] + ", New salary = " + newSalaries[i]);
        System.out.println("Total bonus = " + totalBonus);
        System.out.println("Total old salary = " + totalOldSalary);
        System.out.println("Total new salary = " + totalNewSalary);
        input.close();
    }
}
