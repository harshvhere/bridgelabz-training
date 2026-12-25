package JavaControlFlow.Level3;

import java.util.Scanner;
public class CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int count = 0;
        int workingNumber = Math.abs(number);

        if (workingNumber == 0)
            count = 1;
        else {
            while (workingNumber != 0) {
                workingNumber = workingNumber / 10;
                count++;
            }
        }

        System.out.println("Number of digits: " + count);
        input.close();
    }
}
