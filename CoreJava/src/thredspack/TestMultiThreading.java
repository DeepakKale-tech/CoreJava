package thredspack;

class MusicThread extends Thread
{
	public void run()
	{
		try
		{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Music Playing.... "+i);
			Thread.sleep(1000);
		}
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}
}

class DownloadThread extends Thread
{
	@Override
	public void run()
	{
		try
		{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Downloading file.... "+i*20+"%");
			Thread.sleep(1000);
		}
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
public class TestMultiThreading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MusicThread m = new MusicThread();
		DownloadThread d = new DownloadThread();
		
		m.start();
		d.start();
	}

}
