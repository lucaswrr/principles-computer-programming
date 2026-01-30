/* declare 5 sets as strings
 * Ask user if birthdate is in set1, set2, and so on to set5
 * Once user has answered, take first number of each set birthdate appears
 * Parse first numbers to ints and add them
 * This version, as opposed to Liang's, avoids hardcoding the first number of each set
 */

import java.util.Scanner;

public class GuessBirthday {

	public static void main(String[] args) {
		// Create Scanner object
		Scanner input = new Scanner(System.in);
		
		// Create sets as strings
		String set1 = "1 3 5 7 \n9 11 12 15 \n17 19 21 23 \n25 27 29 31";
		String set2 = "2 3 6 7 \n10 11 14 15 \n18 19 22 23 \n26 27 30 31";
		String set3 = "4 5 6 7 \n12 13 14 15 \n20 21 22 23 \n28 29 30 31";
		String set4 = "8 9 10 11 \n12 13 14 15 \n24 25 26 27 \n28 29 30 31";
		String set5 = "16 17 18 19 \n20 21 22 23 \n24 25 26 27 \n28 29 30 31";
		
		// Prompt user input
		System.out.println("Is your birthday in Set 1? Enter 0 for no and 1 for yes.");
		System.out.println(set1);
		int inSet1 = input.nextInt();
		
		System.out.println("Is your birthday in Set 2? Enter 0 for no and 1 for yes.");
		System.out.println(set2);
		int inSet2 = input.nextInt();
		
		System.out.println("Is your birthday in Set 3? Enter 0 for no and 1 for yes.");
		System.out.println(set3);
		int inSet3 = input.nextInt();
		
		System.out.println("Is your birthday in Set 4? Enter 0 for no and 1 for yes.");
		System.out.println(set4);
		int inSet4 = input.nextInt();
		
		System.out.println("Is your birthday in Set 5? Enter 0 for no and 1 for yes.");
		System.out.println(set5);
		int inSet5 = input.nextInt();	
		
		// initialize birthday & first integer of each set variables
		int firstInt1 = 0;
		int firstInt2 = 0;
		int firstInt3 = 0;
		int firstInt4 = 0;
		int firstInt5 = 0;
		int birthday = 0;
		
		
		if (inSet1 == 1) { // check in/out/set
			String firstNum1 = "";
			firstNum1 = set1.substring(0, 1); // obtain first number of set
			firstInt1 = Integer.parseInt(firstNum1); // parse to int
			birthday += firstInt1; // add to birthday
		}
		
		if (inSet2 == 1) {
			String firstNum2 = "";
			firstNum2 = set2.substring(0, 1);
			firstInt2 = Integer.parseInt(firstNum2);
			birthday += firstInt2;
		}
		if (inSet3 == 1) {
			String firstNum3 = "";
			firstNum3 = set3.substring(0, 1);
			firstInt3 = Integer.parseInt(firstNum3);
			birthday += firstInt3;
		}
		if (inSet4 == 1) {
			String firstNum4 = "";
			firstNum4 = set4.substring(0, 1);
			firstInt4 = Integer.parseInt(firstNum4);
			birthday += firstInt4;
		}
		if (inSet5 == 1) {
			String firstNum5 = "";
			firstNum5 = set5.substring(0, 2);
			firstInt5 = Integer.parseInt(firstNum5);
			birthday += firstInt5;
		}
		
		// Display birthday
		System.out.println("Your birthday is: " + birthday);
	}

}
