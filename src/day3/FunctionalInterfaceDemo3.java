package day3;

public class FunctionalInterfaceDemo3 {

	public static void main(String[] args) {
		
	Shape c1=r->{
		return Math.PI*r*r;	
	};
	
	
	double ans=c1.area(5.0);
	System.out.println(String.format("%.2f", ans));
	
	
	Shape c2=r->Math.PI*r*r;	

	
	
	double ans2=c2.area(7.0);
	System.out.println(String.format("%.2f", ans2));
	}
	
	
	

}
