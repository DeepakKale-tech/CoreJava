package wrapperdemo;
public class AutoboxingUnboxing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		byte b = 10;
		short s = 20;
		int i = 30;
		long l = 50;
		float f = 60.0f;
		double d = 70.00;
		char c = 's';
		boolean bo = true;
		
		System.out.println(b);
		System.out.println(s);
		System.out.println(i);
		System.out.println(l);
		System.out.println(f);
		System.out.println(d);
		System.out.println(c);
		System.out.println(bo);
		//Autoboxing
		System.out.println("AutoBoxing");
		Byte by = Byte.valueOf(b);
		Short sr = Short.valueOf(s);
		Integer in = Integer.valueOf(i);
		Long ln = Long.valueOf(l);
		Float fl = Float.valueOf(f);
		Double dl = Double.valueOf(d);
		Character ch = Character.valueOf(c);
		Boolean bl = Boolean.valueOf(bo);
		
		System.out.println(by);
		System.out.println(sr);
		System.out.println(in);
		System.out.println(ln);
		System.out.println(fl);
		System.out.println(dl);
		System.out.println(ch);
		System.out.println(bl);
		
		//Unboxing
		System.out.println("Unboxing");
		byte b2 = by.byteValue();
		short s2 = sr.shortValue();
		int i2 = in.intValue();
		long l2 = ln.longValue();
		float f2 = fl.floatValue();
		double d2 = dl.doubleValue();
		char c2 = ch.charValue();
		boolean bo2 = bl.booleanValue(); 
		System.out.println(b2);
		System.out.println(s2);
		System.out.println(i2);
		System.out.println(l2);
		System.out.println(f2);
		System.out.println(d2);
		System.out.println(c2);
		System.out.println(bo2);
	}

}
