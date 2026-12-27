package Arrays.Level2;
import java.util.Scanner;
public class ReverseNumberUsingArrays {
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
        // Count the digits.
        if (temp == 0) count = 1;
        else while (temp > 0) { count++; temp /= 10; }
        int[] digits = new int[count];
        int[] reversedDigits = new int[count];
        temp = number;
        // Store digits from right to left.
        for (int i = 0; i < digits.length; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        // Copy into the second array in reverse order.
        for (int i = 0; i < reversedDigits.length; i++)
            reversedDigits[i] = digits[digits.length - 1 - i];
        System.out.print("Digits in reverse order: ");
        for (int i = 0; i < reversedDigits.length; i++) System.out.print(reversedDigits[i]);
        System.out.println();
        input.close();
    }
}
