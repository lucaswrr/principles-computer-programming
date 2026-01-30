import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		// Create Scanner object
		Scanner input = new Scanner(System.in);
		
		// Prompt user input
		System.out.print("Enter a year: ");
		int year = input.nextInt();
		
		// Determine if it is a leap year (divisible by 4 and not divisible by
		// 100, or divisible by 400)
		if ((year % 4 == 0 && !(year % 100 == 0)) || year % 400 == 0)
			System.out.print(year + " is a leap year.");
		else
			System.out.print(year + " is not a leap year.");

	}

}
