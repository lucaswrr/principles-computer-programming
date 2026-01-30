/* Prompt user to enter a, b, c integers
 * if a < b && a < c, put a first
 * etc
 * */

import java.util.Scanner;

public class SortIntegers {
	public static void main(String[] args) { 
	// create Scanner
	Scanner input = new Scanner(System.in);
	
	// prompt user Input
	System.out.print("Enter integer a: ");
	int a = input.nextInt();
	
	System.out.print("Enter integer b: ");
	int b = input.nextInt();
	
	System.out.print("Enter integer c: ");
	int c = input.nextInt();
	
	// if statements checking relationships & sorting
	if (a < b && b < c)
		System.out.println(a + ", " + b + ", " + c);
	else if (a < c && c < b)
		System.out.println(a + ", " + c + ", " + b);
	else if (b < a && a < c)
		System.out.println(b + ", " + a + ", " + c);
	else if (b < c && c < a)
		System.out.println(b + ", " + c + ", " + a);
	else if (a < b)
		System.out.println(c + ", " + a + ", " + b);
	else
		System.out.println(c + ", " + b + ", " + a);
	}
}
