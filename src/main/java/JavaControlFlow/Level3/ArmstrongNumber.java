package JavaControlFlow.Level3;

import java.util.Scanner;
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        int originalNumber = number;
        int sum = 0;
        int workingNumber = number;

        if (number >= 0) {
            while (workingNumber != 0) {
                int digit = workingNumber % 10;
                sum += digit * digit * digit;
                workingNumber = workingNumber / 10;
            }

            if (sum == originalNumber)
                System.out.println(originalNumber + " is an Armstrong Number");
            else
                System.out.println(originalNumber + " is not an Armstrong Number");
        } else {
            System.out.println("Please enter a non-negative integer.");
        }
        input.close();
    }
}
