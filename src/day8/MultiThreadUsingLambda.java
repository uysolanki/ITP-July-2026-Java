package day8;

public class MultiThreadUsingLambda {

	public static void main(String[] args) {
		
		Runnable thread1= ()->{
			for(int i=5000;i<=6000;i++)
				System.out.println(i);
		};
		
		Runnable thread2= ()->{
			for(int i=6001;i<=7000;i++)
				System.out.println("\t\t"+i);
		};
		
		
		Thread tx1=new Thread(thread1);
		tx1.start();
		
		Thread tx2=new Thread(thread2);
		tx2.start();
		
	}

}
