import java.util.Scanner;

public class DisplayTime {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); // Prompt user input
		System.out.print("Enter an integer for seconds: ");
		int seconds = input.nextInt();
		int minutes = seconds / 60; // find minutes from seconds
		int remainingSeconds = seconds % 60; // remaining seconds
		
		System.out.print(seconds + " seconds is " + minutes + 
				" minutes and " + remainingSeconds + " seconds.");
	}
}
