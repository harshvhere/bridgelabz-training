package JavaControlFlow.Level1;

import java.util.Scanner;

// Find the sum until the user enters zero or a negative number.
public class SumUntilNonPositive {
    public static void main(String[] args) {
        // Initialize the total.
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        // Continue asking for numbers until break is executed.
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double number = input.nextDouble();

            // Stop when the entered number is zero or negative.
            if (number <= 0) {
                break;
            }

            // Add the positive number to the total.
            total += number;
        }

        // Display the total.
        System.out.println("Total sum: " + total);
        input.close();
    }
}
