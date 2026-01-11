package thredspack;

class MyThread extends Thread
{
	public void run()
	{
		try
		{
		for(int i=1;i<=5; i++)
		{
			System.out.println("Thread Running : "+i);
			Thread.sleep(1000);
		}
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
public class CreateThread {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub

		MyThread m = new MyThread();
		m.start(); //Start Thread Internally
		//m.run(); // task for thread
		
		for(int i = 1;i<=5;i++)
		{
			System.out.println("Main running : "+i);
			Thread.sleep(1500);
		}
	}

}
