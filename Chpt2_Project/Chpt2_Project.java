/* Lucas Rudy
 * COP1000
 * Chapter 2 Project
 * January 21, 2026
 */

import java.util.Scanner;

public class Chpt2_Project {

	public static void main(String[] args) {
		// create Scanner object
		Scanner input = new Scanner(System.in);
		
		// prompt user to input speed
		System.out.print("Enter the average mph as an integer: ");
		int averageSpeed = input.nextInt();
		
		// prompt user to input distance
		System.out.print("Enter the trip distance in miles: ");
		double tripDistance = input.nextDouble();
		
		// calculate time = distance / speed
		double tripTime = (double)(tripDistance / averageSpeed);
		
		// display trip time
		System.out.print("This trip will take " + tripTime + " hours.");
		
	}

}
