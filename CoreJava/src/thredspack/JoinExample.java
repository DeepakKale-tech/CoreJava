package thredspack;

class ResultTask extends Thread
{
	public void run()
	{
		for(int i=1; i<=3; i++)
		{
			System.out.println("Calculating results....step "+i);
		}
	}
}

class CalculateTask extends Thread
{
	public void run()
	{
		for(int i=1; i<=3; i++)
		{
			System.out.println("Calculating Tasks....step "+i);
		}
	}
}
public class JoinExample {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub

		ResultTask r = new ResultTask();
		CalculateTask c = new CalculateTask();
		
		r.start();
		r.join();
		
		c.start();
		c.join();
		
		System.out.println("Thread Finished");
	}

}
