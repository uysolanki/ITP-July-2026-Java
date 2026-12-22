package day10;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankDriverUsingExecutorService {

	public static void main(String[] args) {
		
	ExecutorService executor = Executors.newFixedThreadPool(4);
		
	Bank bank=new Bank(5000.0);

	Son thread1=new Son(bank,8000.0,"Satyam");
	Son thread2=new Son(bank,8000.0,"Shivam");
	Son thread3=new Son(bank,8000.0,"Sundaram");
	
	Father thread4=new Father(bank);
	
	executor.submit(thread1);
	executor.submit(thread2);
	executor.submit(thread3);
	executor.submit(thread4);
	
	executor.shutdown();
	}

}
