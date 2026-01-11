package exception;

public class TestFinallyBloack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		try
		{
			int no = 25/0;
			System.out.println(no);
		}catch(Exception e) {
			System.out.println(e);
		}finally {
			System.out.println("finally block here");
		}
		System.out.println("Code Finished");
	}

}
