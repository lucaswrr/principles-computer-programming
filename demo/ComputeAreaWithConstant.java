import java.util.*;

public class ComputeAreaWithConstant {
	public static void main(String[] args) {
		final double PI = 3.14159; // declare a constant
		
		// Create a Scanner object
		Scanner input = new Scanner(System.in);
		
		// Prompt the user to enter a radius
		System.out.print("Please enter a radius: ");
		double radius = input.nextDouble();
		
		// Compute area
		double area = radius * radius * PI;
		
		// Display result
		System.out.print("The area of a circle with a radius of " + 
		radius + " is " + area + ".");
	}

}
