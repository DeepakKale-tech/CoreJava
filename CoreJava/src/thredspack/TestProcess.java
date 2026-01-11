package thredspack;


public class TestProcess {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub

		System.out.println("Process Based Multitasking........");
		
		//execute Subtask Alternatively
		System.out.println("Subatask Execute : 1");
		task1subtask1();
		task2subtask1();
		
		System.out.println("Subatask Execute : 2");
		task1subtask2();
		task2subtask2();
	}
	
	
	//Task 1 ==> Subtask 1
	static void task1subtask1() throws InterruptedException
	{
		System.out.println("Task 1- Subtask 1 Started");
		Thread.sleep(1000);
		System.out.println("Task 1- Subtask 1 Completed");
	}
	
	//Task 1 ==> Subtask 2
	static void task1subtask2() throws InterruptedException
	{
		System.out.println("Task 1- Subtask 2 Started");
		Thread.sleep(1000);
		System.out.println("Task 1- Subtask 2 Completed");
	}
	
	//Task 2 ==> Subtask 1
	static void task2subtask1() throws InterruptedException
	{
		System.out.println("Task 2- Subtask 1 Started");
		Thread.sleep(1000);
		System.out.println("Task 2- Subtask 1 Completed");
	}
	
	//Task 2 ==> Subtask 2
	static void task2subtask2() throws InterruptedException
	{
		System.out.println("Task 2- Subtask 2 Started");
		Thread.sleep(1000);
		System.out.println("Task 2- Subtask 2 Completed");
	}
}
