package JavaControlFlow.Level2;

import java.util.Scanner;
public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer greater than 1: ");
        int number = input.nextInt();

        int greatestFactor = 1;
        if (number > 1) {
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }
            System.out.println("Greatest factor beside itself: " + greatestFactor);
        } else {
            System.out.println("Please enter an integer greater than 1.");
        }
        input.close();
    }
}
