package Arrays.Level2;
import java.util.Scanner;
public class StudentMarksAndGradesTwoDimensional {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("Invalid number of students.");
            input.close();
            return;
        }
        int[][] marks = new int[number][3];
        double[] percentages = new double[number];
        String[] grades = new String[number];
        String[] subjects = {"Physics", "Chemistry", "Maths"};
        // Read and validate marks in a two-dimensional array.
        for (int i = 0; i < marks.length; i++) {
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print("Enter " + subjects[j] + " marks for student " + (i + 1) + ": ");
                int mark = input.nextInt();
                if (mark < 0 || mark > 100) {
                    System.out.println("Enter marks from 0 to 100.");
                    j--;
                } else marks[i][j] = mark;
            }
        }
        // Calculate percentage and grade.
        for (int i = 0; i < marks.length; i++) {
            int total = 0;
            for (int j = 0; j < marks[i].length; j++) total += marks[i][j];
            percentages[i] = total / 3.0;
            grades[i] = getGrade(percentages[i]);
        }
        // Display student results.
        for (int i = 0; i < marks.length; i++)
            System.out.println("Student " + (i + 1) + ": Physics = " + marks[i][0]
                    + ", Chemistry = " + marks[i][1] + ", Maths = " + marks[i][2]
                    + ", Percentage = " + percentages[i] + "%, Grade = " + grades[i]);
        input.close();
    }
    private static String getGrade(double percentage) {
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "R";
    }
}
