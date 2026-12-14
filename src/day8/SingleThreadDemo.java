package day8;

public class SingleThreadDemo {

	public static void main(String[] args) {
		
		for(int i=1;i<=1000;i++)
			System.out.println(i);
		
		for(int i=1000;i<=2000;i++)
			System.out.println("\t\t"+i);

	}

}
