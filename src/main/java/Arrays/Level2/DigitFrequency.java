package Arrays.Level2;
import java.util.Scanner;
public class DigitFrequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();
        if (number < 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }
        int count = 0, temp = number;
        // Count digits, treating zero as one digit.
        if (temp == 0) count = 1;
        else while (temp > 0) { count++; temp /= 10; }
        int[] digits = new int[count];
        temp = number;
        // Store digits in an array.
        for (int i = 0; i < digits.length; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        int[] frequency = new int[10];
        // Count each digit's frequency.
        for (int i = 0; i < digits.length; i++) frequency[digits[i]]++;
        // Display digits that occur.
        for (int i = 0; i < frequency.length; i++)
            if (frequency[i] > 0)
                System.out.println("Digit " + i + " occurs " + frequency[i] + " time(s).");
        input.close();
    }
}
