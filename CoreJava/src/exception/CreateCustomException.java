package exception;

class InvalidAgeException extends Exception 
{
	public InvalidAgeException(String msg)
	{
		super(msg);
		//System.out.println(msg);
	}
}
public class CreateCustomException 
{
	static void checkAge(int age) throws InvalidAgeException
	{
		if(age<18)
		{
			throw new InvalidAgeException("Age must be above 18");
		}else {
		System.out.println("You can Vote");
		}
	}

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		try {
		CreateCustomException.checkAge(2);
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
