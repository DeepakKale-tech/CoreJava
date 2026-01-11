package objectclassdemo;

class Customer
{
	int id;
	String name;
	double balance;
	
	Customer(int i,String n,double b)
	{
		this.id = i;
		this.name = n;
		this.balance = b;
	}
	public void show()
	{
		System.out.println("ID : "+id+" | Name : "+name+" | Balance : "+balance);
	}
	Customer copy()
	{
		return new Customer(id,name,balance);
	}
}
public class CloneExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Customer c = new Customer(1,"Deepak",2342.32);
		c.show();
		c.copy();
//		Customer c1 = (Customer)c.copy();
		Customer c1 = c.copy();
		c1.show();
	}

}
