import java.util.*;

public class DrivingCost {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the driving distance: ");
		double distance = input.nextDouble();
		System.out.print("Enter miles per gallon: ");
		double mpg = input.nextDouble();
		System.out.print("Enter price per gallon: ");
		double gasPerGallon = input.nextDouble();
		
		double drivingCost = (distance / mpg) * gasPerGallon;
		
		System.out.print("The cost of driving is: $" + 
				(int)(drivingCost * 100) / 100.0);
	}

}
