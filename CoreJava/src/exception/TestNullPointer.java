package exception;

public class TestNullPointer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
		String name = null;
		System.out.println(name.equals("ram"));
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
