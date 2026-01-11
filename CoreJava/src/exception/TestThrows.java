package exception;

public class TestThrows 
{

	static void divide(int a, int b) 
	{
		try
		{
		int result = a/b;
		System.out.println("Result : "+result);
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println("can't divide by zero");
		}
	}
	
	static int div(int x, int y) 
	{
		return x/y;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TestThrows.divide(10, 0);
		
		try 
		{
			System.out.println(TestThrows.div(10, 0));
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}

}
