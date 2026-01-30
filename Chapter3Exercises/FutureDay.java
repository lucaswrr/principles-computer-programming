// prompt today's day digit
// prompt number of days elapsed
// display today and the future day as days of the week

import java.util.Scanner;

public class FutureDay {
	public static void main(String[] args) {
		//Create scanner object
		Scanner input = new Scanner(System.in);
		
		//Prompt today's date
		System.out.print("Enter today's day of the week as an integer: ");
		int todayInt = input.nextInt();
		
		//Prompt future date
		System.out.print("Enter how many days have elapsed since today as an integer: ");
		int elapsed = input.nextInt();
		
		//Convert todayInt to today string
		String today = "";
		
		switch (todayInt) {
			case 0 : today = "Sunday"; break;
			case 1 : today = "Monday"; break;
			case 2 : today = "Tuesday"; break;
			case 3 : today = "Wednesday"; break;
			case 4 : today = "Thursday"; break;
			case 5 : today = "Friday"; break;
			case 6 : today = "Saturday"; break;
		}
		
		//Calculate future day of week
		int futureDayInt = (todayInt + elapsed) % 7;
		
		//Convert futureDayInt to futureDay string
		String futureDay = "";
		
		switch (futureDayInt) {
			case 0 : futureDay = "Sunday"; break;
			case 1 : futureDay = "Monday"; break;
			case 2 : futureDay = "Tuesday"; break;
			case 3 : futureDay = "Wednesday"; break;
			case 4 : futureDay = "Thursday"; break;
			case 5 : futureDay = "Friday"; break;
			case 6 : futureDay = "Saturday"; break;
		}
		
		// get futureDay to display as a string, like todayInt
		System.out.println("Today is " + today + ". The future day is " + futureDay + ".");
		
	}
}
