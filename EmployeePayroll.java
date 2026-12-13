import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class EmployeePayroll {
    public static void main(String[] args) throws IOException {

        // Open the input file with FileReader and Scanner
        Scanner inFile = new Scanner(new FileReader("employees.txt"));

        // Open the output file with PrintWriter
        PrintWriter outFile = new PrintWriter("payroll.txt");

        // Write the column headers
        outFile.printf("%-20s%8s%8s%12s%n", "Employee", "Rate", "Hours", "Gross Pay");

        // Read each employee until the end of the file
        while (inFile.hasNext()) {
            String firstName = inFile.next();
            String lastName = inFile.next();
            double hourlyRate = inFile.nextDouble();
            double hoursWorked = inFile.nextDouble();

            // Calculate gross pay
            double grossPay = hourlyRate * hoursWorked;

            // Write the formatted line:
            // name in a fixed-width field, rate and pay to 2 decimals, hours to 1 decimal
            String fullName = firstName + " " + lastName;
            outFile.printf("%-20s%8.2f%8.1f%12.2f%n",
                    fullName, hourlyRate, hoursWorked, grossPay);
        }

        // Close both files
        inFile.close();
        outFile.close();

        System.out.println("Payroll report written to payroll.txt");
    }
}
