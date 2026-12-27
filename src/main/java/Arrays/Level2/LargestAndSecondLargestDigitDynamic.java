package Arrays.Level2;
import java.util.Scanner;
public class LargestAndSecondLargestDigitDynamic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();
        if (number < 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        // Store every digit, expanding the array when it is full.
        if (number == 0) digits[index++] = 0;
        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) temp[i] = digits[i];
                digits = temp;
            }
            digits[index] = number % 10;
            index++;
            number /= 10;
        }
        int largest = -1, secondLargest = -1;
        // Find the two largest distinct digits.
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] < largest && digits[i] > secondLargest) {
                secondLargest = digits[i];
            }
        }
        System.out.println("Largest digit = " + largest);
        if (secondLargest == -1) System.out.println("No second-largest distinct digit.");
        else System.out.println("Second-largest digit = " + secondLargest);
        input.close();
    }
}
