import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 *
 *
 * @version v1.0
 * @since 11/28/2025
 */
public class SalesAnalysis {

    public static final int WEEKS_IN_MONTH = 4;

    // instance variables
    private double[] weeklyTotal;
    private String inputFile;
    private int lineNumber = 0;

    /**
     * Constructor for objects of class SalesAnalysis
     * @param inputFile path to file from Demo
     */
    public SalesAnalysis(String inputFile) {

        weeklyTotal = new double[WEEKS_IN_MONTH];

        this.inputFile = inputFile;
    }

    /**
     *
     */
    public void processFile() throws IOException {

        File file = new File(inputFile);

        Scanner input = new Scanner(file);

        while (input.hasNextLine()) {

            String[] days = input.nextLine().split(",");

            setArrayElement(days);
        }

        input.close();
    }

    /**
     *
     */
    private void setArrayElement(String[] inArray) {

        double total = 0;

        for (String value : inArray) {

            total += Double.parseDouble(value);
        }

        weeklyTotal[lineNumber] = total;

        lineNumber++;
    }

    /**
     *
     */
    public void writeOutput() {

        double sales;
        double min;
        double max;
        double dailySales;
        double totalSales = 0;

        int minWeek = 1;
        int maxWeek = 1;

        min = max = weeklyTotal[0];

        System.out.println();

        for (int i = 0; i < weeklyTotal.length; i++) {

            sales = weeklyTotal[i];

            totalSales += sales;

            dailySales = sales / 7;

            System.out.println("Week" + (i + 1) + " Info");

            System.out.printf("Total Sales: $%,.2f%n", sales);

            System.out.printf("Avg Daily Sales for Week: $%,.2f%n%n",
                    dailySales);

            if (sales < min) {

                min = sales;

                minWeek = i + 1;
            }

            if (sales > max) {

                max = sales;

                maxWeek = i + 1;
            }
        }

        System.out.printf("Total Sales for all Weeks: $%,.2f%n",
                totalSales);

        System.out.printf("Avg Weekly Sales: $%,.2f%n",
                totalSales / WEEKS_IN_MONTH);

        System.out.println("Week" + maxWeek
                + " had the highest amount of sales");

        System.out.println("Week" + minWeek
                + " had the lowest amount of sales");
    }
}