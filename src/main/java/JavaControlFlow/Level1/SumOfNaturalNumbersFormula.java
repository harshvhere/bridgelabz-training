package JavaControlFlow.Level1;

import java.util.Scanner;

// Check a natural number and calculate the sum using a formula.
public class SumOfNaturalNumbersFormula {
    public static void main(String[] args) {
        // Get the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is a natural number (including zero as allowed by the PDF).
        if (number >= 0) {
            // Calculate the sum of the first n natural numbers.
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
