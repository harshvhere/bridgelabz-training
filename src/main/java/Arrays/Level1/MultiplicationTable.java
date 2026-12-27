package Arrays.Level1;
import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] results = new int[10];
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        // Store products from 1 to 10.
        for (int i = 0; i < results.length; i++) results[i] = number * (i + 1);
        // Display the table.
        for (int i = 0; i < results.length; i++)
            System.out.println(number + " * " + (i + 1) + " = " + results[i]);
        input.close();
    }
}
