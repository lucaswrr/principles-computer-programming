/* Randomly generate two-digit number
 * If all input digits match random number in order, award = $10,000
 * If all input digits match random number, award = $3,000
 * If one input digit matches one digit in random number, award = $1,000
 */

import java.util.Scanner;

public class Lottery {
	public static void main(String[] args) {
		// Generate random two-digit number
		int lotteryNumber = (int)(Math.random() * 100);
		
		// Get lottery number digits
		int lotteryDigit1 = lotteryNumber / 10;
		int lotteryDigit2 = lotteryNumber % 10;
		
		// Prompt user input
		System.out.print("What is your two-digit guess?: ");
		Scanner input = new Scanner(System.in);
		int userGuess = input.nextInt();
		
		// Display lottery number
		System.out.println("The lottery number is " + lotteryNumber);
		
		// Get user guess digits
		int guessDigit1 = userGuess / 10;
		int guessDigit2 = userGuess % 10;
		
		if (userGuess == lotteryNumber) //exact match
			System.out.println("Your guess matched the number perfectly! "
					+ "You win $10,000.");
		else if (guessDigit1 == lotteryDigit1 && guessDigit2 == lotteryDigit2)
			System.out.println("You matched both digits! You win $3,000.");
		else if (guessDigit1 == lotteryDigit1 
				|| guessDigit2 == lotteryDigit2
				|| guessDigit1 == lotteryDigit2
				|| guessDigit2 == lotteryDigit1) //match one digit
			System.out.println("You matched one digit! You win $1,000.");
		else 
			System.out.println("Sorry, no match. Better luck next time!");
	}
}
