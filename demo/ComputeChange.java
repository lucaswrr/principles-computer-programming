// prompts user to enter amount of money, then returns the equivalent
// in dollars, quarters, dimes, nickels, and pennies

import java.util.*;

public class ComputeChange {
	public static void main(String[] args) {
		// prompt user input
		Scanner input = new Scanner(System.in);
		System.out.print("Enter monetary amount as a decimal: ");
		
		double userAmount = input.nextDouble();
		
		int cents = (int)(userAmount * 100); // obtain cents
		int dollars = cents / 100; // obtain dollars
		cents %= 100; // obtain remaining cents
		int quarters = cents / 25; // obtain quarters
		cents %= 25; // obtain remaining cents
		int dimes = cents / 10; // obtain dimes
		cents %= 10; // obtain remaining cents
		int nickels = cents / 5; // obtain nickels
		cents %= 5; // obtain remaining cents
		
		System.out.print("You have " + dollars + " dollars, " +
				quarters + " quarters, " + dimes + " dimes, " + 
				+ nickels + " nickels, and " + cents + " pennies.");
	}
}
