package thredspack;

class EvenTask extends Thread
{
	public void run()
	{
		try
		{
		for(int i=2; i<=10; i+=2)
		{
			System.out.println("Even Number : "+i);
			Thread.sleep(1000);
		}
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class OddTask extends Thread
{
	public void run()
	{
		try
		{
		for(int i=1; i<=10; i+=2)
		{
			System.out.println("Odd Number : "+i);
			Thread.sleep(1000);
		}
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
public class MultiThreadExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EvenTask e = new EvenTask();
		OddTask o = new OddTask();
		e.start();
		o.start();
	}

}
