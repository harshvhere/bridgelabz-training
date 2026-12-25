package JavaControlFlow.Level1;

import java.util.Scanner;

// Identify whether a number is positive, negative, or zero.
public class PositiveNegativeZero {
    public static void main(String[] args) {
        // Get the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check the sign of the number.
        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }

        input.close();
    }
}
