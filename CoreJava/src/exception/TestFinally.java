package exception;

public class TestFinally {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
			System.out.println("Inside try block");
			int res = 10/0;
			System.out.println(res);
		}finally {
			System.out.println("Inside finally bloack");
		}
		System.out.println("rest of code");
	}

}
