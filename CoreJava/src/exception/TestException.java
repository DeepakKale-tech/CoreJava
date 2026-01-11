package exception;

public class TestException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TestException t = new TestException();
		System.out.println("Before Exception testing");
		
		try
		{
		int a = 5/0;
		}catch(Exception e)
		{
			System.out.println(e);
			System.out.println("can not be divided by 0");
		}
		System.out.println("After Exception testing");
	}

}
