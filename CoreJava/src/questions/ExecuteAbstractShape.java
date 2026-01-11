package questions;

abstract class Shape
{
	abstract void draw();
}

public class ExecuteAbstractShape {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Shape s = new Shape()
		{
			public void draw()
			{
				System.out.println("Shape is Circle");
			}
		};
		s.draw();
	}

}
