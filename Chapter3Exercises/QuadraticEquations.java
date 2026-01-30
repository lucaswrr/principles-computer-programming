/* Prompt user to enter values for a, b, c in the discriminant of the quadratic formula
 * b^2-4ac
 * If result is positive, display roots. If 0, display one root. If negative, display no real roots.
 * */

import java.util.Scanner;

public class QuadraticEquations {
	public static void main(String[] args) {
		
		//Create scanner
		Scanner input = new Scanner(System.in);
		
		//Prompt user input
		System.out.print("Enter a value for a: ");
		int a = input.nextInt();
		
		System.out.print("Enter a value for b: ");
		int b = input.nextInt();
		
		System.out.print("Enter a value for c: ");
		int c = input.nextInt();
		
		// calculate discriminant
		double discriminant = (Math.pow((double)(b), 2)) - (4*a*c);
		
		// calculate roots
		double root1 = (-b + Math.sqrt(discriminant))/2*a;
		double root2 = (-b - Math.sqrt(discriminant))/2*a;
		
		// Display result
		if (discriminant > 0)
			System.out.println("The two roots are " + root1 + "and " + root2 + ".");
		else if (discriminant == 0)
			System.out.println("The one root is " + root1);
		else
			System.out.println("The equation has no roots.");
		
	}
}
