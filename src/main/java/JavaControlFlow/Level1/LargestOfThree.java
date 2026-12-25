package JavaControlFlow.Level1;

import java.util.Scanner;

// Check which of three numbers is the largest.
public class LargestOfThree {
    public static void main(String[] args) {
        // Get three numbers from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check whether each number is greater than or equal to the other two.
        boolean firstIsLargest = number1 >= number2 && number1 >= number3;
        boolean secondIsLargest = number2 >= number1 && number2 >= number3;
        boolean thirdIsLargest = number3 >= number1 && number3 >= number2;

        // Display the three results.
        System.out.println("Is the first number the largest? " + firstIsLargest);
        System.out.println("Is the second number the largest? " + secondIsLargest);
        System.out.println("Is the third number the largest? " + thirdIsLargest);

        input.close();
    }
}
