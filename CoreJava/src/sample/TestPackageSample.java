package sample;
import day1.TestStaticVariable;


public class TestPackageSample {
	public void show()
	{
		System.out.println("Show method in Sample Package");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Sample Package");
		TestStaticVariable t = new TestStaticVariable();
		t.display();
	}

}


