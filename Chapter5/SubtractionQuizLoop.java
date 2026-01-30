import java.util.Scanner;
import java.util.Random;

/* Generate two random numbers
 * prompt user with subtraction question
 * grade response
 * repeat 5x
 */


public class SubtractionQuizLoop {

	public static void main(String[] args) {
		// Create scanner object
		Scanner input = new Scanner(System.in);
		
		// Create random object
		Random rand = new Random();
		
		// Declare variables
		int num1, num2, response;
		int questionCount = 0;
		int correctCount = 0;
		
		while (questionCount < 5) {
		// Generate two random numbers
			num1 = rand.nextInt(21);
			num2 = rand.nextInt(21);
			
		// Swap if num1 > num2
			if (num1 < num2) {
				int temp = num1;
				num1 = num2;
				num2 = temp;
			}
			
		// Prompt user input
			System.out.print("What is " +
				num1 + " - " + num2 + "? ");
			response = input.nextInt();
			
		// Track correct/incorrect response
			if (response == num1 - num2)
				correctCount++;

		// Increase question count
			questionCount++;
		}
		
		// Loop ends when count reaches 5
			System.out.println("You scored " + correctCount +
					" out of " + questionCount);
		

	}

}
