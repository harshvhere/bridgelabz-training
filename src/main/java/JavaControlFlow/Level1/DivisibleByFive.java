package JavaControlFlow.Level1;

import java.util.Scanner;

// Check whether a number is divisible by 5.
public class DivisibleByFive {
    public static void main(String[] args) {
        // Create a Scanner object and get the number.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility by 5.
        boolean isDivisible = number % 5 == 0;
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

        input.close();
    }
}
