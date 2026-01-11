package exception;

class NegativeNumberException extends Exception
{
	public NegativeNumberException(String msg)
	{
		super(msg);
	}
}

public class CustomException{

	static void squareNumber(int num) throws NegativeNumberException
	{
		if(num<0)
		{
			throw new NegativeNumberException("Entered Number can't be Negative");
		}
		else {
			System.out.println("Square of "+num+" is : "+num*num);
		}
	}
	public static void main(String[] args) throws NegativeNumberException {
		// TODO Auto-generated method stub

		try
		{
		CustomException.squareNumber(-2);
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
