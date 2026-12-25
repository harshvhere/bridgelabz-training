package JavaControlFlow.Level1;

import java.util.Scanner;

// Calculate the sum of n natural numbers using for and compare with the formula.
public class SumNaturalNumbersFor {
    public static void main(String[] args) {
        // Get the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check whether the input is a natural number.
        if (number >= 0) {
            // Calculate the sum using a for loop.
            int loopSum = 0;
            for (int counter = 1; counter <= number; counter++) {
                loopSum += counter;
            }

            // Calculate the sum using the formula.
            int formulaSum = number * (number + 1) / 2;

            // Display and compare both results.
            System.out.println("Sum using for loop: " + loopSum);
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Are both results equal? " + (loopSum == formulaSum));
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
