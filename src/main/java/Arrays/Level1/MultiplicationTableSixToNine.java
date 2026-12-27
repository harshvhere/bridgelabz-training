package Arrays.Level1;
import java.util.Scanner;
public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] multiplicationResult = new int[4];
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        // Store products for multipliers 6 through 9.
        for (int i = 0; i < multiplicationResult.length; i++)
            multiplicationResult[i] = number * (i + 6);
        // Display the results.
        for (int i = 0; i < multiplicationResult.length; i++)
            System.out.println(number + " * " + (i + 6) + " = " + multiplicationResult[i]);
        input.close();
    }
}
