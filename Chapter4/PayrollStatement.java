/* Prompt user input for name, hours worked, hourly rate, fed rate, state rate
 * Store info
 * Use format specifiers to display info 
 * Display gross pay and calculate tax, too
 */

import java.util.Scanner;

public class PayrollStatement {

	public static void main(String[] args) {
		// Create Scanner object
		Scanner input = new Scanner(System.in);
		
		// Prompt user input
		System.out.print("Enter employee's last name: ");
		String name = input.nextLine();
		
		System.out.print("Enter hours worked: ");
		int hours = input.nextInt();
		
		System.out.print("Enter pay rate: ");
		double rate = input.nextDouble();
		double paycheck = rate*hours; // calculate paycheck
		
		System.out.print("Enter federal withholding tax rate as a decimal (e.g., 0.20): ");
		double fedTax = input.nextDouble();
		
		System.out.print("Enter state withholding tax rate as a decimal: ");
		double stateTax = input.nextDouble();
		
		
		// Display info as a 2x6 table left justified
		
		System.out.println("");
		System.out.printf("%-25s%-10s\n", "Name:", name); // name
		System.out.printf("%-25s%-4d\n", "Hours worked:", hours); // hours worked
		System.out.printf("%-25s%-4.2f\n\n", "Hourly rate:", rate); // pay rate
		System.out.printf("%-25s%-4.2f\n\n", "GROSS PAY:", paycheck); // gross paycheck
		System.out.printf("%-25s%-4.2f\n", "Fed tax withheld:", (fedTax*paycheck)); // hours worked
		System.out.printf("%-25s%-4.2f\n\n", "State tax withheld:", (stateTax*paycheck)); // hours worked
		System.out.printf("%-25s%-4.2f\n", "TOTAL PAY:", (paycheck-((stateTax*paycheck)+(fedTax*paycheck)))); // paycheck

		

	}

}
