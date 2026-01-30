//this doesn't calculate progressive tax correctly
//but the if statements are right
//Liang can suck my dick

import java.util.Scanner;

public class ComputeTax {

	public static void main(String[] args) {	
		Scanner input = new Scanner(System.in);
		System.out.println("What is your filing status?");
		System.out.print("Enter 0 for single, 1 for married filing "
				+ "jointly or qualified widower, 2 for married filing "
				+ "separately, or 3 for head of household.");
		
		int filingStatus = input.nextInt();
		
		System.out.println("What is your income, rounded to the nearest"
				+ " dollar?");
		double income = input.nextDouble();
		
		// switch statement replaces if statements for filing status
		switch(filingStatus) {
		
			case 0: 
				if (income <= 8350) {
					System.out.println("Your income tax is $" + (income * 0.10));
				}
				else if (income <= 33950) {
					System.out.println("Your income tax is $" + (income * 0.15));
				}
				else if (income <= 82250) {
					System.out.println("Your income tax is $" + (income * 0.25));
				}
				else if (income <= 171550) {
					System.out.println("Your income tax is $" + (income * 0.28));
				}
				else if (income <= 372950) {
					System.out.println("Your income tax is $" + (income * 0.33));
				}
				else {
					System.out.println("Your income tax is $" + (income * 0.35));
				}
				break;
			case 1: 
				if (income <= 16700) {
					System.out.println("Your income tax is $" + (income * 0.10));
				}
				else if (income <= 67900) {
					System.out.println("Your income tax is $" + (income * 0.15));
				}
				else if (income <= 137050) {
					System.out.println("Your income tax is $" + (income * 0.25));
				}
				else if (income <= 208850) {
					System.out.println("Your income tax is $" + (income * 0.28));
				}
				else if (income <= 372950) {
					System.out.println("Your income tax is $" + (income * 0.33));
				}
				else {
					System.out.println("Your income tax is $" + (income * 0.35));
				}
				break;
			case 2: 
				if (income <= 8350) {
					System.out.println("Your income tax is $" + (income * 0.10));
				}
				else if (income <= 33950) {
					System.out.println("Your income tax is $" + (income * 0.15));
				}
				else if (income <= 68525) {
					System.out.println("Your income tax is $" + (income * 0.25));
				}
				else if (income <= 104425) {
					System.out.println("Your income tax is $" + (income * 0.28));
				}
				else if (income <= 186475) {
					System.out.println("Your income tax is $" + (income * 0.33));
				}
				else {
					System.out.println("Your income tax is $" + (income * 0.35));
				}
				break;
			case 3:
				if (income <= 11950) {
					System.out.println("Your income tax is $" + (income * 0.10));
				}
				else if (income <= 45500) {
					System.out.println("Your income tax is $" + (income * 0.15));
				}
				else if (income <= 117450) {
					System.out.println("Your income tax is $" + (income * 0.25));
				}
				else if (income <= 190200) {
					System.out.println("Your income tax is $" + (income * 0.28));
				}
				else if (income <= 372950) {
					System.out.println("Your income tax is $" + (income * 0.33));
				}
				else {
					System.out.println("Your income tax is $" + (income * 0.35));
				}
				break;
		}
		
		/* OLD IF STATEMENTS
		if (filingStatus == 0) {
			if (income <= 8350) {
				System.out.println("Your income tax is $" + (income * 0.10));
			}
			else if (income <= 33950) {
				System.out.println("Your income tax is $" + (income * 0.15));
			}
			else if (income <= 82250) {
				System.out.println("Your income tax is $" + (income * 0.25));
			}
			else if (income <= 171550) {
				System.out.println("Your income tax is $" + (income * 0.28));
			}
			else if (income <= 372950) {
				System.out.println("Your income tax is $" + (income * 0.33));
			}
			else {
				System.out.println("Your income tax is $" + (income * 0.35));
			}
		}
		
		if (filingStatus == 1) {
			if (income <= 16700) {
				System.out.println("Your income tax is $" + (income * 0.10));
			}
			else if (income <= 67900) {
				System.out.println("Your income tax is $" + (income * 0.15));
			}
			else if (income <= 137050) {
				System.out.println("Your income tax is $" + (income * 0.25));
			}
			else if (income <= 208850) {
				System.out.println("Your income tax is $" + (income * 0.28));
			}
			else if (income <= 372950) {
				System.out.println("Your income tax is $" + (income * 0.33));
			}
			else {
				System.out.println("Your income tax is $" + (income * 0.35));
			}
		}
		
		if (filingStatus == 2) {
			if (income <= 8350) {
				System.out.println("Your income tax is $" + (income * 0.10));
			}
			else if (income <= 33950) {
				System.out.println("Your income tax is $" + (income * 0.15));
			}
			else if (income <= 68525) {
				System.out.println("Your income tax is $" + (income * 0.25));
			}
			else if (income <= 104425) {
				System.out.println("Your income tax is $" + (income * 0.28));
			}
			else if (income <= 186475) {
				System.out.println("Your income tax is $" + (income * 0.33));
			}
			else {
				System.out.println("Your income tax is $" + (income * 0.35));
			}
		}
		
		if (filingStatus == 3) {
			if (income <= 11950) {
				System.out.println("Your income tax is $" + (income * 0.10));
			}
			else if (income <= 45500) {
				System.out.println("Your income tax is $" + (income * 0.15));
			}
			else if (income <= 117450) {
				System.out.println("Your income tax is $" + (income * 0.25));
			}
			else if (income <= 190200) {
				System.out.println("Your income tax is $" + (income * 0.28));
			}
			else if (income <= 372950) {
				System.out.println("Your income tax is $" + (income * 0.33));
			}
			else {
				System.out.println("Your income tax is $" + (income * 0.35));
			}
		} */

	}

}
