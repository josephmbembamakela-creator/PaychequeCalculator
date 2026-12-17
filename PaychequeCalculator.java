import java.util.Scanner;

/**
 * Paycheque Calculator
 * The user enters their hourly rate and the hours of each shift
 * in a two-week pay period. The program adds up the hours and
 * shows the total pay before taxes.
 */
public class PaychequeCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Biweekly Paycheque Calculator ===");

        // Ask for the hourly rate
        System.out.print("Enter your hourly rate: $");
        double hourlyRate = input.nextDouble();

        while (hourlyRate <= 0) {
            System.out.print("Rate must be more than 0. Try again: $");
            hourlyRate = input.nextDouble();
        }

        // Ask how many shifts were worked in the two weeks
        System.out.print("How many shifts did you work in the 2 weeks? ");
        int shifts = input.nextInt();

        while (shifts < 0 || shifts > 14) {
            System.out.print("Enter a number from 0 to 14: ");
            shifts = input.nextInt();
        }

        // Ask for the hours of each shift and add them up
        double totalHours = 0;

        for (int i = 1; i <= shifts; i++) {
            System.out.print("Hours for shift " + i + ": ");
            double hours = input.nextDouble();

            while (hours < 0 || hours > 24) {
                System.out.print("Enter hours from 0 to 24: ");
                hours = input.nextDouble();
            }

            totalHours = totalHours + hours;
        }

        // Work out the pay
        double grossPay = calculatePay(totalHours, hourlyRate);

        // Show the results
        System.out.println();
        System.out.println("Shifts worked: " + shifts);
        System.out.printf("Total hours:   %.2f%n", totalHours);
        System.out.printf("Hourly rate:   $%.2f%n", hourlyRate);
        System.out.printf("Gross pay:     $%.2f%n", grossPay);

        if (shifts > 0) {
            System.out.printf("Average shift: %.2f hours%n", totalHours / shifts);
        }

        System.out.println("(Gross pay is before taxes and deductions.)");
        input.close();
    }

    /**
     * Returns the pay for the given hours and hourly rate.
     */
    public static double calculatePay(double hours, double rate) {
        return hours * rate;
    }
}