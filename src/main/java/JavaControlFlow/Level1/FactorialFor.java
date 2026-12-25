package JavaControlFlow.Level1;

import java.util.Scanner;

// Calculate the factorial of an integer using a for loop.
public class FactorialFor {
    public static void main(String[] args) {
        // Get the integer from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check that the input is positive.
        if (number > 0) {
            // Calculate factorial using a for loop.
            long factorial = 1;
            for (int counter = 1; counter <= number; counter++) {
                factorial *= counter;
            }

            // Display the factorial.
            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
