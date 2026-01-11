package thredspack;

class ThreadDemo extends Thread 
{
	public void run()
	{
		System.out.println("Thread is running, Its in Active stage");
		System.out.println("Thread is Terminated");
	}
}
public class ThreadLifeCycle {

	public static void main(String[] args) throws InterruptedException   {
		// TODO Auto-generated method stub

		ThreadDemo t = new ThreadDemo();
		System.out.println("Thread is Born, Its in New State");
//		t.start();
		System.out.println(t.getState());
		t.start();
		System.out.println(t.getState());
		t.join();
		System.out.println(t.getState());

	}

}
