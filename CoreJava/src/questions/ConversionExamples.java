package questions;

public class ConversionExamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 10;
		String name = "Deepak";
		String str = "123";
		System.out.println(n);
		System.out.println(str);
//		(1. - TO convert int into string use :a.- Integer.toString(Objname), 
//		b.-  String.valueOf(Objname).)--------------
//		(2. - To covert String into Int use :a.- Integer.parseInt(Objname), 
//		b.-  Integer.valueOf(Objname).)-------------
//		String stra = Integer.toString(n);
//		int num = Integer.parseInt(str);
		String stra = String.valueOf(n);
		int num = Integer.valueOf(str);
		System.out.println("After conversion");
		System.out.println(stra+50);
		System.out.println(num+50);
//		(3. To conver String into Char array use : Objname.toCharArray().)----
		char c[] = name.toCharArray();
		char c2[] = {'a','b','c','d'};
		for(char s:c )
		{
			System.out.print(s+" ");
		}
		System.out.println();
		String cs = String.valueOf(c2);
		System.out.println(cs);
	}

}
