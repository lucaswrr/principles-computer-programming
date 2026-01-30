import java.util.Scanner;

public class FahrenheitToCelsius {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); // new Scanner object
		
		// prompt user input
		System.out.print("Temperature in degrees Fahrenheit: ");
		double fahrenheit = input.nextDouble();
		
		// calculate celsius
		double celsius = (fahrenheit - 32)*5/9;
		
		// display result
		System.out.print(fahrenheit + " degrees fahrenheit is " +
		celsius + " degrees celsius");
	}
}
