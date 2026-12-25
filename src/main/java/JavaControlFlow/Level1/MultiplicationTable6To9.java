package JavaControlFlow.Level1;

import java.util.Scanner;

// Print the multiplication table of a number from 6 to 9.
public class MultiplicationTable6To9 {
    public static void main(String[] args) {
        // Get the number from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Print the multiplication table from 6 through 9.
        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + (number * i));
        }

        input.close();
    }
}
