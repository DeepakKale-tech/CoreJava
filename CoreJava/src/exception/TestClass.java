package exception;
import java.io.File;

public class TestClass {

	public static void main(String[] args) throws ClassNotFoundException 
	{
		// TODO Auto-generated method stub

		try
		{
			Class.forName("TestFile");
			System.out.println("class loaded succesfully");
		}
		catch(Exception e) {
			System.out.println("Error: class not found -"+e.getMessage());
		}
	}

}
