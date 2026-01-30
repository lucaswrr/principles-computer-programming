/* Prompt user to enter two positive integers
 * Find their greatest common divisor
 * Check 
 */

import java.util.Scanner;

public class GreatestCommonDivisor {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		// Prompt user input
		System.out.print("Enter a positive integer: ");
		int n1 = input.nextInt();
		
		System.out.print("Enter another positive integer: ");
		int n2 = input.nextInt();
		
		int gcd = 1; // initial gcd (can't divide by 0)
		int k = 2; // possible gcd
		
		while (k <= n1 && k <= n2) {
			if (n1 % k == 0 && n2 % k == 0) //n1 & n2 % 0 means it is a divisor
				gcd = k; // update gcd
			k++; // next possible gcd
		}
		
		System.out.println("The greatest common divisor of "
				+ n1 + " and " + n2 + " is " + gcd);

	}

}
