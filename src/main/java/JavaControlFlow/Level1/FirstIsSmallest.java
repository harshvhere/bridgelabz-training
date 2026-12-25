package JavaControlFlow.Level1;

import java.util.Scanner;

// Check whether the first number is the smallest of three numbers.
public class FirstIsSmallest {
    public static void main(String[] args) {
        // Get three numbers from the user.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Compare the first number with the other two.
        boolean isFirstSmallest = number1 <= number2 && number1 <= number3;
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        input.close();
    }
}
