import java.util.*;

public class MathRandomPractice {
	
	public static void main(String[] args) {
		int i = (int)(Math.random()*20);
		System.out.println(i);
		
		// Math.random() * (max - min + 1) + min
		int j = (int)(Math.random() * (20 - 10 + 1) + 10);
		System.out.println(j);
		
		int k = (int)(Math.random() * (50 - 10 + 1) + 10);
		System.out.println(k);
		
		int l = (int)(Math.random() * (9 - 6 + 1) + 6);
		System.out.println(l);
	}
}
