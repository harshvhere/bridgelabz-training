package JavaControlFlow.Level1;

// Check whether a date falls in the spring season using command-line arguments.
public class SpringSeason {
    public static void main(String[] args) {
        // Ensure that month and day are provided.
        if (args.length < 2) {
            System.out.println("Please provide month and day as command-line arguments.");
            return;
        }

        // Read month and day from command-line arguments.
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Spring season is from March 20 through June 20.
        boolean isSpring = (month == 3 && day >= 20)
                || month == 4
                || month == 5
                || (month == 6 && day <= 20);

        // Display the result.
        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
