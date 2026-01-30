import java.util.*;

public class chapter2exercise9 {
	public static void main(String[] args) {
		// Create a scanner object
		Scanner input = new Scanner(System.in);
		
		//Prompt user to input miles
		System.out.print("How many miles?");
		double miles = input.nextDouble();
		
		// declare constant
		final double KILOMETERS_PER_MILE = 1.609;
		
		// declare kilometers
		double kilometers;
		
		// calculate conversion
		kilometers = miles * KILOMETERS_PER_MILE;
		
		// display result
		System.out.print(miles + " miles is equal to " +
		kilometers + " km");
	}
}
