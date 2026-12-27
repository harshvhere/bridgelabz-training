package Arrays.Level2;
import java.util.Scanner;
public class IndividualBMIRecords {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("Invalid number of persons.");
            input.close();
            return;
        }
        double[] weights = new double[number], heights = new double[number], bmi = new double[number];
        String[] status = new String[number];
        // Read positive weight and height for each person.
        for (int i = 0; i < number; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            double weight = input.nextDouble();
            System.out.print("Enter height (m): ");
            double height = input.nextDouble();
            if (weight <= 0 || height <= 0) {
                System.out.println("Weight and height must be positive. Re-enter.");
                i--;
            } else {
                weights[i] = weight;
                heights[i] = height;
            }
        }
        // Calculate BMI and status.
        for (int i = 0; i < number; i++) {
            bmi[i] = weights[i] / (heights[i] * heights[i]);
            status[i] = getStatus(bmi[i]);
        }
        // Display each person's details.
        for (int i = 0; i < number; i++)
            System.out.println("Person " + (i + 1) + ": Height = " + heights[i]
                    + " m, Weight = " + weights[i] + " kg, BMI = " + bmi[i]
                    + ", Status = " + status[i]);
        input.close();
    }
    private static String getStatus(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25) return "Normal";
        if (bmi < 30) return "Overweight";
        return "Obese";
    }
}
