package JavaControlFlow.Level2;

import java.util.Scanner;
public class FactorsBelow100While {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        if (number > 0 && number < 100) {
            // The PDF title says multiples, but its hint checks divisors of the input.
            int counter = number - 1;
            while (counter > 1) {
                if (number % counter == 0)
                    System.out.println(counter);
                counter--;
            }
        } else {
            System.out.println("Please enter a positive integer below 100.");
        }
        input.close();
    }
}
