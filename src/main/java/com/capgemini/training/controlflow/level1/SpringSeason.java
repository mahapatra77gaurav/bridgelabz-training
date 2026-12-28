package com.capgemini.training.controlflow.level1;

/**
 * Checks if a command-line date (month, day) falls in Spring Season (March 20 to June 20).
 *
 * @author Gaurav
 * @since 24-12-2026
 */
public class SpringSeason {
    public static void main(String[] args) {
        // Parse month and day from command-line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check date range from March 20 to June 20
        boolean isSpring = (month == 3 && day >= 20 && day <= 31)
                || (month == 4 && day >= 1 && day <= 30)
                || (month == 5 && day >= 1 && day <= 31)
                || (month == 6 && day >= 1 && day <= 20);

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
