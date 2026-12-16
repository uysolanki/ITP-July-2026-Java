package day10;

public class Bank {
	
	private double balance;
	
	public Bank() {}
	
	public Bank(double balance)
	{
		this.balance=balance;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public synchronized void withdraw(double withdrawAmt) throws InterruptedException
	{
		if(withdrawAmt>balance)
		{
			System.out.println("Insufficient Funds");
			wait();
		}
		this.balance-=withdrawAmt;
		
		System.out.println("Withdrwal successful");
		System.out.println("Balance : " + balance);
	}
	
	
	public synchronized void deposit(double depositAmt)
	{
		this.balance+=depositAmt;
		notify();
	}

}
