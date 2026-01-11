package objectclassdemo;

class Emoplyee
{
	int empno;
	String name;
	Emoplyee(int empno,String name) 
	{
		this.empno = empno;
		this.name = name;
		
	}
	
	Emoplyee(Emoplyee e) //clone without super(copy constructer)
	{
		this.empno = e.empno;
		this.name = e.name;
	}
}
public class TestEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Emoplyee e1 = new Emoplyee(11,"DKING");
		System.out.println(e1.empno+"  "+e1.name);
		System.out.println(e1.hashCode());
		
		Emoplyee e2 = new Emoplyee(e1);
		System.out.println(e2.empno+"  "+e2.name);
		System.out.println(e2.hashCode());
	}

}
