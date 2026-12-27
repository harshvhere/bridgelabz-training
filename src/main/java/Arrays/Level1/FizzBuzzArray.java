package Arrays.Level1;
import java.util.Scanner;
public class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        if (number < 1) {
            System.out.println("Invalid input. Enter a positive integer.");
            input.close();
            return;
        }
        String[] results = new String[number + 1];
        // Store FizzBuzz values from zero to the entered number.
        for (int i = 0; i < results.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) results[i] = "FizzBuzz";
            else if (i % 3 == 0) results[i] = "Fizz";
            else if (i % 5 == 0) results[i] = "Buzz";
            else results[i] = String.valueOf(i);
        }
        // Display each position.
        for (int i = 0; i < results.length; i++)
            System.out.println("Position " + (i + 1) + " = " + results[i]);
        input.close();
    }
}
