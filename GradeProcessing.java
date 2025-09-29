import java.util.Scanner;
import java.io.*; 
/**
 * 1) Prompt for an input file name until found
 * 2) Prompt for an output file name
 * 3) Process the input file line by line, computing:
 *    - Number of As, Bs, Cs, Ds, Fs
 *    - Lowest, highest, and average scores
 * 4) Write the results to the output file
 * @author Ellie Russo, erusso@student.sdccd.edu
 * @version v1.0
 * @since 9/28/2025
 */

public class GradeProcessing {
    public static void main (String[] args) throws IOException{ 
        //look how small main() is when we divide and conquer into (resusable) methods! Only 4 lines!!!
        String inFile, outFile; //String vars inFile, outFile for the file names
        inFile = getInFile();   //set inFile using getInFile()
        outFile = getOutFile(); //set outFile using getOutFile()
        processFile(inFile, outFile); //call processFile() with inFile and outFile as arguments
    }//end main

    /**
    * Uses Scanner to get and return input file name
    * @return name of file from Scanner //NOTE - Description only for return
    */
    public static String getInFile(){
        String fileName;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the input file (ie input.txt): ");
        fileName = keyboard.nextLine();

        File f = new File(fileName);
        while (!f.exists()) {
            System.out.println("Input file cannot be found.");
            System.out.print("Enter the name of the input file (ie input.txt): ");
            fileName = keyboard.nextLine();
            f = new File(fileName);
        }
        return fileName; //return String var from above
    }

    /**
    * Uses Scanner to get and return output file name
    * @return name of output file from Scanner
    */
    public static String getOutFile(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the output file (ie output.txt): ");
        return keyboard.nextLine();
    }

    /**
    * Processes the input file and writes results to output file.
    * Reads each line of scores until sentinel -1 is reached.
    * For each line, computes counts of letter grades, min, max, average.
    *
    * @param inFileName input file path
    * @param outFileName output file path
    * @throws IOException if file I/O error occurs
    */
    public static void processFile(String inFileName, String outFileName) throws IOException {
        //vars section
        int number;
        int As, Bs, Cs, Ds, Fs, min, max;
        int total, count;
        double avg;
        int set = 1;

        //Scanner and PrintWriter streams section
        File file = new File(inFileName);
        Scanner inStream = new Scanner(file);
        PrintWriter outStream = new PrintWriter(outFileName);

        //outer while loop to test if Scanner object .hasNextLine()
        while (inStream.hasNextLine()) {
            Scanner lineScan = new Scanner(inStream.nextLine());

            As = Bs = Cs = Ds = Fs = count = 0; 
            avg = 0.0; 
            total = 0;
            min = Integer.MAX_VALUE;
            max = Integer.MIN_VALUE;

            //inner while loop looking for sentinel (-1).
            while (lineScan.hasNextInt()) {
                number = lineScan.nextInt();
                if (number == -1) break;

                if (number < min) min = number;
                if (number > max) max = number;

                count++;
                total += number;

                //if-else if section to increment the proper letter grade accumulator
                if (number >= 90) {
                    As++;
                } else if (number >= 80) {
                    Bs++;
                } else if (number >= 70) {
                    Cs++;
                } else if (number >= 60) {
                    Ds++;
                } else {
                    Fs++;
                }
            }//end inner while

            //Write results
            outStream.println("Set " + set + " of grades calculated");
            set++;

            if (count == 0) {
                outStream.println("No grades to average");
            } else {
                outStream.println("Number of As: " + As);
                outStream.println("Number of Bs: " + Bs);
                outStream.println("Number of Cs: " + Cs);
                outStream.println("Number of Ds: " + Ds);
                outStream.println("Number of Fs: " + Fs);
                outStream.println("The high score was: " + max);
                outStream.println("The low score was: " + min);
                avg = (double) total / count;
                outStream.printf("The avg score is: %.1f%n", avg);
            }
            outStream.println(); //blank line between sets
            lineScan.close();
        }//end outer while

        System.out.println("Grade processing is completed");
        System.out.println("You can retrieve the output file at: " + outFileName);

        //close the inStream and outStream
        inStream.close();
        outStream.close();
    }
}