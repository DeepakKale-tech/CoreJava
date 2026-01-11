package thredspack;

class DownloadClass extends Thread 
{
	String filename;
	
	public DownloadClass(String filename)
	{
		this.filename = filename;
	}
	
	public void run()
	{
		for(int i=1;i<=3;i++)
		{
			System.out.println("File : "+filename+" Downloading "+i);
		}
	}
}
public class StartExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DownloadClass d1 = new DownloadClass("File.1");
		DownloadClass d2 = new DownloadClass("File.2");
		d1.start();
		d2.start();
		System.out.println("Main Thread Finished");
	}

}
