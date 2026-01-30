/* Generate a 12x12 multiplication table
 * for loop generates rows, using previously generated nums to calculate
 * for loop generates columns, "
 * exit loop when 12 rows & columns are generated
 */

public class MultiplicationTable {

	public static void main(String[] args) {
		// Table heading
		System.out.print("\t\tMULTIPLICATION TABLE\n");
		
		// Number heading
		for (int k = 1; k < 13; k++) {
			System.out.print("   " + k);
		}
		
		System.out.println("\n-------------------------------------------------------");
		
		for (int i = 1; i < 13; i++) { // each iteration executes the nested loop IN ITS ENTIRETY
			System.out.print(i + "|");	//left hand column		
			for (int j = 1; j < 13; j++) { // row for each
				System.out.printf("%4d", i * j);
			}
			System.out.println(); // new line
		}

	}

}
