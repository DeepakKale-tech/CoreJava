package questions;

class OuterClass
{
	public void showOuter()
	{
		System.out.println("This is OuterClass method");
	}
	class InnerClass
	{
		public void showInner()
		{
			System.out.println("This is InnerClass method");
		}
	}
}
public class ExecuteOuterInnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		OuterClass oc = new OuterClass();
		OuterClass.InnerClass ic = oc.new InnerClass();
		oc.showOuter();
		ic.showInner();
	}

}
