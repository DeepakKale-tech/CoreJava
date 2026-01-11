package innerclasses;

abstract class People
{
	abstract void eat();
}

interface Greeting
{
	void sayHello();
}
public class TestAnonymusClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		People p = new People() 
		{
			
			void eat()
			{
				System.out.println("Eat A Apple");
			}
		};
		p.eat();
		
		Greeting g = new Greeting()
		{
			public void sayHello()
			{
				System.out.println("Hello Brother");
			}
		};
		g.sayHello();
	}

}
