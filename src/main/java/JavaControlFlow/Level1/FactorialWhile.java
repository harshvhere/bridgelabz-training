package JavaControlFlow.Level1;

import java.util.Scanner;

// Calculate the factorial of an integer using a while loop.
public class FactorialWhile {
    public static void main(String[] args) {
        // Get the integer from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check that the input is positive.
        if (number > 0) {
            // Calculate factorial using a while loop.
            long factorial = 1;
            int counter = 1;
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            // Display the factorial.
            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
