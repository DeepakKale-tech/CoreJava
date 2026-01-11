package innerclasses;

class LoginDemo
{
	public void loginValidation(String username, String password) 
	{
		class Validation
		{
			void check()
			{
				if(username == "admin" && password == "123")
				{
					System.out.println("Login success");
				}else {
					System.out.println("Login fail");
				}
			}
			boolean ok()
			{
				return "admin".equals(username) && "123".equals(password);
			}
		}
		Validation v = new Validation();
		v.check();
		/*if(v.ok())
		{
			System.out.println("login true");
		}else
		{
			System.out.println("login false");
		}*/
	}
}
public class TestLocalInnerClass {

	public static void main(String[] args) {
		LoginDemo ld = new LoginDemo();
		ld.loginValidation("user", "999");
		ld.loginValidation("admin", "123");
	}

}
