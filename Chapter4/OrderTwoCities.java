// prompt user for two city names
// store names as strings
// if unicode value of first city's first letter > unicode of second city's
// first letter, order first city first

import java.util.Scanner;

public class OrderTwoCities {

	public static void main(String[] args) {
		// Create Scanner object
		Scanner input = new Scanner(System.in);
		
		// Prompt user input
		System.out.print("Enter a city: ");
		String city1 = input.nextLine();
		
		System.out.print("Enter another city: ");
		String city2 = input.nextLine();
		
		// Compare strings and display alphabetically sorted result
		if (city1.charAt(0) < city2.charAt(0))
			System.out.print(city1 + ", " + city2);
		else
			System.out.print(city2 + ", " + city1);
		
	}

}
