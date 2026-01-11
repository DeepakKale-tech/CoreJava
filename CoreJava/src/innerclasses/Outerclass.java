package innerclasses;

public class Outerclass {
	private int age = 35;
	
	class Innerclass
	{
		public void printAge()
		{
			System.out.println("Age : "+age);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Outerclass oc = new Outerclass();
		
		Outerclass.Innerclass ic = oc.new Innerclass();
		ic.printAge();
	}

}
