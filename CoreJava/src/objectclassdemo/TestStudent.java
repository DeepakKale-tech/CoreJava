package objectclassdemo;

class Student implements Cloneable
{
	int rollno;
	String name;
	
	Student(int rn, String n)
	{
		this.rollno = rn;
		this.name = n;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}

public class TestStudent {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		try
		{
			Student s = new Student(1, "Deepak");
			System.out.println(s.name+"  "+s.rollno);
			Student s1 = (Student)s.clone();
			System.out.println(s1.name+"  "+(s.rollno+1));
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
