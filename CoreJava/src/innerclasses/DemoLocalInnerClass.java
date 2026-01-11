package innerclasses;

class LocalInner
{
	private int age = 15;
	
	public void display() 
	{
		class Local
		{
			public void info() 
			{
				System.out.println("Age : "+age);
			}
		}
		Local l = new Local();
		l.info();
	}
}
public class DemoLocalInnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LocalInner li = new LocalInner();
		li.display();
	}

}
