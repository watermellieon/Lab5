import java.util.Scanner;

/**
 * Program Description
 * Prints the falling distance after each second for a user-specified number of seconds.
 * @author Ellie Russo, erusso@student.sdccd.edu
 * @version v1.0
 * @since 9/28/2025
 */

public class FallingDistance {
    public static final double ACCELERATION = 9.8;
    
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
    //Declare Variables
    int numOfSecs, t;
    double distance;

        System.out.print("Please enter how many seconds to compute: ");
        if (!keyboard.hasNextInt()) 
        {
            System.out.println("Invalid input. Please run the program again and enter an integer.");
            keyboard.close();
            return;
        }
        numOfSecs = keyboard.nextInt();

        System.out.printf("%-11s %11s%n", "Time(secs)", "Distance(m)");
        System.out.printf("%-11s %11s%n", "===========", "===========");

        // For each second compute and display the distance with one decimal place
        for (t = 1; t <= numOfSecs; t++) 
        {
            distance = getDistance(t);
            System.out.printf("%-11d %11.1f%n", t, distance);
        }

        keyboard.close();
    }

    /**
     * Calculate the distance an object falls in the given number of seconds
     * using the formula: distance = 0.5 * g * t^2
     *
     * @param seconds time in seconds (int)
     * @return distance in meters (double)
     */
    public static double getDistance(int seconds)
    {
        return 0.5 * ACCELERATION * Math.pow(seconds, 2);
    }
}