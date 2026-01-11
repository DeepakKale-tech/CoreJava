package questions;

class Math
{
	public void calculate(int s)
	{
		class Square
		{
			public void showSquare()
			{
				int result = s*s;
				System.out.println("Square is : "+result);
			}
		}
		Square sq = new Square();
		sq.showSquare();
	}
}
public class ExecuteMath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Math m = new Math();
		m.calculate(3);
	}

}
