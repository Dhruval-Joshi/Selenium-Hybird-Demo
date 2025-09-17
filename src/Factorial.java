
public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
		String a = "madam";
		String b = "";
		
		for(int i =a.length()-1; i >=0; i--) {
			
			b = b + a.charAt(i);
		}
		
		if (a.equalsIgnoreCase(b)) {
			System.out.println("the string is pallindrome");
		}
		else 
			System.out.println("The string is not pallindrome");

}}