package day1;

final class Finalclass
{
	public void display()
	{
		System.out.println("This is Final Class");
	}
}

class Subclass extends FinalClass 
{
	public void show()
	{
		System.out.println("subclass");
	}
}
public class TestFinalClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Subclass s = new Subclass();
		s.display();
		s.show();
	}

}
