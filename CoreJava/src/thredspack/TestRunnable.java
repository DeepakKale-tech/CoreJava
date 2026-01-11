package thredspack;

class TestThreadRun implements Runnable
{
	public void run()
	{
		System.out.println("Thread is running, Its in Active stage");
		System.out.println("Thread is Terminated");
	}
}
public class TestRunnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TestThreadRun tr = new TestThreadRun() ;
		Thread t = new Thread(tr,"MyThread");
		System.out.println(t.getState());
		System.out.println(t.getName());
		t.run();
		System.out.println(t.getState());

	}

}
