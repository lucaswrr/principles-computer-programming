/* This program converts a number to binary.
 * It came about as a typecasting experiment.
 * I can convert numbers that begin with 1 or 0 to bit form easily
 * because typecasting a double to a byte truncates the decimals.
 * 
		double i = 1.92349843
		byte b = (byte)i;
		System.out.println(b);
		// should return 1
		
		double q = 0.93049233412;
		byte p = (byte)q;
		System.out.println(p);
		// should return 0 

This made me curious about the mathematical conversion from decimal to binary.
To convert to binary, divide a decimal number by 2 repeatedly
until you get a quotient of zero, noting the remainders.
Order the remainders -- which will all be 0s and 1s -- 
from your last calculation to your first.

For any number that requires more than 4 calculations
to reach zero, this program works.
For numbers that require more than 4, this program
manages only the last four digits of the binary form.
*/

/* Next step:
 * - if & while loops:
 * 		if (int quotient > 0), repeat operation
 * 		stop when int quotient = 0
 **/


import java.util.Scanner;

public class Typecasting {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("WELCOME INTEGER.");
		System.out.println("Tell me your name and I shall make you into bits.");
		System.out.print("Who are you? ");
		int givenNumber = input.nextInt();
		
		// binary conversion
		// divide given number repeatedly by 2 until we get the quotient 0
		int quotient1 = givenNumber / 2;
		int remainder1 = givenNumber % 2;
		int quotient2 = quotient1 / 2;
		int remainder2 = quotient1 % 2;
		int quotient3 = quotient2 / 2;
		int remainder3 = quotient2 % 2;
		int quotient4 = quotient3 / 2;
		int remainder4 = quotient3 % 2;
		
		System.out.println(remainder2);
		
		System.out.print(remainder4); 
		System.out.print(remainder3);
		System.out.print(remainder2);
		System.out.println(remainder1);
		
		
		System.out.println("You are hereby christened!");
		System.out.print("Onward with your journey, brave bit.");		
	}
}
