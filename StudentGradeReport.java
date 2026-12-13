import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class StudentGradeReport {

    // Column widths
    static final int NAME_WIDTH = 20;
    static final int TEST_WIDTH = 7;
    static final int AVERAGE_WIDTH = 9;

    // Returns the text padded with spaces so it is centered in the given width
    public static String center(String text, int width) {
        int totalPadding = width - text.length();
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;
        return " ".repeat(leftPadding) + text + " ".repeat(rightPadding);
    }

    public static void main(String[] args) throws IOException {

        // Open the input file and the output file
        Scanner inFile = new Scanner(new FileReader("grades.txt"));
        PrintWriter outFile = new PrintWriter("gradeReport.txt");

        // Write the column headers, each centered above its column
        outFile.printf("%s%s%s%s%s%s%s%n",
                center("Student", NAME_WIDTH),
                center("Test1", TEST_WIDTH),
                center("Test2", TEST_WIDTH),
                center("Test3", TEST_WIDTH),
                center("Test4", TEST_WIDTH),
                center("Test5", TEST_WIDTH),
                center("Average", AVERAGE_WIDTH));

        // Read each student until the end of the file
        while (inFile.hasNext()) {
            String firstName = inFile.next();
            String lastName = inFile.next();
            int test1 = inFile.nextInt();
            int test2 = inFile.nextInt();
            int test3 = inFile.nextInt();
            int test4 = inFile.nextInt();
            int test5 = inFile.nextInt();

            // Calculate the average of the five test scores
            double average = (test1 + test2 + test3 + test4 + test5) / 5.0;

            // Write the formatted line; the average is shown to 2 decimal places
            String fullName = firstName + " " + lastName;
            outFile.printf("%-20s%4d   %4d   %4d   %4d   %4d   %7.2f  %n",
                    fullName, test1, test2, test3, test4, test5, average);
        }

        // Close both files
        inFile.close();
        outFile.close();

        System.out.println("Grade report written to gradeReport.txt");
    }
}
