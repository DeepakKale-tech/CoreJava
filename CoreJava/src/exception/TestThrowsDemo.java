package exception;

public class TestThrowsDemo {

	public void info() throws ArithmeticException
	{
		int a;
		System.out.println(a=20/0);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TestThrowsDemo t = new TestThrowsDemo();
		System.out.println("Before info method");
		try {
			t.info();
		}catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("After info method");
	}

}
