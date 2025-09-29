import java.util.Scanner;

/**
 * Program Description
 * Tests whether a user-entered number is prime.
 * After each test, the user can choose to test another number or quit.
 * @author Ellie Russo, erusso@student.sdccd.edu
 * @version v1.0
 * @since 9/28/2025
 */

public class PrimeNumbers {
    public static void main(String[] args) {
        // Declare variables
        boolean isPrime;
        int number;
        String playAgain;

        Scanner keyboard = new Scanner(System.in);

        // do-while loop to repeat until user chooses "no"
        do {
            // Prompt user
            System.out.print("Enter a whole number > 2 (ie 19) to test if prime: ");
            number = keyboard.nextInt();

            // Call testForPrime method
            isPrime = testForPrime(number);

            // Output result
            if (isPrime) {
                System.out.println(number + " is prime");
            } else {
                System.out.println(number + " is not prime");
            }

            // Ask if user wants to try again
            System.out.print("Enter yes to test another number, no to quit: ");
            playAgain = keyboard.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        keyboard.close();
    } 

    /**
     * Tests if a number is prime.
     * Uses trial division up to the square root of the number.
     *
     * @param inNumber the number to test (int, > 2)
     * @return true if the number is prime, false otherwise
     */
    public static boolean testForPrime(int inNumber) {
        // Declare variables      
        int inNumberSqRt, i = 2;
        boolean isPrimeMethod;
    
        // take square root to shorten testing range
        inNumberSqRt = (int) Math.sqrt(inNumber);

         isPrimeMethod = true; // assume prime until proven otherwise

        for (i = 2; isPrimeMethod && i <= inNumberSqRt; i++) {
            if (inNumber % i == 0) {
                isPrimeMethod = false; // divisible, not prime
            }
        }
        return isPrimeMethod;
    } 
} 