package Arrays.Level1;
import java.util.Scanner;
public class OddAndEvenArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();
        if (number < 1) {
            System.out.println("Invalid input. Enter a natural number.");
            input.close();
            return;
        }
        int[] odd = new int[number / 2 + 1];
        int[] even = new int[number / 2 + 1];
        int oddIndex = 0, evenIndex = 0;
        // Separate numbers into odd and even arrays.
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) { even[evenIndex] = i; evenIndex++; }
            else { odd[oddIndex] = i; oddIndex++; }
        }
        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIndex; i++) System.out.print(odd[i] + " ");
        System.out.print("\nEven numbers: ");
        for (int i = 0; i < evenIndex; i++) System.out.print(even[i] + " ");
        System.out.println();
        input.close();
    }
}
