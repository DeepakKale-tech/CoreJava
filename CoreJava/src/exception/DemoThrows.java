package exception;

public class DemoThrows {

	static void show() throws Exception
	{
		throw new Exception("Hello Dk");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
		DemoThrows.show();
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}

}
