package JavaControlFlow.Level3;

import java.util.Scanner;
public class HarshadNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number > 0) {
            int originalNumber = number;
            int sum = 0;
            while (number != 0) {
                int digit = number % 10;
                sum += digit;
                number = number / 10;
            }

            if (originalNumber % sum == 0)
                System.out.println(originalNumber + " is a Harshad Number");
            else
                System.out.println(originalNumber + " is not a Harshad Number");
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}
