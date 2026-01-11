package exception;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class TestIOException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
			FileInputStream fis = new FileInputStream("missingfile.txt");
			System.out.println("File open Succesfully");
			fis.close();
		}
		catch(IOException e) {
			System.out.println("Exception occurs");
			System.out.println(e.getMessage());
		}
		
		
	}

}
