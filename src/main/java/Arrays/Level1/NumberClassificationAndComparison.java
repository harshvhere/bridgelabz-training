package Arrays.Level1;
import java.util.Scanner;
public class NumberClassificationAndComparison {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        // Read five numbers.
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
        // Classify each number.
        for (int number : numbers) {
            if (number > 0) {
                if (number % 2 == 0) System.out.println(number + " is positive and even.");
                else System.out.println(number + " is positive and odd.");
            } else if (number < 0) System.out.println(number + " is negative.");
            else System.out.println("The number is zero.");
        }
        // Compare the first and last values.
        int first = numbers[0], last = numbers[numbers.length - 1];
        if (first == last) System.out.println("First and last elements are equal.");
        else if (first > last) System.out.println("First element is greater than last element.");
        else System.out.println("First element is less than last element.");
        input.close();
    }
}
