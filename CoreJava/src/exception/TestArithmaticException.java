package exception;

public class TestArithmaticException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a = 10;
		System.out.println("Before try catch");
		
		try {
			a = a/2;
			System.out.println(a);
		}catch(Exception e) {
			System.out.println("Error : "+e.getMessage());
		}
		try {
			int b[] = new int[5];
			b[5] = 40/3;
			System.out.println(b[5]);
		}
		catch(ArrayIndexOutOfBoundsException e1) {
			System.out.println(e1.getMessage());
		}
		System.out.println("Rest of code");
	}

}
