package Arrays.Level1;
import java.util.Scanner;
public class StoreNumbersAndFindSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];
        int index = 0;
        double total = 0.0;
        // Read positive values until zero, a negative value, or the array is full.
        while (index < numbers.length) {
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double number = input.nextDouble();
            if (number <= 0) break;
            numbers[index] = number;
            index++;
        }
        // Add and display the entered values.
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }
        System.out.println("Total = " + total);
        input.close();
    }
}
