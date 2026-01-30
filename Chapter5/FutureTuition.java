import java.util.Scanner;

public class FutureTuition {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter current annual tuition: ");
		double tuition = input.nextDouble();
		
		System.out.print("Enter rate of increase (e.g., 1.07): ");
		double rate = input.nextDouble();
		
		System.out.print("Enter upper bound: ");
		double bound = input.nextDouble();
		
		int year = 0;
		
		while (tuition < bound) {
			tuition *= rate;
			year++;
		}
		
		System.out.println("Assuming a steady annual increase of "
				+ rate + ", tuition will reach $" + bound + " in "
				+ year + " years.");
		System.out.printf("In %1d years, tuition will be $%.2f", 
				year, tuition);

	}

}
