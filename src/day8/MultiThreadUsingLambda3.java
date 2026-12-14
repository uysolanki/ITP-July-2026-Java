package day8;

public class MultiThreadUsingLambda3 {

	public static void main(String[] args) {
		Thread tx=null;
		
		tx=new Thread(()->{
			for(int i=5000;i<=6000;i++)
				System.out.println(i);
		});
		tx.start();
		
		tx=new Thread(()->{
			for(int i=6001;i<=7000;i++)
				System.out.println("\t\t"+i);
		});
		tx.start();
		
	}

}
