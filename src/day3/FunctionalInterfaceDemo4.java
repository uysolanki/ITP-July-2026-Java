package day3;

public class FunctionalInterfaceDemo4 {

	public static void main(String[] args) {
		
	Shape c1=r->{
		return Math.PI*r*r;	
	};
	
	
	double ans=c1.area(5.0);
	System.out.println(String.format("%.2f", ans));
	
	
	Shape c2=r->Math.PI*r*r;	
	
	double ans2=c2.area(7.0);
	System.out.println(String.format("%.2f", ans2));
	
	Shape c3=FunctionalInterfaceDemo4::calculateArea;
	double ans3=c3.area(7.0);
	System.out.println(String.format("%.2f", ans3));
	
	FunctionalInterfaceDemo4 obj=new FunctionalInterfaceDemo4();
	Shape c4=obj::areaCircle;
	double ans4=c4.area(7.0);
	System.out.println(String.format("%.2f", ans3));
	}
	
	public static double calculateArea(double radius)
	{
		return Math.PI*radius*radius;
	}
	
	public double areaCircle(double radius)
	{
		return Math.PI*radius*radius;
	}

}
