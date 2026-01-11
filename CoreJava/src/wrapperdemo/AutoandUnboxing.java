package wrapperdemo;

public class AutoandUnboxing {

	static void autoboxing(int i, double d, float f, char c, byte b, boolean bl, short s, long l)
	{
		Integer In = i;
		Double Dl = d;
		Float Fl = f;
		Character Ch = c;
		Byte By = b;
		Boolean Bo = bl;
		Short Sh = s;
		Long ln = l;
		System.out.println("Autoboxing");
		System.out.println("from int to Integer : "+In);
		System.out.println("from double to Double : "+Dl);
		System.out.println("from float to Float : "+Fl);
		System.out.println("from char to Character : "+Ch);
		System.out.println("from byte to Byte : "+By);
		System.out.println("from boolean to Boolean : "+Bo);
		System.out.println("from short to Short : "+Sh);
		System.out.println("from long to Long : "+ln);
	}
	static void unboxing(Integer i, Double d, Float f, Character c, Byte b, Boolean bl,Short s,Long l )
	{
		int In = i;
		double Dl = d;
		float Fl = f;
		char Ch = c;
		byte By = b;
		boolean Bo = bl;
		short Sh = s;
		long ln = l;
		System.out.println("Unboxing");
		System.out.println(In);
		System.out.println(Dl);
		System.out.println(Fl);
		System.out.println(Ch);
		System.out.println(By);
		System.out.println(Bo);
		System.out.println(Sh);
		System.out.println(ln);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i1 = 10;
		double d1 = 20.4033;
		float f1 = 30.32F;
		char c1 = 'D';
		byte b1 = 10;
		boolean bo1 = false;
		short s1 = 33;
		long l1 = 21;
		
		AutoandUnboxing.autoboxing(i1,d1,f1,c1,b1,bo1,s1,l1);
		//AutoandUnboxing.unboxing(i1,d1,f1,c1,b1,bo1,s1,l1);	
		}

}
