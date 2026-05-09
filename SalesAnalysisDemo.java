import java.util.Scanner;
import java.io.File;
import java.io.IOException;

/**
 *
 *
 *
 * @version v1.0
 * @since 11/28/2025
 */
public class SalesAnalysisDemo {

    public static void main(String[] args) throws IOException {

        //variables
        String input;
        File file;

        //Get user input and ensure that file exists
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Please enter path to SalesData.txt file: ");
        input = keyboard.nextLine();

        file = new File(input);

        while (!file.exists()) {

            System.out.print("File not found/Incorrect file path!");

            System.out.print("Please enter path to SalesData.txt file: ");
            input = keyboard.nextLine();

            file = new File(input);
        }

        SalesAnalysis numbers = new SalesAnalysis(input);

        numbers.processFile();

        numbers.writeOutput();

        keyboard.close();
    }
}