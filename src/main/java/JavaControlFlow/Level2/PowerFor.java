package JavaControlFlow.Level2;

import java.util.Scanner;
public class PowerFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter base and positive power: ");
        int number = input.nextInt();
        int power = input.nextInt();

        if (number > 0 && power >= 0) {
            long result = 1;
            for (int i = 1; i <= power; i++)
                result *= number;
            System.out.println(number + " raised to " + power + " = " + result);
        } else {
            System.out.println("Enter a positive base and a non-negative power.");
        }
        input.close();
    }
}
