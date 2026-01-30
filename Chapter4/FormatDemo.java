// use printf to display a 3x5 table
// use Math methods to display radians, radians, display sin, cos, tan

public class FormatDemo {

	public static void main(String[] args) {
		// five format specifiers for each column heading
		System.out.printf("%-10s%-10s%-10s%-10s%-10s", // print five strings of 10 width left justified
				"Degrees", "Radians", "Sine", "Cosine", "Tangent"); // here are the strings
		
		// initialize radians 
		double degrees = 30;
		
		// determine radians, sin, cos, & tan
		double radians = Math.toRadians(degrees);
		double sin = Math.sin(radians);
		double cos = Math.cos(radians);
		double tan = Math.tan(radians);
		
		System.out.println("");
		System.out.printf("%-10.0f%-10.3f%-10.3f%-10.3f%-10.3f", degrees, radians, sin, cos, tan);
		//%-10.3f -> floating point number width 10 precise to 3 decimal points
		
		// reinitialize degrees for row 2
		degrees = 60;
		
		// determine radians, sin, cos, & tan
		radians = Math.toRadians(degrees);
		sin = Math.sin(radians);
		cos = Math.cos(radians);
		tan = Math.tan(radians);
		
		System.out.println("");
		System.out.printf("%-10.0f%-10.3f%-10.3f%-10.3f%-10.3f", degrees, radians, sin, cos, tan);

	}

}
