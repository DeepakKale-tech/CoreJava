package innerclasses;

class TestBank
{
	interface TestAccount
	{
		static void accountType()
		{
			System.out.println("test Account");
		}
	}
}

class SavingAccounts implements TestBank.TestAccount
{
	public void accountType()
	{
		System.out.println("Saving Account");
	}
}

public class TestNestedInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SavingAccounts s = new SavingAccounts();
		s.accountType();
		TestBank.TestAccount.accountType();
	}

}
