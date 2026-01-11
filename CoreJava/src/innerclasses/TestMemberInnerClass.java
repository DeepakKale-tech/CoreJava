package innerclasses;

class Bank
{
	private String BankName = "sbi";
	
	public void nameShow() 
	{
		System.out.println("This is outer class method");
	}
	class Account
	{
		public void nameDisplay()
		{
			System.out.println("Bank Name : "+BankName);
		}
	}
}
public class TestMemberInnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Bank b = new Bank();
		Bank.Account a = b.new Account();
		a.nameDisplay();
		b.nameShow();
		
	}

}
