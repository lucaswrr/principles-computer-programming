/* Prompt user input
 * Check whether input is vowel or consonant
 * If input = a, e, i, o, u it is a vowel
 * Else if it is a char, it is a consonant
 * Else it is an invalid input
 */
import java.util.Scanner;

public class VowelOrConsonant {

	public static void main(String[] args) {
		// Create Scanner object
		Scanner input = new Scanner(System.in);
		
		// Create vowel string
		String vowels = "aeiou";
		
		// Prompt user input
		System.out.print("Enter a letter: ");
		String letterString = input.nextLine();
		
		// Convert user input to char
		char letter = letterString.charAt(0);
		
		if (vowels.contains(letterString))
			System.out.print(letter + " is a vowel.");
		else if (Character.isLetter(letter))
			System.out.print(letter + " is a consonant");
		else
			System.out.print("Invalid input");
			
		

	}

}
