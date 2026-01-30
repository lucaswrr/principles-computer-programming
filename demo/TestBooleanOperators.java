// tests whether inputted number is divisible by:
// 1) 2 and 3 (&&)
// 2) 2 or 3 (||) -- at least one is true
// 3) 2 or 3 but not both (^) -- logical exclusion


import java.util.Scanner;

public class TestBooleanOperators {

	public static void main(String[] args) {
		// Create Scanner
		Scanner input = new Scanner(System.in);
		
		// Prompt user input
		System.out.print("Enter one integer: ");
		int number = input.nextInt();
		
		// Check if it is divisible by 2 and/or 3 
		if (number % 2 == 0 && number % 3 == 0) {
			System.out.println("Your number is divisible by 2 and 3.");
		}
		if (number % 2 == 0 || number % 3 == 0) {
			System.out.println("Your number is divisible by 2 or 3.");
		}
		if (number % 2 == 0 ^ number % 3 == 0) {
			System.out.println("Your number is divisible by 2 or 3, but not both.");
		}
	}

}
