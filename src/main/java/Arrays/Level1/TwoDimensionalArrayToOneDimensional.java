package Arrays.Level1;
import java.util.Scanner;
public class TwoDimensionalArrayToOneDimensional {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int rows = input.nextInt();
        System.out.print("Enter columns: ");
        int columns = input.nextInt();
        if (rows <= 0 || columns <= 0) {
            System.out.println("Rows and columns must be positive.");
            input.close();
            return;
        }
        int[][] matrix = new int[rows][columns];
        // Read the matrix.
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Enter element [" + i + "][" + j + "]: ");
                matrix[i][j] = input.nextInt();
            }
        int[] array = new int[rows * columns];
        int index = 0;
        // Copy matrix values into the one-dimensional array.
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[i].length; j++) {
                array[index] = matrix[i][j];
                index++;
            }
        System.out.print("One-dimensional array: ");
        for (int i = 0; i < array.length; i++) System.out.print(array[i] + " ");
        System.out.println();
        input.close();
    }
}
