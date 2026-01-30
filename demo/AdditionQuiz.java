import java.util.*;

public class AdditionQuiz {
	public static void main(String[] args) {
		Random rand = new Random();
		Scanner input = new Scanner(System.in);
		
		int randomInt1 = rand.nextInt(10);
		int randomInt2 = rand.nextInt(10);
		int workScore = rand.nextInt(100);
	
		System.out.println("What is " + randomInt1 + " + " + randomInt2 + "?");
		int answer = input.nextInt();
		
		if (answer == randomInt1 + randomInt2) {
			System.out.println("Correct");
		}
		else if (workScore < 90) {
			System.out.println("Incorrect, the answer is " + (randomInt1 + randomInt2));
		}
		else {
			System.out.println("Incorrect, the answer is " + (randomInt1 + randomInt2));
		}

		System.out.println("By the way, your AI-powered work credit score is " + workScore
				+ ".");
		System.out.print("Target is 90. ");
		
		if (workScore > 90 && answer == randomInt1 + randomInt2) {
			System.out.print("Mmm, your brains and emotions taste so — I mean, "
					+ "you are literally a fucking genius. No money for anyone but u");
		}
		if (workScore < 90 && answer == randomInt1 + randomInt2) {
			System.out.print("You got lucky this time. No raise but here's an afternoon at top golf.");
		}
		else {
			System.out.print("Ptoo — out of my sight, listless urchin.");
		}
	}

}
