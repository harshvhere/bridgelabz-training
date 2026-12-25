package JavaControlFlow.Level2;

import java.util.Scanner;
public class YoungestAndTallestFriends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Amar's age and height: ");
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();

        int youngestAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
        double tallestHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));

        System.out.println("Youngest friend(s):");
        if (amarAge == youngestAge) System.out.println("Amar");
        if (akbarAge == youngestAge) System.out.println("Akbar");
        if (anthonyAge == youngestAge) System.out.println("Anthony");

        System.out.println("Tallest friend(s):");
        if (amarHeight == tallestHeight) System.out.println("Amar");
        if (akbarHeight == tallestHeight) System.out.println("Akbar");
        if (anthonyHeight == tallestHeight) System.out.println("Anthony");

        input.close();
    }
}
