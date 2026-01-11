package objectclassdemo;
import java.util.Scanner;

class Test
{
	int a,b;
	Test(int a1,int b1)
	{
		this.a = a1;
		this.b = b1;
	}
	int add()
	{
		return a+b;
	}
}
public class ObjectClassTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Test t = new Test(2,5);
		System.out.println(t.add());

		//Scanner sc = new Scanner(System.in);
		System.out.println(t.getClass());
		System.out.println(t.hashCode());
		
		Test t1 = new Test(2,5);
		System.out.println(t1.hashCode());
		System.out.println(t.equals(t1));
		
		Test t2 = t;
		System.out.println(t2.hashCode());
		System.out.println(t.equals(t2));
	}

}
