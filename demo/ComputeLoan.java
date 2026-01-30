import java.util.Scanner;

public class ComputeLoan {
	public static void main(String[] args) {
		// create Scanner object
		Scanner input = new Scanner(System.in);
		
		// prompt user to input annual interest rate, years, and amount
		System.out.print("Enter annual interest rate (%): ");
		double annualRate = input.nextDouble();
		annualRate /= 100; //convert to decimal
		double monthlyRate = annualRate / 12; //convert to monthly rate
		
		System.out.print("Enter number of years: ");
		int numYears = input.nextInt();
		System.out.print("Enter loan amount: ");
		double loanAmount = input.nextDouble();
		
		// calculate monthly payment
		double monthlyPayment = (loanAmount * monthlyRate) / 
				(1 - (1/Math.pow(1 + monthlyRate, numYears * 12)));
		
		// calculate total payment
		double totalPayment = monthlyPayment * numYears * 12;
		
		System.out.println("Your monthly payment is: $" + 
				(int)(monthlyPayment * 100) / 100.0);
		System.out.println("Your total payment is: $" + 
				(int)(totalPayment * 100) / 100.0);
	}
}
