package questions;
import java.util.Scanner;

public class Area {
	public double areaofcircle(double r)
	{
		double CircleArea = 3.14159 * r * r;
		return CircleArea;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Area a = new Area();
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter radius of circle to calculate Area of Circle");
		double radius = sc.nextDouble();
		System.out.println("Area of circle with "+radius+" radius is : "+a.areaofcircle(radius));
	}

}
