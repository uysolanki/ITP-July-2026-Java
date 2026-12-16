package day10;


public class SleepDemo {

	public static void main(String[] args) {
		Batch1 thread1=new Batch1();
		
		Batch2 thread2=new Batch2();
		
		Thread tx1=new Thread(thread1);
		tx1.start();
		
		Thread tx2=new Thread(thread2);
		tx2.start();

	}

}
