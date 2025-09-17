import java.util.Scanner;

public class Newsplit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		
		String s [] = a.split(" ");
		System.out.println("The number of words in array is " +s.length);
		
	}

}
