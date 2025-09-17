import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TextTesting {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileReader file = new FileReader("C:\\SeleniumPractice\\test.txt");
		BufferedReader br = new BufferedReader(file);
		
		String str;
		
		while((str = br.readLine()) !=null) {
			
			System.out.println(str);
		}
		
		br.close(); 
	}

}
