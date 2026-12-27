package Arrays.Level2;
import java.util.Scanner;
public class YoungestAndTallestFriends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];
        // Read age and height for each friend.
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter " + names[i] + "'s age: ");
            ages[i] = input.nextInt();
            System.out.print("Enter " + names[i] + "'s height: ");
            heights[i] = input.nextDouble();
        }
        int youngest = 0, tallest = 0;
        // Find youngest and tallest friends.
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngest]) youngest = i;
            if (heights[i] > heights[tallest]) tallest = i;
        }
        System.out.println("Youngest: " + names[youngest] + ", age = " + ages[youngest]);
        System.out.println("Tallest: " + names[tallest] + ", height = " + heights[tallest]);
        input.close();
    }
}
