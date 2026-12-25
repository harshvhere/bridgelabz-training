package JavaControlFlow.Level1;

import java.util.Scanner;

// Find the sum of entered numbers until the user enters zero.
public class SumUntilZero {
    public static void main(String[] args) {
        // Initialize the total and get the first number.
        Scanner input = new Scanner(System.in);
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double number = input.nextDouble();

        // Add each number until zero is entered.
        while (number != 0) {
            total += number;
            System.out.print("Enter another number (0 to stop): ");
            number = input.nextDouble();
        }

        // Display the total.
        System.out.println("Total sum: " + total);
        input.close();
    }
}
