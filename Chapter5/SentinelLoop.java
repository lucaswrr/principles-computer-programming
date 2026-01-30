/* 1. Prompt user input for integers
 * 2. While loop ends when user inputs 0
 * 3. Calculate sum of inputted integers
 */

import java.util.Scanner;

public class SentinelLoop {

	public static void main(String[] args) {
		// Creates scanner
		Scanner input = new Scanner(System.in);
		
		// Declare variables
		int data = 0; // sentinel - controls loop execution
		int sum = 0; // stores input sum
		
		// prompt user input
		System.out.print("Enter an integer\nPress 0 when finished ");
		data = input.nextInt();
		
		// loop adds input to sum and prompts user input for more
		do {
			sum += data;
			System.out.print("Enter another: ");
			data = input.nextInt();
		} while (data != 0);
		
		// loop ends when user enters 0
		System.out.println("Your total is " + sum);

	}

}
