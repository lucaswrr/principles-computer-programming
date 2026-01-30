public class Welcome {
	public static void main(String[] args) {
		// Display message "Welcome to Java!" on the console
		System.out.println("Welcome to Java!");
		
		int ages = 14;
		int ticketPrice;
		
		/*
		if (ages >= 16)
			ticketPrice = 20;
		else
			ticketPrice = 10;
		*/
		
		ticketPrice = (ages >= 16) ? 20 : 10;
		// variable = (boolean expression) ? true : false
		
		System.out.print(ticketPrice);
		
		int score = 30;
		int scale = 2;
		int x = 15;
		
		if (x > 10)
			score = 3 * scale;
		else
			score = 4 * scale;
		
		// score = (x > 10) ? 3 * scale ; 4 * scale
		
			
	}
}