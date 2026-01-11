package thredspack;

class MusicThread2 extends Thread
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Music Playing.... "+i);
			try
			{
			Thread.sleep(1000);
			}catch(Exception e)
			{
			System.out.println(e);
			}
		}
	}
}

class DownloadThread2 extends Thread
{
	@Override
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Downloading file.... "+i*20+"%");
			try
			{
			Thread.sleep(1000);
			}catch(Exception e)
			{
				System.out.println(e);
			}
		}
	}
}
public class TestMultiThreading2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MusicThread2 m = new MusicThread2();
		DownloadThread2 d = new DownloadThread2();
		
		m.start();
		d.start();
	}

}
