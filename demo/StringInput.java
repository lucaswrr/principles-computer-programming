import java.util.*;

public class StringInput {
	public static void main(String[] args) {
		System.out.print("What is your first name? ");
		Scanner userInput = new Scanner(System.in);
		String firstName = userInput.next();
		System.out.print("What is your last name? ");
		String lastName = userInput.next();
		System.out.println("Your full name is " + firstName + " "
				+ lastName + ".");
		}
}
