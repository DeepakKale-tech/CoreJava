package exception;

public class TestArrayIndexOutofBound {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
		int arr[] = {1,2,3,4};
		System.out.println("print array :"+arr[5]);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
