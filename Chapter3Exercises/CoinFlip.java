// prompt user guess
// generate random number 0 or 1
// assign random numbers to heads or tails

import java.util.Scanner;

public class CoinFlip {

	public static void main(String[] args) {
		// Create Scanner
		Scanner input = new Scanner(System.in);
		
		// Prompt user input
		System.out.print("Guess heads (0) or tails (1): ");
		int guess = input.nextInt();
		
		// Math.random() * (max - min + 1) + min
		int result = (int)(Math.random() * 2);
		
		// switch statement to display coin toss outcome
		switch (result) {
			case 0 : System.out.println("It was heads!"); break;
			case 1 : System.out.println("It was tails!"); break;
		}
		
		// if statement to display win/loss
		if (guess == result)
			System.out.print("You won!");
		else
			System.out.print("Better luck next time.");

	}

}
