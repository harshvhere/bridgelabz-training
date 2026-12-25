package JavaControlFlow.Level1;

import java.util.Scanner;

// Count down from the entered number to 1 using a for loop.
public class CountdownFor {
    public static void main(String[] args) {
        // Get the starting number.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Print the countdown using a for loop.
        for (; counter >= 1; counter--) {
            System.out.println(counter);
        }

        input.close();
    }
}
