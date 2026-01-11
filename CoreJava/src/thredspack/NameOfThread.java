package thredspack;

class ProvideThreadName extends Thread
{
//	ProvideThreadName(String name) 
//	{
//		setName(name);
//	}
	ProvideThreadName(String name) 
	{
		super(name);
	}
	public void run()
	{
		System.out.println("Thread is Running");
		System.out.println("Current thread : "+Thread.currentThread());
		System.out.println("Current thread Name : "+Thread.currentThread().getName());

	}
}
public class NameOfThread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ProvideThreadName p1 = new ProvideThreadName("DK");
		ProvideThreadName p2 = new ProvideThreadName("DK2");
		
		System.out.println("Name of 1st current Thread : "+p1.currentThread().getName());
		System.out.println("Name of 2nd current Thread : "+p2.currentThread().getName());
		
		p1.start();
		p2.start();
		
		System.out.println("Name of First Thread : "+p1.getName());
		System.out.println("Name of 2nd Thread : "+p2.getName());
	}

}
