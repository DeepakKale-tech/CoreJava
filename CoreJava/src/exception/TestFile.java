package exception;
import java.io.File;
import java.util.Scanner;

public class TestFile {

	public static void main(String[] args) throws ClassNotFoundException
	{
		// TODO Auto-generated method stub

		Class <?> c = Class.forName("com.Test"); 
		try
		{
		File f = new File("abcd.txt");
		Scanner sc = new Scanner(f);
		}catch(Exception e)
		{
			System.out.println(e);
			System.out.println("File not found or does not exists");
		}
		
	}

}
