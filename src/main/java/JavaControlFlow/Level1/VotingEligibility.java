package JavaControlFlow.Level1;

import java.util.Scanner;

// Check whether a person can vote based on age.
public class VotingEligibility {
    public static void main(String[] args) {
        // Get the person's age.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Check voting eligibility.
        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        input.close();
    }
}
