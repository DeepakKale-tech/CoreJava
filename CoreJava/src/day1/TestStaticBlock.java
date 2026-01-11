package day1;

class DemoStaticBlock
{
	static
	{
		System.out.println("Static block 1");
	}
	
	static
	{
		System.out.println("Static block 2");
	}
	
	static
	{
		System.out.println("Static block 3");
	}
}

public class TestStaticBlock extends DemoStaticBlock 
{
	
	static
	{
		System.out.println("main Static block");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//DemoStaticBlock d = new DemoStaticBlock();
		System.out.println("Main method print");

	}

}
