package JavaControlFlow.Level1;

import java.util.Scanner;

// Print whether each number from 1 to N is odd or even.
public class OddEvenFromOneToN {
    public static void main(String[] args) {
        // Get the upper limit from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the input is a natural number.
        if (number > 0) {
            // Check each number from 1 through the entered number.
            for (int counter = 1; counter <= number; counter++) {
                if (counter % 2 == 0) {
                    System.out.println(counter + " is even");
                } else {
                    System.out.println(counter + " is odd");
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
