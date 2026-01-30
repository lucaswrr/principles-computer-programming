import java.util.*;

public class AdditionQuiz {
	public static void main(String[] args) {
		// Create Random and Scanner objects
		Random rand = new Random();
		Scanner input = new Scanner(System.in);
		
		// Generate random integers
		int integer1 = rand.nextInt(10);
		int integer2 = rand.nextInt(10);
		
		// Prompt user input
		System.out.print("What is " + integer1 + " + " + integer2 + "? ");
		int answer = input.nextInt();
		
		// while loop checks user input against correct answer
		while ((integer1 + integer2) != answer) {
			System.out.print("Try again. ");
			System.out.print("What is " + integer1 + " + " + integer2 + "? ");
			answer = input.nextInt(); // add another scanner input so the loop is finite
		}
		
		System.out.print("Correct!"); // exit loop when user answers correctly
		
	}

}
