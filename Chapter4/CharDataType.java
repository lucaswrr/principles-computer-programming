
public class CharDataType {

	public static void main(String[] args) {
		char ch = 'd'; // stores unicode value
		char ar = 'h';
		
		System.out.print(ch++);
		
		System.out.println("He said \t \"This is an escape sequence\"");
		
		System.out.println(ch > ar);
		
		String message = "Message";
		System.out.println(message.charAt(0));

		String newMessage = "New";
		String concat = message.concat(newMessage); //concatenates message and newMessage and stores in concat
		System.out.println(concat);
		System.out.println(concat.toUpperCase()); // prints concat to upper case
		System.out.println(concat.toLowerCase()); // prints concat to lower case
		
		System.out.println(concat.compareTo(newMessage));
		
		String intString = "123";
		int intValue = Integer.parseInt(intString);
		System.out.println(intValue);
		
	}

}
