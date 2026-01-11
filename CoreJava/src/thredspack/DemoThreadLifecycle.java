package thredspack;

class MyOwnThread extends Thread 
{
	public void run()
	{
		System.out.println("Thread is Running");
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			System.out.println("Thread Interrupted : "+e.getMessage());
		}
		System.out.println("Thread is Finished");
	}
	
}
public class DemoThreadLifecycle {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub

		MyOwnThread m = new MyOwnThread();
		
		//New State
		System.out.println("State after Creating Thread "+m.getState());
		
		//Runnable State
		m.start();
		System.out.println("State after Start Method "+m.getState());
		
		Thread.sleep(100);
		System.out.println("State when Sleeping "+m.getState());
		
		m.join();
		System.out.println("State after Completion "+m.getState());


	}

}
