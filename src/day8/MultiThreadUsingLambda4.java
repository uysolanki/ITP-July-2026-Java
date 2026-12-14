package day8;

public class MultiThreadUsingLambda4 {

	public static void main(String[] args) {
	
		
		new Thread(()->{
			for(int i=5000;i<=6000;i++)
				System.out.println(i);
		}).start();
		
		new Thread(()->{
			for(int i=6001;i<=7000;i++)
				System.out.println("\t\t"+i);
		}).start();
		
	}

}
