import java.util.*;

public class SubtractionQuiz {

	public static void main(String[] args) {
		// Generate two single-digit random integers
		int number1 = (int)(Math.random()*10);
		int number2 = (int)(Math.random()*10);
		
		// If number1 < number2, swap number 1 with number 2
		if (number1 < number2) {
			int temp = number1;
			number1 = number2;
			number2 = temp;
		}
		
		// Prompt user to input answer
		System.out.print("What is " + number1 + " - " + number2 + "? ");
		
		Scanner input = new Scanner(System.in);
		
		int studentAnswer = input.nextInt();
		
		// Check answer and display result 
		if (studentAnswer == (number1 - number2)) {
			System.out.print("Correct! Nice work.");
		}
		else {
			System.out.print("Incorrect. The answer is " + (number1 - number2));
		}
	}

}
