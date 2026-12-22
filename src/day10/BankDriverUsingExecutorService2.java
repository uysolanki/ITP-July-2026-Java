package day10;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankDriverUsingExecutorService2 {

	public static void main(String[] args) {
		
	ExecutorService executor = Executors.newFixedThreadPool(4);
		
	Bank bank=new Bank(5000.0);

	executor.submit(new Son(bank,8000.0,"Satyam"));
	executor.submit(new Son(bank,8000.0,"Shivam"));
	executor.submit(new Son(bank,8000.0,"Sundaram"));
	executor.submit(new Father(bank));
	
	executor.shutdown();
	}

}
