import java.util.*;

public class IncrementDecrement {
	public static void main(String[] args) {
		double a = 6.5;
		a += a + 1; //a = a + (a + 1)
		System.out.println(a);
		a = 6; // reassign value to a
		a /= 2; // a = a / 2
		System.out.println(a);
		
		// should output 14, then 3
		
		int i = 3, j = 3;
		i++; // add 1 to i
		j--; // subtract 1 from j
		System.out.println(i);
		System.out.println(j);
		
		// should output 4, then 2
		
		// Postincrement: increment k by 1, but use original k in expression
		// newNum uses the original k, but k itself is now 11
		int k = 10;
		int newNum = 10 * k++; 
		System.out.println("k is " + k + ", newNum is " +
		newNum);
		
		// Preincrement: increment m by 1, use incremented m in expression
		// newNum2 uses the incremented m, which is 11
		int m = 10;
		int newNum2 = 10 * (++m);
		System.out.println("m is " + m + ", newNum2 is " + newNum2);
	}
}
