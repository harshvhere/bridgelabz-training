package JavaControlFlow.Level3;

import java.util.Scanner;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        boolean isPrime = number > 1;
        for (int i = 2; i < number && isPrime; i++) {
            if (number % i == 0)
                isPrime = false;
        }

        if (isPrime)
            System.out.println(number + " is a Prime Number");
        else
            System.out.println(number + " is not a Prime Number");
        input.close();
    }
}
