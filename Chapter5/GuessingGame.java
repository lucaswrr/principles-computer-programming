import java.util.Scanner;
import java.util.Random;

public class GuessingGame {

	public static void main(String[] args) {
		// Create Scanner and Random objects
		Scanner input = new Scanner(System.in);
		Random rand = new Random();
		
		// Generate a random number 0-100
		int number = rand.nextInt(101);
		
		// Prompt user input
		System.out.print("Guess a number from 1 to 100: ");
		int guess = input.nextInt();
		
		// While loop checks input vs random number, displays higher or lower
		while (guess != number) {
			if (guess < number)
				System.out.print("Too low, try again: ");
			else if  (guess > number)
				System.out.print("Too high, try again: ");
			guess = input.nextInt();
		}
		
		// Exit loop when user guesses correctly
		System.out.print("Correct! The number was " + number);
		
		

	}

}
