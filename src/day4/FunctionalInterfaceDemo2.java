package day4;

public class FunctionalInterfaceDemo2 {

	public static void main(String[] args) {
		
		Calculate c1=n->{
			int fact=1;
			for(int i=1;i<=n;i++)
				fact=fact*i;
			
			return fact;
		};
		
		Calculate c2=FunctionalInterfaceDemo2::getFactorial;
		System.out.println(c2.factorial(5));
		
		
		System.out.println(c1.factorial(5));
		
		System.out.println(getFactorial(5));
	}

	public static int getFactorial(int n)
	{
		int fact=1;
		for(int i=1;i<=n;i++)
			fact=fact*i;
		
		return fact;
	}
	
}
