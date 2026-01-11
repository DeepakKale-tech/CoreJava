package exception;

public class ClassNotFound {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] classNames = {
				"java.util.Scanner","java.util.ArrayList",
				"java.util.HashMap","com.Game.list"
		};
		
		for(String cn : classNames)
		{
			System.out.println("Trying to load class :"+cn);
			
			try {
				Class.forName(cn);
				System.out.println("Loaded Successfully......");
			}catch(Exception e) {
				System.out.println("Failed to load.."+cn);
				System.out.println("Error: Class not found -"+e.getMessage());
			}
		}
	}

}
