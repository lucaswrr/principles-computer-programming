import java.util.Scanner;

public class ComputeAndInterpretBMI {

	public static void main(String[] args) {
		// declare conversion factor constants
		final double LB_TO_KG = 0.45359237;
		final double IN_TO_M = 0.0254;
		
		// create scanner object
		Scanner input = new Scanner(System.in);
		
		// prompt user input
		System.out.print("Enter your height in inches: ");
		double height = input.nextInt();
		height *= IN_TO_M;
		
		System.out.print("Enter your weight in pounds: ");
		double weight = input.nextInt();
		weight *= LB_TO_KG;
		
		// calculate BMI
		double bmi = (weight / (height * height));
		
		// classify and display BMI
		System.out.println("Your BMI is " + bmi + ".");
		
		if (bmi < 18.5) {
			System.out.println("You are underweight.");
		}
		else if (bmi < 25.0) {
			System.out.println("Your BMI is normal.");
		}
		else if (bmi < 30.0) {
			System.out.println("You are overweight.");
		}
		else {
			System.out.println("You are obese.");
		}

	}

}
