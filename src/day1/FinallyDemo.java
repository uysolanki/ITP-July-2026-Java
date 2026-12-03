package day1;

public class FinallyDemo {
public static void main(String[] args) {
	
	int result=divide(10,0);
	System.out.println(result);
}

private static int divide(int n, int d) 
{
	try
	{
		double result=n/d;
		return 1;
	}
	catch(ArithmeticException e)
	{
		return 2;
	}
}
}
