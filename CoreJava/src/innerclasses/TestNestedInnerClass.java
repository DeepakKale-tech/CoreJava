package innerclasses;

class Bank2
{
	private static String bankname = "SBI";
	
	static class Converter
	{
		static double testConversion(double amountINR)
		{
			return amountINR / 83.0; //conversion rate
		}
		
		static void shonBank()
		{
			System.out.println("Bank Name : "+bankname);
		}
	}
}
public class TestNestedInnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double v = 8700.5;
		System.out.println("Rupees "+v+" Converted to US $ : "+Bank2.Converter.testConversion(v));
		Bank2.Converter.shonBank();
	}

}
