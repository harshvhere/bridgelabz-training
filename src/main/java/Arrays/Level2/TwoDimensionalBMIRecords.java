package Arrays.Level2;
import java.util.Scanner;
public class TwoDimensionalBMIRecords {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("Invalid number of persons.");
            input.close();
            return;
        }
        double[][] personData = new double[number][3];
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
                personData[i][0] = weight;
                personData[i][1] = height;
            }
        }
        // Calculate BMI and status.
        for (int i = 0; i < personData.length; i++) {
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
            status[i] = getStatus(personData[i][2]);
        }
        // Display height, weight, BMI, and status.
        for (int i = 0; i < personData.length; i++)
            System.out.println("Person " + (i + 1) + ": Weight = " + personData[i][0]
                    + " kg, Height = " + personData[i][1] + " m, BMI = "
                    + personData[i][2] + ", Status = " + status[i]);
        input.close();
    }
    private static String getStatus(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25) return "Normal";
        if (bmi < 30) return "Overweight";
        return "Obese";
    }
}
