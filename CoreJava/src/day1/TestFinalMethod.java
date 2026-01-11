package day1;

class Parent
{
	final void show()
	{
		System.out.println("Show Method in Parent class");
	}
}

class Child extends Parent
{
	@Override
	final void show()
	{
		System.out.println("Show Method in Child class");
	}
}
public class TestFinalMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c = new Child();
		c.show();
	}

}
