package day1;

public class TestStaticVariable {
	static int a = 10; // Static variable
	int b = 5; // Non-Static Variable
	static void show()
	{
		TestStaticVariable t = new TestStaticVariable();
		System.out.println("Static Value of a is "+a);
		System.out.println("Value of b is "+t.b);
	}
	
	static
	{
		System.out.println("only Static block");
	}
	
	public void display()
	{
		System.out.println("Display public method in day1 Package");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestStaticVariable t = new TestStaticVariable();
		//syso  -shortcut to print statement
		System.out.println("Static variable "+TestStaticVariable.a);
		TestStaticVariable.show();
		t.display();

	}

}
