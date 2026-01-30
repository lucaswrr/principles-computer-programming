// prompt user for three corner points of a triangle (x,y)
// calculate side length
// calculate & display three angles

import java.util.Scanner;

public class ComputeAngles {

	public static void main(String[] args) {
		// Create Scanner object
		Scanner input = new Scanner(System.in);
		
		// Prompt user input
		System.out.print("Enter point x1 in degrees: ");
		double x1 = input.nextDouble();
		System.out.print("Enter point y1 in degrees: ");
		double y1 = input.nextDouble();
		
		System.out.print("Enter point x2 in degrees: ");
		double x2 = input.nextDouble();
		System.out.print("Enter point y2 in degrees: ");
		double y2 = input.nextDouble();
		
		System.out.print("Enter point x3 in degrees: ");
		double x3 = input.nextDouble();
		System.out.print("Enter point y3 in degrees: ");
		double y3 = input.nextDouble();
		
		// Calculate side lengths using distance formula
		double sideA = Math.sqrt(Math.pow((x2-x1), 2) + Math.pow((y2-y1), 2));
		double sideB = Math.sqrt(Math.pow((x3-x2), 2) + Math.pow((y3-y2), 2));
		double sideC = Math.sqrt(Math.pow((x3-x1), 2) + Math.pow((y3-y1), 2));
		
		// Calculate angles in radians
		double angleA = Math.acos((sideA*sideA - sideB*sideB - sideC*sideC) / (-2 * sideB * sideC));
		double angleB = Math.acos((sideB*sideB - sideA*sideA - sideC*sideC) / (-2 * sideA * sideC));
		double angleC = Math.acos((sideC*sideC - sideB*sideB - sideA*sideA) / (-2 * sideA * sideB));
		
		// Display result in degrees
		System.out.println("Angle A is " + Math.toDegrees(angleA) + " degrees.");
		System.out.println("Angle B is " + Math.toDegrees(angleB) + " degrees.");
		System.out.println("Angle C is " + Math.toDegrees(angleC) + " degrees.");
		
	}
		
}
