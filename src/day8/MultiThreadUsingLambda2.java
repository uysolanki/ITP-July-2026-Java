package day8;

public class MultiThreadUsingLambda2 {

	public static void main(String[] args) {
		Thread tx=null;
		Runnable thread1= ()->{
			for(int i=5000;i<=6000;i++)
				System.out.println(i);
		};
		
		Runnable thread2= ()->{
			for(int i=6001;i<=7000;i++)
				System.out.println("\t\t"+i);
		};
		
		
		tx=new Thread(thread1);
		tx.start();
		
		tx=new Thread(thread2);
		tx.start();
		
	}

}
