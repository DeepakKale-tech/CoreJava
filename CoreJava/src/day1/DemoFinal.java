package day1;

final class BankAccount
{
	public static final double InterestRate = 0.2;
	private final String Accountholder;
	private double Balance;
	
	public BankAccount(String Accountholder, double Balance)
	{
		this.Accountholder = Accountholder;
		this.Balance = Balance;
	}
	
	public final void addinterest()
	{
		Balance = Balance + (Balance * InterestRate)/100;
		System.out.println("Interest Balance : "+Balance);
	}
	final void deposit(double amount)
	{
		if(amount > 0)
		{
			Balance = Balance + amount;
			
			System.out.println("Balance : "+Balance);
		}else {
		System.out.println("invalid amount");
		}
	}
	public void displayInfo()
	{
		System.out.println("Account Holder Name : "+Accountholder);
		System.out.println("Current Balance : "+Balance);
	}
}

public class DemoFinal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount b = new BankAccount("Deepak", 1000);
		b.displayInfo();
		//b.deposit(755);
		//b.displayInfo();
		b.addinterest();
		
		//System.out.println("Balanec i : "+b.Balance);
	}

}
