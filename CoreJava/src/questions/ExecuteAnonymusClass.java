package questions;

interface Message
{
	void printMessage();
}
public class ExecuteAnonymusClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Message m = new Message()
		{
			public void printMessage()
			{
				System.out.println("Interface Message in Anonymus Class");
			}
		};
		m.printMessage();
	}

}
