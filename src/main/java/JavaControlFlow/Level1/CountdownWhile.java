package JavaControlFlow.Level1;

import java.util.Scanner;

// Count down from the entered number to 1 using a while loop.
public class CountdownWhile {
    public static void main(String[] args) {
        // Get the starting number.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Print the countdown and decrease the counter.
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        input.close();
    }
}
